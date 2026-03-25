import java.time.LocalDateTime;
import java.util.UUID;
import java.time.format.DateTimeFormatter;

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

    public Denuncia(String nome, String email, String telefone, String tipo,
                    String estado, String cidade, String local, String descricao) {

        if (tipo == null || tipo.isEmpty()) {
            throw new IllegalArgumentException("Tipo da denúncia é obrigatório");
        }

        if (descricao == null || descricao.isEmpty()) {
            throw new IllegalArgumentException("Descrição é obrigatória");
        }

        if (local == null || local.isEmpty()) {
            throw new IllegalArgumentException("Local é obrigatório");
        }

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
    }

    private String gerarProtocolo() {
        return "DEN-" + UUID.randomUUID().toString().substring(0,8);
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

    DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm:ss");
    public void exibirDenuncia() {
        System.out.println("🆔 Protocolo: " + protocolo);
        System.out.println("👤 Nome: " + nome);
        System.out.println("📂 Tipo: " + tipo);
        System.out.println("📍 Local: " + local);
        System.out.println("📝 Descrição: " + descricao);
        System.out.println("📅 Data: " + data.format(formatter));
    }
}
