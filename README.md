Jeu des Quatre Couleurs
Contexte

TP de Conception et Programmation Objet (EPF, 2e année, 2026/2027), réalisé en binôme en Java avec NetBeans, en mode console.

Objectifs
Manipuler les tableaux, les saisies, les conditions et les boucles.
Structurer le programme avec des classes, des objets et des méthodes.
Concevoir une stratégie de jeu pour l'ordinateur.
Fonctionnalités réalisées
Partie à deux joueurs humains ou contre l'ordinateur.
Grille 4x4 pour chaque joueur et tirage au sort de deux pions.
Vérification des saisies (couleur et case).
Détection des alignements (lignes, colonnes, diagonales) et attribution des médailles.
Fin de partie : 4 médailles obtenues ou grille pleine.
Ordinateur : choisit la couleur selon les médailles de chacun, puis la case la plus favorable à un alignement.
Technologies utilisées

Java, NetBeans, Git, GitHub.

Historique

Ce projet était terminé avant sa mise sur GitHub. Les commits ont été effectués le même jour et reconstituent ses étapes à partir des versions conservées :

TP1 (30/09) : attributs et affichage de la grille;
début du TP2 (20/10) : 1re partie en cours ;
début du TP3 (21/10) : création de la classe Joueur ;
début du TP4 (04/11) : partie à deux et début du mode ordinateur ;
version finale.
## Exécution
Depuis la racine du dépôt, avec un JDK installé :

    javac -encoding UTF-8 -d out src/*.java
    java -cp out tpjeu.TPJeu
