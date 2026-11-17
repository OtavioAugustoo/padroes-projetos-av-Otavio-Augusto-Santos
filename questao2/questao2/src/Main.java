import comissao.ComissaoArte;
import comissao.ComissaoEletronicos;
import comissao.ComissaoVeiculos;
import interessado.Auditor;
import interessado.PainelLeiloeiro;
import interessado.Participante;
import leilao.Categoria;
import leilao.Lote;
import leilao.ResultadoLance;
import relatorio.AcertoVendedor;
import relatorio.ImpressoraFatura;
import servico.CertificadoAutenticidade;
import servico.Compra;
import servico.CompraBase;
import servico.EmbalagemEspecial;
import servico.EntregaExpressa;
import servico.SeguroTransporte;
import util.Moeda;

import java.math.BigDecimal;

public class Main {
    // RF11
    public static void main(String[] args) {
        // RNF02 - regra padrão por categoria
        Categoria arte = new Categoria("Arte", new ComissaoArte());
        Categoria veiculos = new Categoria("Veículos", new ComissaoVeiculos());
        Categoria eletronicos = new Categoria("Eletrônicos", new ComissaoEletronicos());

        // RF11 - dois lotes de categorias distintas
        Lote quadro = new Lote("Pintura a óleo Paisagem", arte, Moeda.valor("10000.00"), Moeda.valor("15000.00"));
        Lote fusca = new Lote("Fusca 1974", veiculos, Moeda.valor("20000.00"), Moeda.valor("60000.00"));

        // RF11 - três participantes, painel e auditor
        Participante ana = new Participante("Ana");
        Participante bruno = new Participante("Bruno");
        Participante carla = new Participante("Carla");
        PainelLeiloeiro painel = new PainelLeiloeiro();
        Auditor auditor = new Auditor();

        // RF03
        for (Lote lote : new Lote[] { quadro, fusca }) {
            lote.acompanhar(painel);
            lote.acompanhar(auditor);
        }
        quadro.acompanhar(ana);
        quadro.acompanhar(bruno);
        quadro.acompanhar(carla);
        fusca.acompanhar(bruno);
        fusca.acompanhar(carla);

        titulo("Lances no lote '" + quadro.getNome() + "'");
        // RF11 - lance aceito
        lance(ana, quadro, Moeda.valor("10500.00"));
        // RF11 - lance recusado
        lance(bruno, quadro, Moeda.valor("10800.00"));
        lance(bruno, quadro, Moeda.valor("12000.00"));

        System.out.println("\n>> Carla deixa de acompanhar o lote '" + quadro.getNome() + "'");
        // RF11 - saída do acompanhamento
        quadro.deixarDeAcompanhar(carla);
        lance(ana, quadro, Moeda.valor("14000.00"));
        lance(carla, quadro, Moeda.valor("16000.00"));

        titulo("Lances no lote '" + fusca.getNome() + "'");
        lance(bruno, fusca, Moeda.valor("25000.00"));
        lance(carla, fusca, Moeda.valor("26000.00"));
        lance(carla, fusca, Moeda.valor("30000.00"));

        titulo("Campanha: troca da regra de comissão do lote '" + quadro.getNome() + "'");
        System.out.println("Regra anterior: " + quadro.getRegraComissao().getDescricao());
        // RF11 - troca de regra de comissão (RF07)
        quadro.setRegraComissao(eletronicos.regraPadrao());
        System.out.println("Regra vigente : " + quadro.getRegraComissao().getDescricao());

        titulo("Encerramento dos lotes");
        // RF11 - lote vendido
        System.out.printf("'%s' encerrado: %s (maior lance %s, reserva %s)%n", quadro.getNome(), quadro.encerrar(),
                Moeda.formatar(quadro.getLanceAtual()), Moeda.formatar(quadro.getPrecoReserva()));
        // RF11 - lote não vendido
        System.out.printf("'%s' encerrado: %s (maior lance %s, reserva %s)%n", fusca.getNome(), fusca.encerrar(),
                Moeda.formatar(fusca.getLanceAtual()), Moeda.formatar(fusca.getPrecoReserva()));
        // RF05 - lote encerrado não aceita lances
        lance(ana, fusca, Moeda.valor("40000.00"));

        // RF10
        new AcertoVendedor().imprimir(quadro);

        ImpressoraFatura impressora = new ImpressoraFatura();
        // RNF04 - venda sem serviços
        Compra compraSemServicos = new CompraBase(quadro);
        impressora.imprimir(compraSemServicos);

        // RF11 - fatura com 4 serviços, seguro contratado duas vezes
        Compra compraComServicos =
                new EntregaExpressa(
                        new SeguroTransporte(
                                new EmbalagemEspecial(
                                        new SeguroTransporte(
                                                new CertificadoAutenticidade(
                                                        new CompraBase(quadro))))));
        impressora.imprimir(compraComServicos);

        // RF04
        auditor.imprimirRegistros();
    }

    private static void titulo(String texto) {
        System.out.println("\n===== " + texto + " =====");
    }

    private static void lance(Participante participante, Lote lote, BigDecimal valor) {
        System.out.printf("%n>> %s oferece %s em '%s'%n", participante.getNome(), Moeda.formatar(valor), lote.getNome());
        ResultadoLance resultado = participante.darLance(lote, valor);
        System.out.println((resultado.aceito() ? "   [ACEITO] " : "   [RECUSADO] ") + resultado.mensagem());
    }
}
