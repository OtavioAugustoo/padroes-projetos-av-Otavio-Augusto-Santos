package leilao;

import java.math.BigDecimal;
import java.time.LocalDateTime;

// RF02
public record Lance(Licitante licitante, BigDecimal valor, LocalDateTime dataHora) {
}
