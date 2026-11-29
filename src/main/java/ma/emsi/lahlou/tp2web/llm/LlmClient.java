package ma.emsi.lahlou.tp2web.llm;

import dev.langchain4j.data.message.AiMessage;
import dev.langchain4j.data.message.SystemMessage;
import dev.langchain4j.data.message.UserMessage;
import dev.langchain4j.memory.ChatMemory;
import dev.langchain4j.memory.chat.MessageWindowChatMemory;
import dev.langchain4j.model.google.genai.GoogleGenAiChatModel;
import dev.langchain4j.service.AiServices;
import jakarta.enterprise.context.Dependent;

import java.io.Serializable;
import java.time.Duration;
import java.util.ArrayList;
import java.util.List;

@Dependent
public class LlmClient implements Serializable {
    private static final int TAILLE_MEMOIRE = 20;
    private final List<Echange> historique = new ArrayList<>();
    private String systemRole;
    private transient ChatMemory chatMemory;
    private transient Assistant assistant;

    public void setSystemRole(String systemRole) {
        this.systemRole = systemRole;
        historique.clear();
        assistant = null;
        chatMemory = null;
    }

    public String envoyerRequete(String question) {
        if (assistant == null) {
            creerAssistant();
        }
        try {
            String reponse = assistant.chat(question);
            historique.add(new Echange(question, reponse));
            if (historique.size() > TAILLE_MEMOIRE / 2) {
                historique.removeFirst();
            }
            return reponse;
        } catch (RuntimeException erreur) {
            // Une tentative échouée ne doit pas rester dans la mémoire de la vue.
            assistant = null;
            chatMemory = null;
            throw erreur;
        }
    }

    private void creerAssistant() {
        String cle = System.getenv("GEMINI_KEY");
        if (cle == null || cle.isBlank()) {
            throw new IllegalStateException("La variable GEMINI_KEY est absente.");
        }

        chatMemory = MessageWindowChatMemory.withMaxMessages(TAILLE_MEMOIRE);
        if (systemRole != null && !systemRole.isBlank()) {
            chatMemory.add(SystemMessage.from(systemRole));
        }
        for (Echange echange : historique) {
            chatMemory.add(UserMessage.from(echange.question()));
            chatMemory.add(AiMessage.from(echange.reponse()));
        }

        assistant = AiServices.builder(Assistant.class)
                .chatModel(GoogleGenAiChatModel.builder()
                        .apiKey(cle)
                        .modelName("gemini-3.5-flash-lite")
                        .timeout(Duration.ofSeconds(60))
                        .maxRetries(0)
                        .build())
                .chatMemory(chatMemory)
                .build();
    }

    private record Echange(String question, String reponse) implements Serializable {
    }
}
