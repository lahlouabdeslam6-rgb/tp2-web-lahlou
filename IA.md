# TP 2 — Aide de ChatGPT pour le projet Web

ChatGPT a adapté la page JSF du TP 1, relié le client Gemini à la vue et exécuté les vérifications locales dans Payara. Les questions ci-dessous ont été formulées pour revoir les difficultés rencontrées.

## Donner un rôle au modèle et conserver le contexte

**Difficulté rencontrée.** Le premier essai avec « bonjour » donnait une salutation bilingue au lieu d’une traduction seule. Il fallait aussi vérifier que Gemini pouvait répondre à une deuxième question à partir du premier échange.

**Question de révision.** Comment la conversation garde-t-elle le rôle choisi et les messages précédents ?

**Explication.** Le rôle est ajouté comme message système. LangChain4j conserve les échanges dans la mémoire associée à la vue JSF. ChatGPT a précisé la consigne du traducteur puis vérifié la traduction, la mémoire et la réinitialisation avec « Nouveau chat ».

## Vérifier le déploiement dans Payara

**Difficulté rencontrée.** Au redéploiement, Payara a signalé qu’une application utilisait déjà le même chemin.

**Question de révision.** Pourquoi Payara refuse-t-il de charger deux modules Web sur le même chemin ?

**Explication.** Le chemin permet au serveur de savoir quelle application répond à la requête. ChatGPT a relancé le test dans un domaine local distinct, vérifié le formulaire et arrêté le serveur de test après l’essai.
