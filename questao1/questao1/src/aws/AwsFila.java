package aws;

import recurso.FilaMensagens;

// RF01 - Abstract Factory: ConcreteProduct
final class AwsFila implements FilaMensagens {
    private final String id;
    private final double custoMensal;

    // RNF06
    AwsFila(String id, double custoMensal) { this.id = id; this.custoMensal = custoMensal; }

    @Override public String getId() { return id; }
    @Override public String getProvedor() { return AwsFactory.PROVEDOR; }
    @Override public double getCustoMensal() { return custoMensal; }
}
