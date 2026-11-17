package comissao;

import util.Moeda;

import java.math.BigDecimal;

// RF06 - Strategy: ConcreteStrategy
public class ComissaoVeiculos implements RegraComissao {
    private static final BigDecimal PERCENTUAL = new BigDecimal("0.08");
    private static final BigDecimal TETO = Moeda.valor("5000.00");

    @Override
    public BigDecimal calcular(BigDecimal valorVenda) {
        return Moeda.arredondar(valorVenda.multiply(PERCENTUAL).min(TETO));
    }

    @Override
    public String getDescricao() { return "Veículos (8%, limitada a R$ 5.000,00)"; }
}
