package comissao;

import java.math.BigDecimal;

// RNF02 - Strategy: Strategy
public interface RegraComissao {
    BigDecimal calcular(BigDecimal valorVenda);
    String getDescricao();
}
