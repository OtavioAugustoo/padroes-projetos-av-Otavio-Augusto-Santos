package servico;

import util.Moeda;

import java.math.BigDecimal;

// RF08 - Decorator: ConcreteDecorator
public class SeguroTransporte extends ServicoAdicional {
    private static final BigDecimal PERCENTUAL = new BigDecimal("0.015");

    public SeguroTransporte(Compra compra) { super(compra); }

    @Override protected String getDescricao() { return "Seguro de transporte (1,5%)"; }
    @Override protected BigDecimal getCusto() { return Moeda.arredondar(getValorVenda().multiply(PERCENTUAL)); }
}
