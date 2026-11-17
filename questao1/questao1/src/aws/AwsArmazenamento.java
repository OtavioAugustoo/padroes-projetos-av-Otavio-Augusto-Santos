package aws;

import recurso.Armazenamento;

// RF01 - Abstract Factory: ConcreteProduct
final class AwsArmazenamento implements Armazenamento {
    private final String id;
    private final int capacidadeGb;
    private final double custoPorGbMes;

    // RNF06
    AwsArmazenamento(String id, int capacidadeGb, double custoPorGbMes) {
        this.id = id; this.capacidadeGb = capacidadeGb; this.custoPorGbMes = custoPorGbMes;
    }

    @Override public String getId() { return id; }
    @Override public String getProvedor() { return AwsFactory.PROVEDOR; }
    @Override public int getCapacidadeGb() { return capacidadeGb; }
    @Override public double getCustoPorGbMes() { return custoPorGbMes; }
}
