package fabrica;

public record TabelaPrecos(double custoVmPorHora, double custoArmazenamentoPorGbMes, double custoFilaMes) {
    // RF04/RF05
    public double estimarCustoMensal(int quantidadeVms, int gbArmazenamento) {
        return quantidadeVms * custoVmPorHora * recurso.MaquinaVirtual.HORAS_POR_MES
                + gbArmazenamento * custoArmazenamentoPorGbMes
                + custoFilaMes;
    }
}
