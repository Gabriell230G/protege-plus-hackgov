public class ScoreSystem {

    public static ResultadoScore calcular(Denuncia d) {

        int score = 0;

        if (d.getTipo() != null && d.getDescricao() != null && !d.getDescricao().isEmpty()) {
            score += 20;
        }

        if (d.getEstado() != null && !d.getEstado().isEmpty()) score += 5;
        if (d.getCidade() != null && !d.getCidade().isEmpty()) score += 5;
        if (d.getLocal() != null && !d.getLocal().isEmpty()) score += 10;

        int descLen = d.getDescricao().length();

        if (descLen <= 200) score += 10;
        else if (descLen <= 500) score += 20;
        else score += 30;

        if (d.temContato()) score += 10;

        ClassificacaoScore classificacao;

        if (score <= 30) classificacao = ClassificacaoScore.BAIXA;
        else if (score <= 70) classificacao = ClassificacaoScore.MEDIA;
        else classificacao = ClassificacaoScore.ALTA;

        return new ResultadoScore(score, classificacao);
    }
}
