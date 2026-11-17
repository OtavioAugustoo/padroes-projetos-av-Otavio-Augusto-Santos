package servico;

import util.Moeda;

import java.math.BigDecimal;

// RF08 - Decorator: ConcreteDecorator
public class CertificadoAutenticidade extends ServicoAdicional {
    private static final BigDecimal CUSTO = Moeda.valor("300.00");

    public CertificadoAutenticidade(Compra compra) { super(compra); }

    @Override protected String getDescricao() { return "Certificado de autenticidade"; }
    @Override protected BigDecimal getCusto() { return CUSTO; }
}
