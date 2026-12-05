package aventureiro;

import java.util.ArrayList;

import missao.Missao;

public class Aventureiro {
    private String nome;
    private int nivel;
    private int ouro;
    private ArrayList<Missao> missoesConcluidas;

    public Aventureiro(String nome) {
        this.nome = nome;
        
        this.nivel = 1;
        this.ouro = 0;
        this.missoesConcluidas = new ArrayList<>();
    }

    public void aceitarEExecutar(Missao missao) {
        // 1. Missao concluida?
        if (missao.getConcluida()) {
            // Se concluida visa e retorna
            System.out.printf(
                "A missão '%s' está conclúida e não pode ser aceita!\n \n",
                missao.getTitulo()
            );
            return;
        }

        // 2. Valida nivel para missao
        if (!missao.nivelSuficiente(this.nivel)) {
            System.out.printf(
                "O %s não tem nível suficiente para aceitar a missão '%s' de rank %s\n \n ",
                this.nome, missao.getTitulo(), missao.getRankMissao()
            );
            return;
        }

        // 3. Validações feitas
        missao.concluir(); // Conclui a missão
        this.ouro += missao.getRecompensaOuro(); // Adiciona o ouro ao aventureiro
        this.missoesConcluidas.addLast(missao); // Adiciona em ultimo na lista a missao concluida
        this.nivel += 1; // Sobre o nível após missao concluida.

        // Imprime console resumo da missao.
        String sucessoLog = "SUCESSO! Missão '%s' de rank '%s' foi conclúida com sucesso, e o aventureiro '%s' obteve uma recompensa de %d gold\n \n";

        System.out.printf(
            sucessoLog,
            missao.getTitulo(),
            missao.getRankMissao(),
            this.nome,
            missao.getRecompensaOuro()
        );
    }

    public void exibirResumo() {
        System.out.printf(
            "Aventureiro: %s\nNível: %d\nTotal de Ouro:  %d\nMissões: ",
            this.nome,
            this.nivel,
            this.ouro
        );

        if (this.missoesConcluidas.isEmpty()) {
            System.out.println(" Nenhuma missão conclúida");
            return;
        }

        System.out.println(); // Quebra de linha
        for (Missao missao: this.missoesConcluidas) {
            System.out.println(" - " + missao.getTitulo());
        }
    }

    // Getters
    public String getNome() {
        return this.nome;
    }
    public int getOuro() {
        return this.ouro;
    }
    public int getNivel() {
        return this.nivel;
    }
    public ArrayList<Missao> getMissoesConcluidas() {
        return this.missoesConcluidas;
    }
}
