package servico;

import leilao.Lote;

import java.math.BigDecimal;
import java.util.List;

// RNF04 - Decorator: ConcreteComponent
public class CompraBase implements Compra {
    private final String nomeLote;
    private final String comprador;
    private final BigDecimal valorVenda;

    public CompraBase(Lote lote) {
        this.nomeLote = lote.getNome();
        this.comprador = lote.getVencedor().getNome();
        this.valorVenda = lote.getValorVenda();
    }

    @Override public String getNomeLote() { return nomeLote; }
    @Override public String getComprador() { return comprador; }
    @Override public BigDecimal getValorVenda() { return valorVenda; }
    @Override public List<ItemServico> getServicos() { return List.of(); }
    @Override public BigDecimal getTotal() { return valorVenda; }
}
