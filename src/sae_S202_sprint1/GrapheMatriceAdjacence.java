package sae_S202_sprint1;

import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;

public class GrapheMatriceAdjacence implements IGraphe {

    private final Set<String> sommets;

    private final Map<String, Map<String, String>> matrice;

    public GrapheMatriceAdjacence() {
        this.sommets = new HashSet<>();
        this.matrice = new HashMap<>();
    }

    @Override
    public void ajouterSommet(String sommet) {
        if (sommets.contains(sommet)) return;

        sommets.add(sommet);

        matrice.put(sommet, new HashMap<>());
    }

    @Override
    public void ajouterArete(String source, String dest) {
        ajouterArete(source, dest, null);
    }

    @Override
    public void ajouterArete(String source, String dest, String etiquette) {
        ajouterSommet(source);
        ajouterSommet(dest);
        matrice.get(source).put(dest, etiquette);
    }

    @Override
    public boolean contientSommet(String sommet) {
        return sommets.contains(sommet);
    }

    @Override
    public Set<String> getSommets() {
        return new HashSet<>(sommets);
    }

    @Override
    public int nombreSommets() {
        return sommets.size();
    }

    @Override
    public boolean contientArete(String source, String dest) {
        return matrice.containsKey(source)
                && matrice.get(source).containsKey(dest);
    }

    @Override
    public String getEtiquette(String source, String dest) {
        if (!contientArete(source, dest)) return null;
        return matrice.get(source).get(dest);
    }

    @Override
    public int nombreAretes() {
        int total = 0;
        for (Map<String, String> ligne : matrice.values()) {
            total += ligne.size();
        }
        return total;
    }

    @Override
    public Set<String> getSuccesseurs(String sommet) {
        if (!contientSommet(sommet)) return new HashSet<>();
        return new HashSet<>(matrice.get(sommet).keySet());
    }

    @Override
    public Set<String> getPredecesseurs(String sommet) {
        Set<String> predecesseurs = new HashSet<>();
        for (String source : sommets) {
            if (matrice.get(source).containsKey(sommet)) {
                predecesseurs.add(source);
            }
        }
        return predecesseurs;
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder("GrapheMatriceAdjacence {\n");
        for (String source : sommets) {
            for (Map.Entry<String, String> cellule : matrice.get(source).entrySet()) {
                sb.append("  ").append(source)
                  .append(" -> ").append(cellule.getKey());
                if (cellule.getValue() != null) {
                    sb.append(" (").append(cellule.getValue()).append(")");
                }
                sb.append("\n");
            }
        }
        sb.append("}");
        return sb.toString();
    }
}
