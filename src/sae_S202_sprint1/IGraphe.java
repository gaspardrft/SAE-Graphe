package sae_S202_sprint1;

import java.util.Set;

public interface IGraphe {

    void ajouterSommet(String sommet);
    void ajouterArete(String source, String dest);
    void ajouterArete(String source, String dest, String etiquette);
    boolean contientSommet(String sommet);
    boolean contientArete(String source, String dest);
    String getEtiquette(String source, String dest);
    Set<String> getSommets();
    Set<String> getSuccesseurs(String sommet);
    Set<String> getPredecesseurs(String sommet);
    int nombreSommets();
    int nombreAretes();
}
