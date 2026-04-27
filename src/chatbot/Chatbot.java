package chatbot;

import java.util.*;

public class Chatbot {

    private Map<String, ChatbotNode> tree = new HashMap<>();
    private Scanner scanner = new Scanner(System.in);

    private String current = "main";
    private Stack<String> history = new Stack<>();

    public Chatbot() {
        init();
    }

    private void init() {

        // MENU PRINCIPAL
        tree.put("main", new ChatbotNode(
                "main",
                "Como posso te ajudar?",
                Arrays.asList(
                        new ChatbotOption("1", "Fazer denúncia"),
                        new ChatbotOption("2", "Dúvidas"),
                        new ChatbotOption("3", "Tipos de denúncia"),
                        new ChatbotOption("4", "Segurança"),
                        new ChatbotOption("5", "Acompanhar denúncia"),
                        new ChatbotOption("6", "Emergência")
                ),
                false
        ));

        // DENÚNCIA
        tree.put("1", new ChatbotNode(
                "1",
                "Você pode fazer uma denúncia de forma simples e até anônima.\nQuer ajuda para preencher?",
                null,
                true
        ));

        // DÚVIDAS (submenu)
        tree.put("2", new ChatbotNode(
                "2",
                "Qual sua dúvida?",
                Arrays.asList(
                        new ChatbotOption("2.1", "Não sei o local"),
                        new ChatbotOption("2.2", "Não tenho todas infos"),
                        new ChatbotOption("2.3", "Foi há muito tempo"),
                        new ChatbotOption("2.4", "Tenho medo de errar")
                ),
                false
        ));

        tree.put("2.1", new ChatbotNode("2.1",
                "Sem problema 👍\nVocê pode descrever o local como lembrar.",
                null, true));

        tree.put("2.2", new ChatbotNode("2.2",
                "Mesmo incompleto já ajuda muito.",
                null, true));

        tree.put("2.3", new ChatbotNode("2.3",
                "Ainda é importante denunciar.",
                null, true));

        tree.put("2.4", new ChatbotNode("2.4",
                "Não precisa escrever perfeito.\nSó seja claro.",
                null, true));

        // TIPOS
        tree.put("3", new ChatbotNode(
                "3",
                "Escolha um tipo:",
                Arrays.asList(
                        new ChatbotOption("3.1", "Violência doméstica"),
                        new ChatbotOption("3.2", "Assédio"),
                        new ChatbotOption("3.3", "Abuso"),
                        new ChatbotOption("3.4", "Discriminação")
                ),
                false
        ));

        tree.put("3.1", new ChatbotNode("3.1", "Acontece em relações próximas.", null, true));
        tree.put("3.2", new ChatbotNode("3.2", "Comportamento constrangedor repetido.", null, true));
        tree.put("3.3", new ChatbotNode("3.3", "Ultrapassa limites e causa dano.", null, true));
        tree.put("3.4", new ChatbotNode("3.4", "Tratamento injusto.", null, true));

        // SEGURANÇA
        tree.put("4", new ChatbotNode(
                "4",
                "Sua denúncia pode ser anônima e protegida.",
                null,
                true
        ));

        // ACOMPANHAR
        tree.put("5", new ChatbotNode(
                "5",
                "Você pode acompanhar pelo protocolo.\nQuer ver os status?",
                null,
                true
        ));

        // EMERGÊNCIA
        tree.put("6", new ChatbotNode(
                "6",
                "⚠️ Se for urgente ligue:\n190 Polícia\n192 SAMU\n193 Bombeiros",
                null,
                true
        ));
    }

    public void iniciar() {

        current = "main";
        history.clear();

        while (true) {

            ChatbotNode node = tree.get(current);

            System.out.println("\n🤖 " + node.getMensagem());

            if (!node.isFinal()) {
                for (ChatbotOption opt : node.getOpcoes()) {
                    System.out.println(opt.getId() + " - " + opt.getLabel());
                }
            }

            System.out.println("0 - Voltar");
            System.out.println("9 - Menu principal");
            System.out.println("X - Sair");

            String input = scanner.nextLine().toLowerCase();

            if (input.equals("x")) break;

            if (input.equals("9")) {
                current = "main";
                history.clear();
                continue;
            }

            if (input.equals("0")) {
                if (!history.isEmpty()) {
                    current = history.pop();
                } else {
                    current = "main";
                }
                continue;
            }

            processInput(input);
        }
    }

    private void processInput(String input) {

        // Se digitou ID direto
        if (tree.containsKey(input)) {
            history.push(current);
            current = input;
            return;
        }

        // INTELIGÊNCIA BÁSICA
        if (input.contains("denuncia")) {
            goTo("1");
        } else if (input.contains("duvida")) {
            goTo("2");
        } else if (input.contains("tipo")) {
            goTo("3");
        } else if (input.contains("segur")) {
            goTo("4");
        } else if (input.contains("status") || input.contains("protocolo")) {
            goTo("5");
        } else if (input.contains("emerg")) {
            goTo("6");
        } else {
            System.out.println("🤖 Não entendi muito bem... tenta escolher uma opção ou digitar diferente.");
        }
    }

    private void goTo(String id) {
        history.push(current);
        current = id;
    }
}