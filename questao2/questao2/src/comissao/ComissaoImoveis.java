package comissao;

import util.Moeda;

import java.math.BigDecimal;

// RF06 - Strategy: ConcreteStrategy
public class ComissaoImoveis implements RegraComissao {
    private static final BigDecimal PERCENTUAL = new BigDecimal("0.03");
    private static final BigDecimal FIXO = Moeda.valor("1500.00");

    @Override
    public BigDecimal calcular(BigDecimal valorVenda) {
        return Moeda.arredondar(valorVenda.multiply(PERCENTUAL).add(FIXO));
    }

    @Override
    public String getDescricao() { return "Imóveis (3% + R$ 1.500,00)"; }
}
