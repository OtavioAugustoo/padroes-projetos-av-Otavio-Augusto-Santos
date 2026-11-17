package comissao;

import util.Moeda;

import java.math.BigDecimal;

// RF06 - Strategy: ConcreteStrategy
public class ComissaoArte implements RegraComissao {
    private static final BigDecimal PERCENTUAL = new BigDecimal("0.20");

    @Override
    public BigDecimal calcular(BigDecimal valorVenda) {
        return Moeda.arredondar(valorVenda.multiply(PERCENTUAL));
    }

    @Override
    public String getDescricao() { return "Arte (20%)"; }
}
