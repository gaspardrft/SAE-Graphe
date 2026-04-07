SAE 2.02 : Exploration Algorithmique d'un problème
Équipe (103) : 
- Gaspard Roffet
- Victor Lahalle
- Yanis Trebuchon Duclos

Synthèse du Sprint I : Représentation des graphes
Pour ce premier sprint, nous avons mis en place les structures de base pour représenter des diagrammes d'architecture sous forme de graphes orientés.

Réalisations :
Modélisation : Création d'une interface Graphe définissant les méthodes essentielles (ajout de sommets, d'arêtes avec ou sans étiquettes, navigation via successeurs/prédécesseurs).

Structures de données : Implémentation de deux variantes pour comparer les performances et l'usage mémoire:
- GrapheListeAdjacence : Utilise des HashMap imbriquées, optimale pour les graphes peu denses.
- GrapheMatriceAdjacence : Utilise une structure simulant une matrice pour un accès rapide aux arêtes.

Robustesse :
Couverture de code via des tests unitaires JUnit 5 (GrapheListeAdjacenceTest et GrapheMatriceAdjacenceTest) reprenant le cas concret du diagramme "Chenille" fourni dans le sujet.

Contraintes respectées :
- Les sommets sont identifiés de manière unique par des String (représentant les classes ou paquetages Java).
- Support des arêtes avec étiquettes optionnelles (ex: "create").
- Absence de multiplicités conformément aux instructions.
