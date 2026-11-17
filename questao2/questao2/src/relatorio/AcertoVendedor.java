package relatorio;

import leilao.Lote;
import util.Moeda;

import java.math.BigDecimal;

// RF10
public class AcertoVendedor {
    public void imprimir(Lote lote) {
        BigDecimal valorVenda = lote.getValorVenda();
        BigDecimal comissao = lote.calcularComissao();
        StringBuilder sb = new StringBuilder();
        sb.append("\n========== ACERTO DO VENDEDOR ==========\n");
        sb.append(String.format("Lote...........: %s (%s)%n", lote.getNome(), lote.getCategoria().nome()));
        sb.append(String.format("Valor de venda.: %15s%n", Moeda.formatar(valorVenda)));
        sb.append(String.format("Comissão.......: %15s  [regra: %s]%n", Moeda.formatar(comissao),
                lote.getRegraComissao().getDescricao()));
        sb.append(String.format("Líquido........: %15s%n", Moeda.formatar(valorVenda.subtract(comissao))));
        System.out.print(sb);
    }
}
