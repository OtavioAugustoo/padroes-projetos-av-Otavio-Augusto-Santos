package azure;

import fabrica.ProvedorFactory;
import fabrica.TabelaPrecos;
import recurso.Armazenamento;
import recurso.FilaMensagens;
import recurso.MaquinaVirtual;

import java.util.concurrent.atomic.AtomicInteger;

// RF02 - Abstract Factory: ConcreteFactory
public class AzureFactory implements ProvedorFactory {
    static final String PROVEDOR = "Azure";
    private static final TabelaPrecos PRECOS = new TabelaPrecos(0.12, 0.02, 0.50);

    // RF03
    private static final AtomicInteger SEQ_VM = new AtomicInteger();
    private static final AtomicInteger SEQ_ARMAZENAMENTO = new AtomicInteger();
    private static final AtomicInteger SEQ_FILA = new AtomicInteger();

    @Override public String getNomeProvedor() { return PROVEDOR; }
    @Override public TabelaPrecos getTabelaPrecos() { return PRECOS; }

    @Override
    public MaquinaVirtual criarMaquinaVirtual() {
        return new AzureMaquinaVirtual("vm-" + SEQ_VM.incrementAndGet(), PRECOS.custoVmPorHora());
    }

    @Override
    public Armazenamento criarArmazenamento(int capacidadeGb) {
        return new AzureArmazenamento("blob://" + SEQ_ARMAZENAMENTO.incrementAndGet(), capacidadeGb,
                PRECOS.custoArmazenamentoPorGbMes());
    }

    @Override
    public FilaMensagens criarFila() {
        return new AzureFila("sb-" + SEQ_FILA.incrementAndGet(), PRECOS.custoFilaMes());
    }
}
