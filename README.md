# TP 2 — Chat Web avec LangChain4j

Ismail LAHLOU — EMSI Rabat — numéro 16

Projet Web Java 25, Jakarta EE 11, JSF et PrimeFaces pour Payara. L’interface reprend le formulaire du TP 1 et la page d’accueil est `index.xhtml`.

- `Bb` conserve l’état de la vue JSF et délègue l’envoi à `LlmClient`.
- `LlmClient` configure Gemini, le rôle choisi et la mémoire de conversation. Chaque nouvelle vue repart sans historique.
- `Assistant` définit la méthode de dialogue implémentée par LangChain4j.

Compiler sous Windows avec Java 25 :

```powershell
.\mvnw.cmd package
```

Déployer `target/tp2-web-lahlou-1.0-SNAPSHOT.war` dans Payara avec `GEMINI_KEY` dans l’environnement du serveur. Choisir le rôle de traducteur et envoyer « bonjour » pour vérifier le rôle système.

[Énoncé de l’application Web](http://richard.grin.free.fr/emsi/rabat-ia/tp/tp2-langchain4j/index.html#appliweb)
