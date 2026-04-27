import chatbot.Chatbot;

import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        SistemaProtege sistema = new SistemaProtege();
        Chatbot chatbot = new Chatbot();
        Scanner sc = new Scanner(System.in);

        while (true) {
            System.out.println("\n==== PROTEGE+ ====");
            System.out.println("1 - Nova denúncia");
            System.out.println("2 - Usar exemplo");
            System.out.println("3 - Consultar denúncia");
            System.out.println("4 - Dashboard");
            System.out.println("5 - VigIA (chatbot)");
            System.out.println("0 - Sair");

            String op = sc.nextLine();

            switch (op) {
                case "1":
                    Denuncia d = criarDenunciaReal(sc);
                    sistema.registrarDenuncia(d);
                    break;

                case "2":
                    Denuncia exemplo = criarExemplo();
                    sistema.registrarDenuncia(exemplo);
                    break;

                case "3":
                    System.out.print("Digite o protocolo: ");
                    String protocolo = sc.nextLine();
                    Denuncia encontrada = sistema.buscarPorProtocolo(protocolo);

                    if (encontrada != null) {
                        encontrada.exibirDenuncia();
                    } else {
                        System.out.println("Denúncia não encontrada.");
                    }
                    break;

                case "4":
                    sistema.exibirDashboard();
                    break;

                case "5":
                    chatbot.iniciar();
                    break;

                case "0":
                    System.exit(0);
            }
        }
    }

    private static Denuncia criarDenunciaReal(Scanner sc) {

        System.out.println("\n==== NOVA DENÚNCIA ====");
        System.out.println("Você pode denunciar de forma ANÔNIMA ou se identificar.");
        System.out.println("1 - Quero ser anônimo");
        System.out.println("2 - Quero me identificar");

        String opcao = sc.nextLine();

        String nome = "";
        String email = "";
        String telefone = "";

        if (opcao.equals("2")) {
            System.out.print("Seu nome: ");
            nome = sc.nextLine();

            System.out.print("Email: ");
            email = sc.nextLine();

            System.out.print("Telefone: ");
            telefone = sc.nextLine();
        } else {
            System.out.println("✔ Denúncia anônima selecionada.\n");
        }

        // TIPO GUIADO
        System.out.println("\nQual o tipo da denúncia?");
        System.out.println("1 - Violência doméstica");
        System.out.println("2 - Assédio");
        System.out.println("3 - Abuso");
        System.out.println("4 - Discriminação");
        System.out.println("5 - Não sei / Outro");

        String tipoOp = sc.nextLine();
        String tipo;

        switch (tipoOp) {
            case "1": tipo = "Violência doméstica"; break;
            case "2": tipo = "Assédio"; break;
            case "3": tipo = "Abuso"; break;
            case "4": tipo = "Discriminação"; break;
            default: tipo = "Outro"; break;
        }

        // LOCAL MAIS GUIADO
        System.out.println("\nOnde aconteceu?");
        System.out.print("Estado (ex: SP): ");
        String estado = sc.nextLine();

        System.out.print("Cidade: ");
        String cidade = sc.nextLine();

        System.out.println("Descreva o local (pode ser aproximado)");
        System.out.println("Ex: 'Rua perto de um mercado' ou 'casa azul na esquina'");
        String local = sc.nextLine();

        // DESCRIÇÃO MAIS HUMANA
        System.out.println("\nDescreva o que aconteceu:");
        System.out.println("(Escreva do seu jeito, não precisa ser perfeito)");
        String descricao = sc.nextLine();

        System.out.println("\n✔ Denúncia preenchida com sucesso!");

        return new Denuncia(nome, email, telefone, tipo, estado, cidade, local, descricao);
    }

    private static Denuncia criarExemplo() {
        return new Denuncia(
                "Anônimo", "", "",
                "Violência doméstica",
                "SP", "São Paulo",
                "Rua A, 120",
                "Agressões frequentes na residência"
        );
    }
}