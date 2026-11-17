package servico;

import util.Moeda;

import java.math.BigDecimal;

// RF08 - Decorator: ConcreteDecorator
public class EmbalagemEspecial extends ServicoAdicional {
    private static final BigDecimal CUSTO = Moeda.valor("180.00");

    public EmbalagemEspecial(Compra compra) { super(compra); }

    @Override protected String getDescricao() { return "Embalagem especial"; }
    @Override protected BigDecimal getCusto() { return CUSTO; }
}
