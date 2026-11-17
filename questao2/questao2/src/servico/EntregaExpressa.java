package servico;

import util.Moeda;

import java.math.BigDecimal;

// RF08 - Decorator: ConcreteDecorator
public class EntregaExpressa extends ServicoAdicional {
    private static final BigDecimal CUSTO = Moeda.valor("450.00");

    public EntregaExpressa(Compra compra) { super(compra); }

    @Override protected String getDescricao() { return "Entrega expressa"; }
    @Override protected BigDecimal getCusto() { return CUSTO; }
}
