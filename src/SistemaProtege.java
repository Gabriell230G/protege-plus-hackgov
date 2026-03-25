import java.util.ArrayList;
import java.util.List;

public class SistemaProtege {

    private List<Denuncia> denuncias;

    public SistemaProtege() {
        denuncias = new ArrayList<>();
    }

    public void registrarDenuncia(Denuncia denuncia) {
        denuncias.add(denuncia);
        System.out.println("Denúncia registrada com protocolo: " + denuncia.getProtocolo());
    }

    public void listarDenuncias() {

        for (Denuncia d : denuncias) {
            d.exibirDenuncia();
            System.out.println("----------------------------------------------\n");
        }

    }
    public int totalDenuncias() {
        return denuncias.size();
    }

}
