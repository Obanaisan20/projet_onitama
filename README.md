# Onitama — Projet Java

Adaptation en Java du jeu de plateau **Onitama**, réalisée dans le cadre du module **CPO** à l'**EPF Montpellier** (2e année, 2026-2027).

## 👥 Équipe

- **Théo AMIRDA**
- **Eliot LEGER**
- **Angelina MAIRONE**

## 🎯 Le jeu

Onitama est un jeu de stratégie abstrait pour deux joueurs, inspiré des arts martiaux. Chaque joueur dirige un **Maître** et quatre **Élèves** sur un plateau de 5×5 cases.

```
 E  E  M  E  E    ← Joueur 2
 .  .  .  .  .
 .  .  .  .  .
 .  .  .  .  .
 E  E  M  E  E    ← Joueur 1

 M = Maître   E = Élève
```

### Règles principales

- **Les cartes** : 5 cartes de déplacement sont tirées en début de partie (sur 16). Chaque joueur en reçoit 2, la 5e est posée à côté du plateau.
- **Un tour** : le joueur choisit une de ses 2 cartes et déplace une de ses pièces selon le motif indiqué. La carte jouée part ensuite à l'adversaire, et le joueur récupère la carte en attente : chacun a donc toujours 2 cartes en main.
- **Capture** : une pièce qui arrive sur une case occupée par une pièce adverse la capture. On ne peut pas aller sur une case occupée par sa propre pièce ni sortir du plateau.
- **Victoire**, de deux façons :
  - **Voie de la Pierre** : capturer le Maître adverse.
  - **Voie du Ruisseau** : amener son Maître sur la case de départ du Maître adverse (le Temple).

## ✅ Fonctionnalités visées

- [ ] Modélisation du plateau, des pièces et des joueurs
- [ ] Gestion des 16 cartes et tirage aléatoire des 5 cartes de la partie
- [ ] Vérification des déplacements possibles et des captures
- [ ] Échange des cartes à chaque tour
- [ ] Détection des deux conditions de victoire
- [ ] Affichage du plateau et interaction avec les joueurs

## 🛠️ Technologies

- **Java** (JDK 26, version configurée dans le projet)
- **NetBeans** (projet Ant)
- **Git / GitHub** pour le travail en équipe

## ▶️ Lancer le projet

```bash
git clone https://github.com/Obanaisan20/projet_onitama.git
```

Puis dans NetBeans : **File → Open Project**, sélectionner `projet_onitama`, et lancer avec **Run** (F6).

En ligne de commande (avec Ant installé) :

```bash
cd projet_onitama
ant run
```



Écrire ça dans MainConsole:

public static void main(String[] args) {
javax.swing.SwingUtilities.invokeLater(
() -> new FenetreJeu().setVisible(true));
}
