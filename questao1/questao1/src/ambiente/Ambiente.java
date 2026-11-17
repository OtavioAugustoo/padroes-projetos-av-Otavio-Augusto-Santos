package ambiente;

import recurso.Armazenamento;
import recurso.FilaMensagens;
import recurso.MaquinaVirtual;
import recurso.Recurso;

import java.util.List;
import java.util.Locale;

public final class Ambiente {
    private final String nome;
    private final String provedor;
    private final String regiao;
    private final List<MaquinaVirtual> maquinas;
    private final Armazenamento armazenamento;
    private final FilaMensagens fila;

    Ambiente(String nome, String provedor, String regiao, List<MaquinaVirtual> maquinas,
             Armazenamento armazenamento, FilaMensagens fila) {
        // RNF01
        for (Recurso r : todosRecursos(maquinas, armazenamento, fila)) {
            if (!r.getProvedor().equals(provedor))
                throw new IllegalStateException("Recurso " + r.getId() + " é de " + r.getProvedor()
                        + ", mas o ambiente é de " + provedor);
        }
        this.nome = nome;
        this.provedor = provedor;
        this.regiao = regiao;
        this.maquinas = List.copyOf(maquinas);
        this.armazenamento = armazenamento;
        this.fila = fila;
    }

    private static List<Recurso> todosRecursos(List<MaquinaVirtual> vms, Armazenamento a, FilaMensagens f) {
        List<Recurso> todos = new java.util.ArrayList<>(vms);
        todos.add(a);
        todos.add(f);
        return todos;
    }

    // RF04
    public double getCustoMensalEstimado() {
        return todosRecursos(maquinas, armazenamento, fila).stream().mapToDouble(Recurso::getCustoMensal).sum();
    }

    public String getNome() { return nome; }
    public String getProvedor() { return provedor; }
    public String getRegiao() { return regiao; }
    public List<MaquinaVirtual> getMaquinas() { return maquinas; }
    public Armazenamento getArmazenamento() { return armazenamento; }
    public FilaMensagens getFila() { return fila; }

    // RF06
    public String resumo() {
        StringBuilder sb = new StringBuilder();
        sb.append("\n----- Ambiente provisionado -----\n");
        sb.append("Nome.......: ").append(nome).append('\n');
        sb.append("Provedor...: ").append(provedor).append('\n');
        sb.append("Região.....: ").append(regiao).append('\n');
        maquinas.forEach(vm -> sb.append("VM.........: ").append(vm.getId()).append('\n'));
        sb.append("Armazenam..: ").append(armazenamento.getId())
          .append(" (").append(armazenamento.getCapacidadeGb()).append(" GB)\n");
        sb.append("Fila.......: ").append(fila.getId()).append('\n');
        sb.append(String.format(Locale.of("pt", "BR"), "Custo/mês..: R$ %,.2f%n", getCustoMensalEstimado()));
        return sb.toString();
    }
}
