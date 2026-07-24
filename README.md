# 🏜️ Le Désert Interdit (Java / Swing)

Projet de programmation orientée objet réalisé en Java dans le cadre du module de POO à l'Université Paris-Saclay.


## 📌 Présentation
Développement d'une adaptation du jeu de plateau coopératif *Le Désert Interdit*. L'application repose sur une architecture MVC rigoureuse, intégrant un plateau de jeu dynamique, la gestion de rôles d'aventuriers uniques, un système de pioche et d'événements, ainsi qu'une interface graphique interactive.

## 🛠️ Fonctionnalités & Aspects Techniques

* **Architecture MVC & Design Pattern Observateur :**
  * Découpage propre en 5 packages (`modele`, `vue`, `controleur`, `images`, `test`) pour assurer un découplage total entre l'état du jeu et l'Interface].
  * Synchronisation en temps réel des vues de l'interface via le patron de conception **Observateur / Observable**.
* **Modélisation & Moteur du Plateau :**
  * Hiérarchie de classes abstraites (`Case`, `Tuile`) et utilisation du polymorphisme pour décliner les types de terrain (`Oasis`, `Tunnel`, `Piste`, `Engrenage`, `OeilTempete`).
  * Gestion dynamique du niveau de sable, des déplacements de l'Œil de la Tempête et de la révélation des pièces de la machine volante.
* **Gameplay, Rôles & Pile d'Événements :**
  * Implémentation des capacités spéciales de 4 rôles jouables : *Archéologue*, *Alpiniste*, *Porteuse d'eau* et *Explorateur*.
  * Système de cartes Tempête géré sous forme de pile (*Stack*) se remélangeant automatiquement à l'épuisement.
* **Interface Graphique  (Swing / Graphics2D) :**
  * Composants personnalisés (`VueDesert`, `VueJoueurs`, `VueCommande`, `VueAccueil`) orchestrés par une fenêtre principale (`VueModele`).
  * Calcul trigonométrique circulaire pour le rendu graphique fluide de plusieurs pions-joueurs positionnés sur une même tuile sans chevauchement.
  * Intégration d'assets graphiques 2D (style *pixel art*) générés et optimisés pour le projet.

## 🎮 Actions du Jeu
* **Aventurier :** Déplacer, désensabler une tuile, ramasser une pièce de machine.
* **Tour de jeu :** Effectuer ses actions puis valider la fin de tour pour déclencher le tirage des cartes Tempête.

## 🛠️ Technologies utilisées
* **Langage :** Java (POO / Swing / Graphics2D)
* **Architecture :** MVC, Design Pattern Observateur / Observable
* **Tests :** JUnit (Suite de tests unitaires du modèle)
