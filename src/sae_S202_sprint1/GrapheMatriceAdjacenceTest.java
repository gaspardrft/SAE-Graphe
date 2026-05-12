package sae_S202_sprint1;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.Set;

import static org.junit.jupiter.api.Assertions.*;

class GrapheMatriceAdjacenceTest {

    private GrapheMatriceAdjacence graphe;

    private static final String CHENILLE = "chenille.Chenille";
    private static final String ANNEAU   = "chenille.Anneau";
    private static final String TETE     = "chenille.Tete";
    private static final String APPLI    = "appli.AppliChenille";

    @BeforeEach
    void setUp() {
        graphe = new GrapheMatriceAdjacence();
        graphe.ajouterArete(CHENILLE, ANNEAU);
        graphe.ajouterArete(CHENILLE, TETE);
        graphe.ajouterArete(APPLI,    CHENILLE, "create");
    }

    @Test
    void ajouterSommet_nouveauSommet_estPresent() {
        graphe.ajouterSommet("paquetage.NouvelleClasse");
        assertTrue(graphe.contientSommet("paquetage.NouvelleClasse"));
    }

    @Test
    void ajouterSommet_dejaPresent_sansEffet() {
        int avant = graphe.nombreSommets();
        graphe.ajouterSommet(CHENILLE);
        assertEquals(avant, graphe.nombreSommets());
    }

    @Test
    void contientSommet_sommetExistant_retourneTrue() {
        assertTrue(graphe.contientSommet(TETE));
    }

    @Test
    void contientSommet_sommetInexistant_retourneFalse() {
        assertFalse(graphe.contientSommet("paquetage.Inconnu"));
    }

    @Test
    void ajouterArete_sansEtiquette_aretePresente() {
        assertTrue(graphe.contientArete(CHENILLE, TETE));
    }

    @Test
    void ajouterArete_sansEtiquette_etiquetteEstNull() {
        assertNull(graphe.getEtiquette(CHENILLE, TETE));
    }

    @Test
    void ajouterArete_creerLesSommetsManquants() {
        graphe.ajouterArete("y.A", "y.B");
        assertTrue(graphe.contientSommet("y.A"));
        assertTrue(graphe.contientSommet("y.B"));
    }

    @Test
    void ajouterArete_orientee_pasSymetrique() {
        assertTrue(graphe.contientArete(CHENILLE, ANNEAU));
        assertFalse(graphe.contientArete(ANNEAU, CHENILLE),
                "Graphe orienté : l'arête inverse ne doit pas exister");
    }

    @Test
    void ajouterArete_avecEtiquette_aretePresente() {
        assertTrue(graphe.contientArete(APPLI, CHENILLE));
    }

    @Test
    void ajouterArete_avecEtiquette_etiquetteCorrecte() {
        assertEquals("create", graphe.getEtiquette(APPLI, CHENILLE));
    }

    @Test
    void contientArete_areteInexistante_retourneFalse() {
        assertFalse(graphe.contientArete(TETE, APPLI));
    }

    @Test
    void contientArete_sommetInexistant_retourneFalse() {
        assertFalse(graphe.contientArete("inconnu.X", CHENILLE));
    }

    @Test
    void getEtiquette_areteInexistante_retourneNull() {
        assertNull(graphe.getEtiquette(TETE, APPLI));
    }

    @Test
    void getSommets_retourneTousLesSommets() {
        assertEquals(Set.of(CHENILLE, ANNEAU, TETE, APPLI), graphe.getSommets());
    }

    @Test
    void getSommets_retourneUneCopie() {
        Set<String> s = graphe.getSommets();
        s.add("x.Intrus");
        assertFalse(graphe.contientSommet("x.Intrus"));
    }

    @Test
    void nombreSommets_apresSetUp_estCorrect() {
        assertEquals(4, graphe.nombreSommets());
    }

    @Test
    void nombreSommets_apresAjout_augmente() {
        graphe.ajouterSommet("p.Nouveau");
        assertEquals(5, graphe.nombreSommets());
    }

    @Test
    void nombreAretes_apresSetUp_estCorrect() {
        assertEquals(3, graphe.nombreAretes());
    }

    @Test
    void nombreAretes_apresAjout_augmente() {
        graphe.ajouterArete(ANNEAU, TETE);
        assertEquals(4, graphe.nombreAretes());
    }

    @Test
    void getSuccesseurs_sommetAvecSuccesseurs_retourneSuccesseurs() {
        assertEquals(Set.of(ANNEAU, TETE), graphe.getSuccesseurs(CHENILLE));
    }

    @Test
    void getSuccesseurs_sommetSansSuccesseur_retourneVide() {
        assertTrue(graphe.getSuccesseurs(ANNEAU).isEmpty());
    }

    @Test
    void getSuccesseurs_sommetInexistant_retourneVide() {
        assertTrue(graphe.getSuccesseurs("inconnu.X").isEmpty());
    }

    @Test
    void getPredecesseurs_anneauEstPointeParChenille() {
        assertEquals(Set.of(CHENILLE), graphe.getPredecesseurs(ANNEAU));
    }

    @Test
    void getPredecesseurs_chenilleEstPointeParAppli() {
        assertEquals(Set.of(APPLI), graphe.getPredecesseurs(CHENILLE));
    }

    @Test
    void getPredecesseurs_sommetSansPredecesseur_retourneVide() {
        assertTrue(graphe.getPredecesseurs(APPLI).isEmpty());
    }

    @Test
    void getPredecesseurs_sommetInexistant_retourneVide() {
        assertTrue(graphe.getPredecesseurs("inconnu.Z").isEmpty());
    }
}
