package interessado;

import leilao.InteressadoLote;
import leilao.Lance;
import leilao.Licitante;
import leilao.Lote;
import leilao.ResultadoLance;
import util.Moeda;

import java.math.BigDecimal;

// RF04 - Observer: ConcreteObserver
public class Participante implements Licitante, InteressadoLote {
    private final String nome;

    public Participante(String nome) { this.nome = nome; }

    @Override
    public String getNome() { return nome; }

    public ResultadoLance darLance(Lote lote, BigDecimal valor) {
        return lote.darLance(this, valor);
    }

    @Override
    public void lanceAceito(Lote lote, Lance lance) {
        System.out.printf("    [%s] O lote '%s' recebeu um novo lance: %s%n",
                nome, lote.getNome(), Moeda.formatar(lance.valor()));
    }
}
