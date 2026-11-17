package azure;

import recurso.Armazenamento;

// RF02 - Abstract Factory: ConcreteProduct
final class AzureArmazenamento implements Armazenamento {
    private final String id;
    private final int capacidadeGb;
    private final double custoPorGbMes;

    // RNF06
    AzureArmazenamento(String id, int capacidadeGb, double custoPorGbMes) {
        this.id = id; this.capacidadeGb = capacidadeGb; this.custoPorGbMes = custoPorGbMes;
    }

    @Override public String getId() { return id; }
    @Override public String getProvedor() { return AzureFactory.PROVEDOR; }
    @Override public int getCapacidadeGb() { return capacidadeGb; }
    @Override public double getCustoPorGbMes() { return custoPorGbMes; }
}
