# TP 2 — Chat Web avec LangChain4j

Ismail LAHLOU — EMSI Rabat — numéro 16

Projet Web Java 25, Jakarta EE 11, JSF et PrimeFaces pour Payara. L’interface reprend le formulaire du TP 1 et la page d’accueil est `index.xhtml`.

- `Bb` conserve l’état de la vue JSF et délègue l’envoi à `LlmClient`.
- `LlmClient` est le bean CDI à compléter avec le modèle Gemini, le rôle choisi et la mémoire de conversation.
- `Assistant` définit la méthode de dialogue que LangChain4j implémentera.

Compiler sous Windows avec Java 25 :

```powershell
.\mvnw.cmd package
```

Déployer `target/tp2-web-lahlou-1.0-SNAPSHOT.war` dans Payara. L’envoi de questions sera disponible après l’intégration de Gemini via `GEMINI_KEY`.

[Énoncé de l’application Web](http://richard.grin.free.fr/emsi/rabat-ia/tp/tp2-langchain4j/index.html#appliweb)
