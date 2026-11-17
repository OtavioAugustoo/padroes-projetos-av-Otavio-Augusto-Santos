package servico;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

// RNF03 - Decorator: Decorator
public abstract class ServicoAdicional implements Compra {
    protected final Compra compra;

    protected ServicoAdicional(Compra compra) {
        this.compra = compra;
    }

    protected abstract String getDescricao();

    protected abstract BigDecimal getCusto();

    @Override public String getNomeLote() { return compra.getNomeLote(); }
    @Override public String getComprador() { return compra.getComprador(); }
    @Override public BigDecimal getValorVenda() { return compra.getValorVenda(); }

    @Override
    // RF08
    public List<ItemServico> getServicos() {
        List<ItemServico> servicos = new ArrayList<>(compra.getServicos());
        servicos.add(new ItemServico(getDescricao(), getCusto()));
        return List.copyOf(servicos);
    }

    @Override
    public BigDecimal getTotal() {
        return compra.getTotal().add(getCusto());
    }
}
