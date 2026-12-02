package br.edu.biblioteca;

/** Perfis de usuario da biblioteca, com limite de livros e prazo de devolucao. */
public enum Perfil {
    GRADUACAO(3, 15),
    POS_GRADUACAO(5, 30),
    PROFESSOR(10, 45);

    private final int limiteLivros;
    private final int prazoDias;

    Perfil(int limiteLivros, int prazoDias) {
        this.limiteLivros = limiteLivros;
        this.prazoDias = prazoDias;
    }

    public int getLimiteLivros() {
        return limiteLivros;
    }

    public int getPrazoDias() {
        return prazoDias;
    }
}
