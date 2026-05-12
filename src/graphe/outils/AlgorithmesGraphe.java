package graphe.outils;

import graphe.modele.IGraphe;
import graphe.modele.IEntite;
import graphe.modele.NatureRelation;
import graphe.modele.RelationEntrante;

import java.util.HashSet;
import java.util.Set;

public final class AlgorithmesGraphe {

    private AlgorithmesGraphe() {}

    public static Set<IEntite> dependantsDirects(IGraphe graphe, IEntite cible) {
        Set<IEntite> resultat = new HashSet<>();

        for (RelationEntrante re : graphe.relationsEntrantes(cible)) {
            if (re.nature().estDependanceStatique()) {
                resultat.add(re.source());
            }
        }

        return resultat;
    }

    public static Set<IEntite> dependantsElargis(IGraphe graphe, IEntite cible) {
        Set<IEntite> resultat = new HashSet<>();

        for (IEntite dependant : dependantsDirects(graphe, cible)) {
            resultat.add(dependant);
            remonterParContenance(graphe, dependant, resultat);
        }

        return resultat;
    }

    private static void remonterParContenance(IGraphe graphe, IEntite entite, Set<IEntite> resultat) {
        for (RelationEntrante re : graphe.relationsEntrantes(entite)) {
            if (re.nature() != NatureRelation.CONTIENT) {
                continue;
            }

            IEntite conteneur = re.source();

            if (conteneur.estType()) {
                // Inner class → on ajoute et on continue de remonter
                resultat.add(conteneur);
                remonterParContenance(graphe, conteneur, resultat);
            } else {
                // Package → on ajoute et on s'arrête
                resultat.add(conteneur);
            }
        }
    }
}