public class Main {

    public static void main(String[] args) {

        SistemaProtege sistema = new SistemaProtege();

        Denuncia d1 = new Denuncia(
                "Anônimo",
                "",
                "",
                "Violência doméstica",
                "SP",
                "São Paulo",
                "Rua A, 120",
                "Discussões e agressões frequentes"
        );

        Denuncia d2 = new Denuncia(
                "João",
                "joao@email.com",
                "119999999",
                "Assédio",
                "RJ",
                "Rio de Janeiro",
                "Empresa XYZ",
                "Situação de constrangimento no trabalho"
        );

        sistema.registrarDenuncia(d1);
        sistema.registrarDenuncia(d2);

        System.out.println("\n===============> Lista de denúncias <===============");
        sistema.listarDenuncias();

        System.out.println("Total de denúncias: " + sistema.totalDenuncias());
    }
}