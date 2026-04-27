package chatbot;

import java.util.List;

public class ChatbotNode {

    private String id;
    private String mensagem;
    private List<ChatbotOption> opcoes;
    private boolean isFinal;

    public ChatbotNode(String id, String mensagem, List<ChatbotOption> opcoes, boolean isFinal) {
        this.id = id;
        this.mensagem = mensagem;
        this.opcoes = opcoes;
        this.isFinal = isFinal;
    }

    public String getMensagem() { return mensagem; }
    public List<ChatbotOption> getOpcoes() { return opcoes; }
    public boolean isFinal() { return isFinal; }
}