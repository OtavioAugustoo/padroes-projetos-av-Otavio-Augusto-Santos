package recurso;

// RNF01 - Abstract Factory: AbstractProduct A
public interface MaquinaVirtual extends Recurso {
    double HORAS_POR_MES = 730;
    double getCustoPorHora();

    @Override
    // RF04
    default double getCustoMensal() { return getCustoPorHora() * HORAS_POR_MES; }
}
