package aws;

import recurso.MaquinaVirtual;

// RF01 - Abstract Factory: ConcreteProduct
final class AwsMaquinaVirtual implements MaquinaVirtual {
    private final String id;
    private final double custoPorHora;

    // RNF06
    AwsMaquinaVirtual(String id, double custoPorHora) { this.id = id; this.custoPorHora = custoPorHora; }

    @Override public String getId() { return id; }
    @Override public String getProvedor() { return AwsFactory.PROVEDOR; }
    @Override public double getCustoPorHora() { return custoPorHora; }
}
