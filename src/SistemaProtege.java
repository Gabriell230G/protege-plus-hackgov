import java.util.ArrayList;
import java.util.List;

public class SistemaProtege {

    private List<Denuncia> denuncias;

    public SistemaProtege() {
        denuncias = new ArrayList<>();
    }

    public void registrarDenuncia(Denuncia d) {
        denuncias.add(d);
        System.out.println("Denúncia registrada! Protocolo: " + d.getProtocolo());
    }

    public Denuncia buscarPorProtocolo(String protocolo) {
        for (Denuncia d : denuncias) {
            if (d.getProtocolo().equals(protocolo)) {
                return d;
            }
        }
        return null;
    }

    public void exibirDashboard() {

        if (denuncias.isEmpty()) {
            System.out.println("\n📊 DASHBOARD");
            System.out.println("Nenhuma denúncia registrada ainda.");
            return;
        }

        int baixa = 0, media = 0, alta = 0;

        // Contadores extras
        java.util.Map<String, Integer> estados = new java.util.HashMap<>();
        java.util.Map<String, Integer> tipos = new java.util.HashMap<>();

        int somaScore = 0;

        for (Denuncia d : denuncias) {

            // Score
            switch (d.getClassificacao()) {
                case BAIXA: baixa++; break;
                case MEDIA: media++; break;
                case ALTA: alta++; break;
            }

            // Estado
            estados.put(d.getEstado(),
                    estados.getOrDefault(d.getEstado(), 0) + 1);

            // Tipo
            tipos.put(d.getTipo(),
                    tipos.getOrDefault(d.getTipo(), 0) + 1);

            somaScore += d.getScore(); // precisa criar getter
        }

        // Descobrir estado com mais ocorrências
        String estadoTop = "";
        int maxEstado = 0;

        for (String e : estados.keySet()) {
            if (estados.get(e) > maxEstado) {
                maxEstado = estados.get(e);
                estadoTop = e;
            }
        }

        // Descobrir tipo mais comum
        String tipoTop = "";
        int maxTipo = 0;

        for (String t : tipos.keySet()) {
            if (tipos.get(t) > maxTipo) {
                maxTipo = tipos.get(t);
                tipoTop = t;
            }
        }

        double mediaScore = somaScore / (double) denuncias.size();

        // EXIBIÇÃO
        System.out.println("\n📊 ==== DASHBOARD PROTEGE+ ====");
        System.out.println("📁 Total de denúncias: " + denuncias.size());

        System.out.println("\n📊 Qualidade das denúncias:");
        System.out.println("🔴 Baixa: " + baixa);
        System.out.println("🟡 Média: " + media);
        System.out.println("🟢 Alta: " + alta);

        System.out.println("\n📍 Localização:");
        System.out.println("🏆 Estado com mais denúncias: " + estadoTop + " (" + maxEstado + ")");

        System.out.println("\n📂 Tipos:");
        System.out.println("🔥 Mais comum: " + tipoTop + " (" + maxTipo + ")");

        System.out.println("\n📈 Indicadores:");
        System.out.printf("⭐ Score médio: %.2f\n", mediaScore);

        // Interpretação (isso aqui impressiona MUITO)
        System.out.println("\n🧠 Análise:");

        if (alta > media && alta > baixa) {
            System.out.println("✔ A maioria das denúncias está bem detalhada.");
        } else if (baixa > alta) {
            System.out.println("⚠ Muitas denúncias com poucos detalhes. Incentivar mais informações.");
        } else {
            System.out.println("ℹ Qualidade das denúncias está equilibrada.");
        }
    }
}