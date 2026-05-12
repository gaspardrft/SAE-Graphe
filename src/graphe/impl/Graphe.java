package graphe.impl;

import graphe.modele.IEntite;
import graphe.modele.IGraphe;
import graphe.modele.NatureRelation;
import graphe.modele.RelationEntrante;
import graphe.modele.RelationSortante;

import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;

public final class Graphe implements IGraphe {

    private final Set<IEntite> entites = new HashSet<>();
    private final Map<IEntite, Set<RelationSortante>> sortantes = new HashMap<>();
    private final Map<IEntite, Set<RelationEntrante>> entrantes = new HashMap<>();

    @Override
    public boolean ajouterEntite(IEntite entite) {
        if (entites.contains(entite)) {
            return false;
        }
        entites.add(entite);
        sortantes.put(entite, new HashSet<>());
        entrantes.put(entite, new HashSet<>());
        return true;
    }

    @Override
    public boolean ajouterRelation(IEntite source, IEntite cible, NatureRelation nature) {
        ajouterEntite(source);
        ajouterEntite(cible);

        IEntite src = canonique(source);
        IEntite dst = canonique(cible);

        boolean nouvelle = sortantes.get(src).add(new RelationSortante(dst, nature));

        if (nouvelle) {
            entrantes.get(dst).add(new RelationEntrante(src, nature));
        }

        return nouvelle;
    }

    @Override
    public Set<IEntite> entites() {
        return Collections.unmodifiableSet(entites);
    }

    @Override
    public Set<RelationSortante> relationsSortantes(IEntite source) {
        Set<RelationSortante> rels = sortantes.get(source);
        return rels == null ? Collections.emptySet() : Collections.unmodifiableSet(rels);
    }

    @Override
    public Set<RelationEntrante> relationsEntrantes(IEntite cible) {
        Set<RelationEntrante> rels = entrantes.get(cible);
        return rels == null ? Collections.emptySet() : Collections.unmodifiableSet(rels);
    }

    private IEntite canonique(IEntite entite) {
        for (IEntite e : entites) {
            if (e.equals(entite)) {
                return e;
            }
        }
        throw new IllegalStateException("Entité introuvable : " + entite.nom());
    }
}
