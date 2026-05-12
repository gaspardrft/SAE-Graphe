# SAE 2.02 : Exploration Algorithmique d'un problème

## Équipe (103)

- Gaspard Roffet
- Victor Lahalle
- Yanis Trebuchon Duclos

---

## Sprint 1 : Représentation des graphes

Pour ce premier sprint, nous avons mis en place les structures de base pour représenter des diagrammes d'architecture sous forme de graphes orientés.

**Modélisation :** Création d'une interface Graphe définissant les méthodes essentielles (ajout de sommets, d'arêtes avec ou sans étiquettes, navigation via successeurs/prédécesseurs).

**Structures de données :** Implémentation de deux variantes pour comparer les performances et l'usage mémoire :
- `GrapheListeAdjacence` : utilise des HashMap imbriquées, optimale pour les graphes peu denses.
- `GrapheMatriceAdjacence` : utilise une structure simulant une matrice pour un accès rapide aux arêtes.

**Robustesse :** Couverture de code via des tests unitaires JUnit 5 (`GrapheListeAdjacenceTest` et `GrapheMatriceAdjacenceTest`) reprenant le cas concret du diagramme "Chenille" fourni dans le sujet.

**Contraintes respectées :**
- Les sommets sont identifiés de manière unique par des `String` (représentant les classes ou paquetages Java).
- Support des arêtes avec étiquettes optionnelles (ex: `"create"`).
- Absence de multiplicités conformément aux instructions.

---

## Sprint Final : Algorithmes sur graphes de dépendances

Pour ce sprint final, nous avons adapté notre implémentation à l'interface `IGraphe` fournie et développé des algorithmes génériques sur les graphes.

**Exercice A — Implémentation de `IGraphe` :** Création de la classe `Graphe` dans le package `graphe.impl`, implémentant l'interface `IGraphe`. Les sommets sont désormais des objets `IEntite` (nom + type) et les arêtes utilisent l'enum `NatureRelation` (CONTIENT, DEPEND_DE, CREE, SOUS_TYPE_DE, AGREGE). Les méthodes `entites()`, `relationsSortantes()` et `relationsEntrantes()` retournent des vues non modifiables. 38 tests passés au total (`GrapheTest`, `ImporteurPlantUmlTest`, `ImportExportPlantUmlTest`).

**Exercice B — Algorithmes génériques :** Implémentation de deux méthodes statiques dans `AlgorithmesGraphe`, utilisant uniquement l'interface `IGraphe` :
- `dependantsDirects` : retourne les entités ayant une dépendance statique directe vers la cible.
- `dependantsElargis` : remonte par contenance depuis chaque dépendant direct, en traversant les types contenants et en s'arrêtant au premier package rencontré (inclus), sans jamais remonter au-delà. 13 tests passés.