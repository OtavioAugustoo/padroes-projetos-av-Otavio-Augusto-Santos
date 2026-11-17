package config;

import java.io.IOException;
import java.io.InputStream;
import java.io.UncheckedIOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Properties;

// RNF04 - Singleton
public final class Configuracao {
    private static final String ARQUIVO = "config.properties";

    private final String regiaoPadrao;
    private final double orcamentoMensalMaximo;

    // RF05
    private Configuracao() {
        Properties props = new Properties();
        try (InputStream in = abrirArquivo()) {
            props.load(in);
        } catch (IOException e) {
            throw new UncheckedIOException("Não foi possível ler " + ARQUIVO, e);
        }
        this.regiaoPadrao = props.getProperty("regiao.padrao").trim();
        this.orcamentoMensalMaximo = Double.parseDouble(props.getProperty("orcamento.mensal.maximo").trim());
        System.out.printf("[Configuracao] %s lido uma única vez (thread %s): região=%s, orçamento=R$ %.2f%n",
                ARQUIVO, Thread.currentThread().getName(), regiaoPadrao, orcamentoMensalMaximo);
    }

    private static InputStream abrirArquivo() throws IOException {
        Path local = Path.of(ARQUIVO);
        if (Files.exists(local)) return Files.newInputStream(local);
        InputStream cp = Configuracao.class.getClassLoader().getResourceAsStream(ARQUIVO);
        if (cp == null) throw new IOException(ARQUIVO + " não encontrado");
        return cp;
    }

    // RNF04
    private static final class Holder {
        private static final Configuracao INSTANCIA = new Configuracao();
    }

    public static Configuracao getInstancia() { return Holder.INSTANCIA; }

    public String getRegiaoPadrao() { return regiaoPadrao; }
    public double getOrcamentoMensalMaximo() { return orcamentoMensalMaximo; }
}
