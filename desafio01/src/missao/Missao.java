package missao;

public class Missao {
    private String titulo;
    private RankMissao rank;
    private int recompensaOuro;
    private boolean concluida;

    public Missao(
        String titulo,
        RankMissao rank,
        int recompensaOuro
    ) {
        this.titulo = titulo;
        this.rank = rank;
        this.recompensaOuro = recompensaOuro;
        this.concluida = false;
    }

    public void concluir() {
        // Verifica se já está concluido
        if (this.concluida) {
            return;
        }

        this.concluida = true;
    }

    public boolean nivelSuficiente(int nivelAventureiro) {
        /*
        FACIL -> nível >= 1
        MEDIO -> nível >= 3
        DIFICIL -> nível >= 5
        */
       if (this.rank == RankMissao.DIFICIL && nivelAventureiro < 5) {
            return false;
       }

       if (this.rank == RankMissao.MEDIO && nivelAventureiro < 3 ) {
            return false;
       }

       // Dificuldade sempre inicia em 1 então pode realizar missoes facil, não precisa de validar.
       return true;
    }


    // Getters
    public String getTitulo() {
        return this.titulo;
    }
    public RankMissao getRankMissao() {
        return this.rank;
    }
    public int getRecompensaOuro() {
        return this.recompensaOuro;
    }
    public boolean getConcluida() {
        return this.concluida;
    }
}
