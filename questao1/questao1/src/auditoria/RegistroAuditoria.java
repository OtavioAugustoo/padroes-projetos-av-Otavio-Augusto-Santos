package auditoria;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

// RF07
public record RegistroAuditoria(long sequencia, LocalDateTime dataHora, String nomeAmbiente,
                                String provedor, ResultadoProvisionamento resultado, String motivo) {
    private static final DateTimeFormatter FORMATO = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm:ss.SSS");

    @Override
    public String toString() {
        String res = resultado == ResultadoProvisionamento.RECUSADO ? resultado + " (" + motivo + ")" : resultado.name();
        return String.format("#%d | %s | %-12s | %-5s | %s", sequencia, dataHora.format(FORMATO), nomeAmbiente, provedor, res);
    }
}
