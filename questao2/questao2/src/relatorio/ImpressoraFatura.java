package relatorio;

import servico.Compra;
import servico.ItemServico;
import util.Moeda;

// RF09/RNF04
public class ImpressoraFatura {
    public void imprimir(Compra compra) {
        StringBuilder sb = new StringBuilder();
        sb.append("\n========== FATURA DO COMPRADOR ==========\n");
        sb.append(String.format("Lote...........: %s%n", compra.getNomeLote()));
        sb.append(String.format("Comprador......: %s%n", compra.getComprador()));
        sb.append(String.format("Valor de venda.: %15s%n", Moeda.formatar(compra.getValorVenda())));
        sb.append("Serviços adicionais:\n");
        for (ItemServico item : compra.getServicos()) {
            sb.append(String.format("  - %-30s %15s%n", item.descricao(), Moeda.formatar(item.custo())));
        }
        sb.append(String.format("TOTAL A PAGAR..: %15s%n", Moeda.formatar(compra.getTotal())));
        System.out.print(sb);
    }
}
