package servico;

import java.math.BigDecimal;
import java.util.List;

// RNF03/RNF04 - Decorator: Component
public interface Compra {
    String getNomeLote();
    String getComprador();
    BigDecimal getValorVenda();
    List<ItemServico> getServicos();
    BigDecimal getTotal();
}
