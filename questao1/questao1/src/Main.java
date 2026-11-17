import ambiente.ProvisionadorAmbiente;
import ambiente.SolicitacaoAmbiente;
import auditoria.HistoricoAuditoria;
import aws.AwsFactory;
import azure.AzureFactory;
import fabrica.ProvedorFactory;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.CountDownLatch;

public class Main {
    // RNF03
    static ProvedorFactory fabricaPara(String provedor) {
        return switch (provedor.toUpperCase()) {
            case "AWS" -> new AwsFactory();
            case "AZURE" -> new AzureFactory();
            default -> throw new IllegalArgumentException("Provedor não suportado: " + provedor);
        };
    }

    // RF08
    public static void main(String[] args) throws InterruptedException {
        List<SolicitacaoAmbiente> solicitacoes = List.of(
                new SolicitacaoAmbiente("aws-producao", "AWS", 3, 100),
                new SolicitacaoAmbiente("aws-homolog", "AWS", 2, 500),
                new SolicitacaoAmbiente("azure-dados", "Azure", 2, 200),
                // RF05 - recusado por orçamento
                new SolicitacaoAmbiente("azure-ml", "Azure", 8, 1000)
        );

        // RF08 - provisionamentos simultâneos
        CountDownLatch largada = new CountDownLatch(1);
        List<Thread> threads = new ArrayList<>();
        for (SolicitacaoAmbiente s : solicitacoes) {
            ProvisionadorAmbiente provisionador = new ProvisionadorAmbiente(fabricaPara(s.provedor()));
            Thread t = new Thread(() -> {
                try {
                    largada.await();
                    provisionador.provisionar(s);
                } catch (InterruptedException e) {
                    Thread.currentThread().interrupt();
                }
            }, "thread-" + s.nomeAmbiente());
            threads.add(t);
            t.start();
        }
        largada.countDown();
        for (Thread t : threads) t.join();

        // RF07
        HistoricoAuditoria.getInstancia().imprimir();
    }
}
