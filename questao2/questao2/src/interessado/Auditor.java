package interessado;

import leilao.InteressadoLote;
import leilao.Lance;
import leilao.Lote;
import util.Moeda;

import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;

// RF04 - Observer: ConcreteObserver
public class Auditor implements InteressadoLote {
    private static final DateTimeFormatter FORMATO = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm:ss.SSS");

    private final List<String> registros = new ArrayList<>();

    @Override
    public void lanceAceito(Lote lote, Lance lance) {
        String registro = String.format("%s | %s | %s | %s", lance.dataHora().format(FORMATO), lote.getNome(),
                lance.licitante().getNome(), Moeda.formatar(lance.valor()));
        registros.add(registro);
        System.out.println("    [Auditor] registrado: " + registro);
    }

    public List<String> getRegistros() { return List.copyOf(registros); }

    public void imprimirRegistros() {
        System.out.println("\n===== REGISTROS DO AUDITOR (" + registros.size() + " lances aceitos) =====");
        registros.forEach(System.out::println);
    }
}
