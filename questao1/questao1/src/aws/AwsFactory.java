package aws;

import fabrica.ProvedorFactory;
import fabrica.TabelaPrecos;
import recurso.Armazenamento;
import recurso.FilaMensagens;
import recurso.MaquinaVirtual;

import java.util.concurrent.atomic.AtomicInteger;

// RF01 - Abstract Factory: ConcreteFactory
public class AwsFactory implements ProvedorFactory {
    static final String PROVEDOR = "Aws";
    private static final TabelaPrecos PRECOS = new TabelaPrecos(0.10, 0.023, 0.40);

    // RF03
    private static final AtomicInteger SEQ_VM = new AtomicInteger();
    private static final AtomicInteger SEQ_ARMAZENAMENTO = new AtomicInteger();
    private static final AtomicInteger SEQ_FILA = new AtomicInteger();

    @Override public String getNomeProvedor() { return PROVEDOR; }
    @Override public TabelaPrecos getTabelaPrecos() { return PRECOS; }

    @Override
    public MaquinaVirtual criarMaquinaVirtual() {
        return new AwsMaquinaVirtual("i-" + SEQ_VM.incrementAndGet(), PRECOS.custoVmPorHora());
    }

    @Override
    public Armazenamento criarArmazenamento(int capacidadeGb) {
        return new AwsArmazenamento("s3://" + SEQ_ARMAZENAMENTO.incrementAndGet(), capacidadeGb,
                PRECOS.custoArmazenamentoPorGbMes());
    }

    @Override
    public FilaMensagens criarFila() {
        return new AwsFila("sqs-" + SEQ_FILA.incrementAndGet(), PRECOS.custoFilaMes());
    }
}
