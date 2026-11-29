# TP 2 — Aide de ChatGPT pour le projet Web

ChatGPT est intervenu dans l’adaptation de la page JSF, l’intégration de Gemini et les essais locaux. Les deux points ci-dessous détaillent les difficultés techniques rencontrées.

## Rôle du traducteur et mémoire du chat

**Difficulté.** Le premier essai avec « bonjour » donnait une salutation bilingue. Il fallait aussi vérifier que le chat gardait le premier échange en mémoire.

**Question de révision.** Où sont conservés le rôle choisi et les messages précédents ?

**Aide apportée.** ChatGPT a précisé la consigne du traducteur et vérifié que la mémoire associée à la vue gardait le contexte. Le test final a renvoyé « Hello » et le bouton « Nouveau chat » a vidé l’historique.

## Conflit de déploiement dans Payara

**Difficulté.** Le chemin de l’application était déjà occupé lors du redéploiement.

**Question de révision.** Comment retester le déploiement quand le chemin est déjà occupé ?

**Aide apportée.** ChatGPT a relancé le déploiement dans un domaine Payara local distinct. Le formulaire a été vérifié et le serveur de test arrêté ensuite.
