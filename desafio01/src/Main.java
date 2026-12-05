import aventureiro.Aventureiro;
import missao.Missao;
import missao.RankMissao;

public class Main {
    public static void main(String[] args) throws Exception {
        // 4.1 Aventureiro
        Aventureiro kufler = new Aventureiro("Kufler");

        // 4.2 Missões
        Missao cacaDeSlime = new Missao(
            "Caçada de Slime",
            RankMissao.FACIL,
            100
        );

        Missao coletaDeSuprimentos = new Missao(
            "Coleta de Suprimentos Médicos",
            RankMissao.FACIL,
            90
        );

        Missao cacaDeLobos = new Missao(
            "Caçada de Lobos",
            RankMissao.MEDIO,
            250
        );

        Missao trollSangrento = new Missao(
            "Troll Sangrento",
            RankMissao.DIFICIL,
            400
        );

        // 4.3 Pegar difícil
        kufler.aceitarEExecutar(trollSangrento);

        // 4.4 Completar duas missẽs faceis
        kufler.aceitarEExecutar(cacaDeSlime);
        kufler.aceitarEExecutar(coletaDeSuprimentos);

        // 4.5 Tentar repetir missão
        kufler.aceitarEExecutar(cacaDeSlime);

        // 4.6 Fazer a missao MEDIA
        kufler.aceitarEExecutar(cacaDeLobos);

        // Resumo
        kufler.exibirResumo();
    }
}
