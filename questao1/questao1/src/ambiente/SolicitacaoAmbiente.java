package ambiente;

// RF03
public record SolicitacaoAmbiente(String nomeAmbiente, String provedor, int quantidadeVms, int gbArmazenamento) {
    public SolicitacaoAmbiente {
        if (quantidadeVms < 1) throw new IllegalArgumentException("É necessária ao menos uma máquina virtual");
        if (gbArmazenamento < 0) throw new IllegalArgumentException("Armazenamento não pode ser negativo");
    }
}
