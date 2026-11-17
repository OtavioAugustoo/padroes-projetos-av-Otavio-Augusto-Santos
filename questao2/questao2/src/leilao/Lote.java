package leilao;

import comissao.RegraComissao;
import util.Moeda;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

// RNF01 - Observer: Subject | RNF02 - Strategy: Context
public class Lote {
    private static final BigDecimal INCREMENTO_MINIMO = new BigDecimal("1.05");

    private final String nome;
    private final Categoria categoria;
    private final BigDecimal precoInicial;
    private final BigDecimal precoReserva;
    private final List<Lance> lances = new ArrayList<>();
    private final List<InteressadoLote> interessados = new ArrayList<>();
    private RegraComissao regraComissao;
    private StatusLote status = StatusLote.ABERTO;

    // RF01
    public Lote(String nome, Categoria categoria, BigDecimal precoInicial, BigDecimal precoReserva) {
        this.nome = nome;
        this.categoria = categoria;
        this.precoInicial = Moeda.arredondar(precoInicial);
        this.precoReserva = Moeda.arredondar(precoReserva);
        this.regraComissao = categoria.regraPadrao();
    }

    // RF03
    public void acompanhar(InteressadoLote interessado) {
        if (!interessados.contains(interessado)) {
            interessados.add(interessado);
        }
    }

    // RF03
    public void deixarDeAcompanhar(InteressadoLote interessado) {
        interessados.remove(interessado);
    }

    // RF02
    public ResultadoLance darLance(Licitante licitante, BigDecimal valor) {
        if (status != StatusLote.ABERTO) {
            return ResultadoLance.recusado(String.format("Lance de %s em '%s' recusado: o lote está encerrado (%s).",
                    licitante.getNome(), nome, status));
        }
        BigDecimal minimo = Moeda.arredondar(getLanceAtual().multiply(INCREMENTO_MINIMO));
        if (valor.compareTo(minimo) < 0) {
            return ResultadoLance.recusado(String.format(
                    "Lance de %s em '%s' recusado: %s é menor que o mínimo de %s (5%% acima do lance atual de %s).",
                    licitante.getNome(), nome, Moeda.formatar(valor), Moeda.formatar(minimo),
                    Moeda.formatar(getLanceAtual())));
        }
        Lance lance = new Lance(licitante, Moeda.arredondar(valor), LocalDateTime.now());
        lances.add(lance);
        notificarInteressados(lance);
        return ResultadoLance.aceito(String.format("Lance de %s em '%s' aceito: %s.",
                licitante.getNome(), nome, Moeda.formatar(lance.valor())));
    }

    // RF03/RNF01
    private void notificarInteressados(Lance lance) {
        for (InteressadoLote interessado : List.copyOf(interessados)) {
            if (interessado != lance.licitante()) {
                interessado.lanceAceito(this, lance);
            }
        }
    }

    // RF05
    public StatusLote encerrar() {
        if (status != StatusLote.ABERTO) {
            throw new IllegalStateException("O lote '" + nome + "' já está encerrado.");
        }
        boolean atingiuReserva = !lances.isEmpty() && getLanceAtual().compareTo(precoReserva) >= 0;
        status = atingiuReserva ? StatusLote.VENDIDO : StatusLote.NAO_VENDIDO;
        return status;
    }

    // RF07/RNF02
    public void setRegraComissao(RegraComissao regraComissao) {
        if (status != StatusLote.ABERTO) {
            throw new IllegalStateException("A regra de comissão só pode ser trocada antes do encerramento.");
        }
        this.regraComissao = regraComissao;
    }

    // RF06
    public BigDecimal calcularComissao() {
        return regraComissao.calcular(getValorVenda());
    }

    // RF01
    public BigDecimal getLanceAtual() {
        return lances.isEmpty() ? precoInicial : lances.get(lances.size() - 1).valor();
    }

    public BigDecimal getValorVenda() {
        exigirVendido();
        return getLanceAtual();
    }

    public Licitante getVencedor() {
        exigirVendido();
        return lances.get(lances.size() - 1).licitante();
    }

    private void exigirVendido() {
        if (status != StatusLote.VENDIDO) {
            throw new IllegalStateException("O lote '" + nome + "' não foi vendido.");
        }
    }

    public int getTotalLances() { return lances.size(); }
    public List<Lance> getLances() { return List.copyOf(lances); }
    public String getNome() { return nome; }
    public Categoria getCategoria() { return categoria; }
    public BigDecimal getPrecoInicial() { return precoInicial; }
    public BigDecimal getPrecoReserva() { return precoReserva; }
    public RegraComissao getRegraComissao() { return regraComissao; }
    public StatusLote getStatus() { return status; }
}
