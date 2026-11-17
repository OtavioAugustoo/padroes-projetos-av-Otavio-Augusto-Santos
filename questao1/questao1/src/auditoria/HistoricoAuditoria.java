package auditoria;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

// RNF05 - Singleton
public final class HistoricoAuditoria {
    private static final HistoricoAuditoria INSTANCIA = new HistoricoAuditoria();

    private final List<RegistroAuditoria> registros = new ArrayList<>();
    private final Object trava = new Object();
    private long proximaSequencia = 1;

    private HistoricoAuditoria() { }

    public static HistoricoAuditoria getInstancia() { return INSTANCIA; }

    // RF07/RNF05
    public RegistroAuditoria registrar(String nomeAmbiente, String provedor,
                                       ResultadoProvisionamento resultado, String motivo) {
        synchronized (trava) {
            RegistroAuditoria r = new RegistroAuditoria(proximaSequencia++, LocalDateTime.now(),
                    nomeAmbiente, provedor, resultado, motivo);
            registros.add(r);
            return r;
        }
    }

    public List<RegistroAuditoria> getRegistros() {
        synchronized (trava) {
            return List.copyOf(registros);
        }
    }

    // RF07
    public void imprimir() {
        List<RegistroAuditoria> copia = getRegistros();
        StringBuilder sb = new StringBuilder("\n===== HISTÓRICO DE AUDITORIA (" + copia.size() + " registros) =====\n");
        copia.forEach(r -> sb.append(r).append('\n'));
        System.out.print(sb);
    }
}
