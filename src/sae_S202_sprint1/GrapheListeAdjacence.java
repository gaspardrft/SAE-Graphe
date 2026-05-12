package sae_S202_sprint1;

import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;

public class GrapheListeAdjacence implements IGraphe {

    private final Map<String, Map<String, String>> adjacence;

    public GrapheListeAdjacence() {
        this.adjacence = new HashMap<>();
    }

    @Override
    public void ajouterSommet(String sommet) {
        adjacence.putIfAbsent(sommet, new HashMap<>());
    }

    @Override
    public void ajouterArete(String source, String dest) {
        ajouterArete(source, dest, null);
    }

    @Override
    public void ajouterArete(String source, String dest, String etiquette) {
        ajouterSommet(source);
        ajouterSommet(dest);
        adjacence.get(source).put(dest, etiquette);
    }

    @Override
    public boolean contientSommet(String sommet) {
        return adjacence.containsKey(sommet);
    }

    @Override
    public Set<String> getSommets() {
        return new HashSet<>(adjacence.keySet());
    }

    @Override
    public int nombreSommets() {
        return adjacence.size();
    }

    @Override
    public boolean contientArete(String source, String dest) {
        return adjacence.containsKey(source)
                && adjacence.get(source).containsKey(dest);
    }

    @Override
    public String getEtiquette(String source, String dest) {
        if (!contientArete(source, dest)) return null;
        return adjacence.get(source).get(dest);
    }

    @Override
    public int nombreAretes() {
        int total = 0;
        for (Map<String, String> voisins : adjacence.values()) {
            total += voisins.size();
        }
        return total;
    }

    @Override
    public Set<String> getSuccesseurs(String sommet) {
        if (!contientSommet(sommet)) return new HashSet<>();
        return new HashSet<>(adjacence.get(sommet).keySet());
    }

    @Override
    public Set<String> getPredecesseurs(String sommet) {
        Set<String> predecesseurs = new HashSet<>();
        for (Map.Entry<String, Map<String, String>> entree : adjacence.entrySet()) {
            // Si le sommet source pointe vers notre sommet cible
            if (entree.getValue().containsKey(sommet)) {
                predecesseurs.add(entree.getKey());
            }
        }
        return predecesseurs;
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder("GrapheListeAdjacence {\n");
        for (Map.Entry<String, Map<String, String>> entree : adjacence.entrySet()) {
            sb.append("  ").append(entree.getKey()).append(" ->");
            for (Map.Entry<String, String> arete : entree.getValue().entrySet()) {
                sb.append(" [").append(arete.getKey());
                if (arete.getValue() != null) {
                    sb.append(" (").append(arete.getValue()).append(")");
                }
                sb.append("]");
            }
            sb.append("\n");
        }
        sb.append("}");
        return sb.toString();
    }
}
