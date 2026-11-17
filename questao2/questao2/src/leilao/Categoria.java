package leilao;

import comissao.RegraComissao;

// RNF02
public record Categoria(String nome, RegraComissao regraPadrao) {
}
