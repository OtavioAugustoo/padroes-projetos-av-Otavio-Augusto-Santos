package fabrica;

import recurso.Armazenamento;
import recurso.FilaMensagens;
import recurso.MaquinaVirtual;

// RNF01/RNF02/RNF03 - Abstract Factory: AbstractFactory
public interface ProvedorFactory {
    String getNomeProvedor();
    TabelaPrecos getTabelaPrecos();

    MaquinaVirtual criarMaquinaVirtual();
    Armazenamento criarArmazenamento(int capacidadeGb);
    FilaMensagens criarFila();
}
