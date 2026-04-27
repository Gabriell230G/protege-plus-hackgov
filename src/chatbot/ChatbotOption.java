package chatbot;

public class ChatbotOption {

    private String id;
    private String label;

    public ChatbotOption(String id, String label) {
        this.id = id;
        this.label = label;
    }

    public String getId() { return id; }
    public String getLabel() { return label; }
}