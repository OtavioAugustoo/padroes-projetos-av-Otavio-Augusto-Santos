package azure;

import recurso.MaquinaVirtual;

// RF02 - Abstract Factory: ConcreteProduct
final class AzureMaquinaVirtual implements MaquinaVirtual {
    private final String id;
    private final double custoPorHora;

    // RNF06
    AzureMaquinaVirtual(String id, double custoPorHora) { this.id = id; this.custoPorHora = custoPorHora; }

    @Override public String getId() { return id; }
    @Override public String getProvedor() { return AzureFactory.PROVEDOR; }
    @Override public double getCustoPorHora() { return custoPorHora; }
}
