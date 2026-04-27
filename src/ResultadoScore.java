public class ResultadoScore {

    private int score;
    private ClassificacaoScore classificacao;

    public ResultadoScore(int score, ClassificacaoScore classificacao) {
        this.score = score;
        this.classificacao = classificacao;
    }

    public int getScore() { return score; }
    public ClassificacaoScore getClassificacao() { return classificacao; }
}