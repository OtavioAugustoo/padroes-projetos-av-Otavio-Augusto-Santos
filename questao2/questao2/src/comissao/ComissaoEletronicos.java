package comissao;

import util.Moeda;

import java.math.BigDecimal;

// RF06 - Strategy: ConcreteStrategy
public class ComissaoEletronicos implements RegraComissao {
    private static final BigDecimal PERCENTUAL = new BigDecimal("0.12");
    private static final BigDecimal MINIMO = Moeda.valor("50.00");

    @Override
    public BigDecimal calcular(BigDecimal valorVenda) {
        return Moeda.arredondar(valorVenda.multiply(PERCENTUAL).max(MINIMO));
    }

    @Override
    public String getDescricao() { return "Eletrônicos (12%, mínimo de R$ 50,00)"; }
}
