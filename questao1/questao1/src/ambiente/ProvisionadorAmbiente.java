package ambiente;

import auditoria.HistoricoAuditoria;
import auditoria.ResultadoProvisionamento;
import config.Configuracao;
import fabrica.ProvedorFactory;
import recurso.MaquinaVirtual;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.Optional;

// RNF02 - Abstract Factory: Client
public class ProvisionadorAmbiente {
    private final ProvedorFactory fabrica;

    public ProvisionadorAmbiente(ProvedorFactory fabrica) {
        this.fabrica = fabrica;
    }

    public Optional<Ambiente> provisionar(SolicitacaoAmbiente solicitacao) {
        Configuracao config = Configuracao.getInstancia();
        HistoricoAuditoria auditoria = HistoricoAuditoria.getInstancia();
        String provedor = fabrica.getNomeProvedor();

        double custo = fabrica.getTabelaPrecos()
                .estimarCustoMensal(solicitacao.quantidadeVms(), solicitacao.gbArmazenamento());
        double orcamento = config.getOrcamentoMensalMaximo();

        // RF05
        if (custo > orcamento) {
            String motivo = String.format(Locale.of("pt", "BR"),
                    "custo estimado R$ %,.2f excede o orçamento de R$ %,.2f", custo, orcamento);
            auditoria.registrar(solicitacao.nomeAmbiente(), provedor, ResultadoProvisionamento.RECUSADO, motivo);
            System.out.println("\n[RECUSADO] " + solicitacao.nomeAmbiente() + " (" + provedor + "): " + motivo);
            return Optional.empty();
        }

        // RNF01
        List<MaquinaVirtual> vms = new ArrayList<>();
        for (int i = 0; i < solicitacao.quantidadeVms(); i++) vms.add(fabrica.criarMaquinaVirtual());
        Ambiente ambiente = new Ambiente(solicitacao.nomeAmbiente(), provedor, config.getRegiaoPadrao(),
                vms, fabrica.criarArmazenamento(solicitacao.gbArmazenamento()), fabrica.criarFila());

        // RF06
        System.out.print(ambiente.resumo());
        // RF07
        auditoria.registrar(solicitacao.nomeAmbiente(), provedor, ResultadoProvisionamento.ACEITO, null);
        return Optional.of(ambiente);
    }
}
