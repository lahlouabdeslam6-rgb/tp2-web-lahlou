package ma.emsi.lahlou.tp2web.llm;

import jakarta.enterprise.context.Dependent;

import java.io.Serializable;

@Dependent
public class LlmClient implements Serializable {
    public String envoyerRequete(String question) {
        throw new UnsupportedOperationException("Le client Gemini est à compléter.");
    }
}
