package recurso;

// RNF01 - Abstract Factory: AbstractProduct B
public interface Armazenamento extends Recurso {
    int getCapacidadeGb();
    double getCustoPorGbMes();

    @Override
    // RF04
    default double getCustoMensal() { return getCapacidadeGb() * getCustoPorGbMes(); }
}
