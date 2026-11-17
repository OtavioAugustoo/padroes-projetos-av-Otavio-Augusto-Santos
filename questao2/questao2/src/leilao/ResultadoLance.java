package leilao;

// RF02
public record ResultadoLance(boolean aceito, String mensagem) {
    static ResultadoLance aceito(String mensagem) { return new ResultadoLance(true, mensagem); }
    static ResultadoLance recusado(String mensagem) { return new ResultadoLance(false, mensagem); }
}
