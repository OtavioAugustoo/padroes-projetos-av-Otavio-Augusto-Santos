package interessado;

import leilao.InteressadoLote;
import leilao.Lance;
import leilao.Lote;
import util.Moeda;

// RF04 - Observer: ConcreteObserver
public class PainelLeiloeiro implements InteressadoLote {
    @Override
    public void lanceAceito(Lote lote, Lance lance) {
        System.out.printf("    [Painel] '%s' | maior lance: %s | total de lances: %d%n",
                lote.getNome(), Moeda.formatar(lote.getLanceAtual()), lote.getTotalLances());
    }
}
