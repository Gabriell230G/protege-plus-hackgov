import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.UUID;

public class Denuncia {

    private String protocolo;
    private String nome;
    private String email;
    private String telefone;
    private String tipo;
    private String estado;
    private String cidade;
    private String local;
    private String descricao;
    private LocalDateTime data;

    private int score;
    private ClassificacaoScore classificacao;
    private StatusDenuncia status;

    public Denuncia(String nome, String email, String telefone, String tipo,
                    String estado, String cidade, String local, String descricao) {

        if (tipo == null || tipo.isEmpty())
            throw new IllegalArgumentException("Tipo é obrigatório");

        if (descricao == null || descricao.isEmpty())
            throw new IllegalArgumentException("Descrição é obrigatória");

        if (local == null || local.isEmpty())
            throw new IllegalArgumentException("Local é obrigatório");

        this.protocolo = gerarProtocolo();
        this.nome = nome;
        this.email = email;
        this.telefone = telefone;
        this.tipo = tipo;
        this.estado = estado;
        this.cidade = cidade;
        this.local = local;
        this.descricao = descricao;
        this.data = LocalDateTime.now();

        this.status = StatusDenuncia.RECEBIDA;

        calcularScore();
    }

    private String gerarProtocolo() {
        return "DEN-" + UUID.randomUUID().toString().substring(0, 8);
    }

    private void calcularScore() {
        ResultadoScore resultado = ScoreSystem.calcular(this);
        this.score = resultado.getScore();
        this.classificacao = resultado.getClassificacao();
    }

    public boolean temContato() {
        return (nome != null && !nome.isEmpty()) ||
                (email != null && !email.isEmpty()) ||
                (telefone != null && !telefone.isEmpty());
    }

    public ClassificacaoScore getClassificacao() {
        return classificacao;
    }

    public String getProtocolo() {
        return protocolo;
    }

    public String getTipo() {
        return tipo;
    }

    public String getEstado() {
        return estado;
    }

    public String getCidade() {
        return cidade;
    }

    public String getLocal() {
        return local;
    }

    public String getDescricao() {
        return descricao;
    }

    public void atualizarStatus(StatusDenuncia novoStatus) {
        this.status = novoStatus;
    }

    public void exibirDenuncia() {
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm");

        System.out.println("\n🆔 Protocolo: " + protocolo);
        System.out.println("📂 Tipo: " + tipo);
        System.out.println("📍 Local: " + cidade + " - " + estado);
        System.out.println("📝 Descrição: " + descricao);
        System.out.println("📊 Score: " + score + " (" + classificacao + ")");
        System.out.println("📌 Status: " + status);
        System.out.println("📅 Data: " + data.format(formatter));
    }

    public int getScore() {
        return score;
    }
}