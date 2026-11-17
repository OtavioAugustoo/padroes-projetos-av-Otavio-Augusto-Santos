package azure;

import recurso.FilaMensagens;

// RF02 - Abstract Factory: ConcreteProduct
final class AzureFila implements FilaMensagens {
    private final String id;
    private final double custoMensal;

    // RNF06
    AzureFila(String id, double custoMensal) { this.id = id; this.custoMensal = custoMensal; }

    @Override public String getId() { return id; }
    @Override public String getProvedor() { return AzureFactory.PROVEDOR; }
    @Override public double getCustoMensal() { return custoMensal; }
}
