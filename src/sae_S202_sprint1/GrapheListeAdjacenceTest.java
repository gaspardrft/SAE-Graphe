package sae_S202_sprint1;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.Set;

import static org.junit.jupiter.api.Assertions.*;

class GrapheListeAdjacenceTest {

    private GrapheListeAdjacence graphe;

    private static final String CHENILLE      = "chenille.Chenille";
    private static final String ANNEAU        = "chenille.Anneau";
    private static final String TETE          = "chenille.Tete";
    private static final String APPLI         = "appli.AppliChenille";

    @BeforeEach
    void setUp() {
        graphe = new GrapheListeAdjacence();
        graphe.ajouterArete(CHENILLE, ANNEAU);
        graphe.ajouterArete(CHENILLE, TETE);
        graphe.ajouterArete(APPLI,    CHENILLE, "create");
    }

    @Test
    void ajouterSommet_nouveauSommet_estPresent() {
        graphe.ajouterSommet("paquetage.NouvelleClasse");
        assertTrue(graphe.contientSommet("paquetage.NouvelleClasse"),
                "Un sommet ajouté doit être présent dans le graphe");
    }

    @Test
    void ajouterSommet_dejaPresent_sansEffet() {
        int avant = graphe.nombreSommets();
        graphe.ajouterSommet(CHENILLE);
        assertEquals(avant, graphe.nombreSommets(),
                "Ajouter un sommet existant ne doit pas changer le nombre de sommets");
    }

    @Test
    void contientSommet_sommetExistant_retourneTrue() {
        assertTrue(graphe.contientSommet(ANNEAU));
    }

    @Test
    void contientSommet_sommetInexistant_retourneFalse() {
        assertFalse(graphe.contientSommet("paquetage.Inconnu"));
    }

    @Test
    void ajouterArete_sansEtiquette_aretePresente() {
        assertTrue(graphe.contientArete(CHENILLE, ANNEAU),
                "L'arête Chenille->Anneau doit exister");
    }

    @Test
    void ajouterArete_sansEtiquette_etiquetteEstNull() {
        assertNull(graphe.getEtiquette(CHENILLE, ANNEAU),
                "Une arête sans étiquette doit retourner null");
    }

    @Test
    void ajouterArete_creerLesSommetsManquants() {
        graphe.ajouterArete("x.A", "x.B");
        assertTrue(graphe.contientSommet("x.A"));
        assertTrue(graphe.contientSommet("x.B"));
    }

    @Test
    void ajouterArete_sansEtiquette_pasSymetrique() {
        assertTrue(graphe.contientArete(CHENILLE, ANNEAU));
        assertFalse(graphe.contientArete(ANNEAU, CHENILLE),
                "Le graphe est orienté, l'arête inverse ne doit pas exister");
    }

    @Test
    void ajouterArete_avecEtiquette_aretePresente() {
        assertTrue(graphe.contientArete(APPLI, CHENILLE));
    }

    @Test
    void ajouterArete_avecEtiquette_etiquetteCorrecte() {
        assertEquals("create", graphe.getEtiquette(APPLI, CHENILLE),
                "L'étiquette de l'arête AppliChenille->Chenille doit être 'create'");
    }

    @Test
    void contientArete_areteInexistante_retourneFalse() {
        assertFalse(graphe.contientArete(TETE, ANNEAU),
                "Tête n'a pas d'arête vers Anneau");
    }

    @Test
    void contientArete_sommetInexistant_retourneFalse() {
        assertFalse(graphe.contientArete("inconnu.X", CHENILLE));
    }

    @Test
    void getEtiquette_areteInexistante_retourneNull() {
        assertNull(graphe.getEtiquette(TETE, ANNEAU));
    }

    @Test
    void getSommets_retourneTousLesSommets() {
        Set<String> attendus = Set.of(CHENILLE, ANNEAU, TETE, APPLI);
        assertEquals(attendus, graphe.getSommets());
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
        graphe.ajouterSommet("paquetage.Nouveau");
        assertEquals(5, graphe.nombreSommets());
    }

    @Test
    void nombreAretes_apresSetUp_estCorrect() {
        assertEquals(3, graphe.nombreAretes());
    }

    @Test
    void nombreAretes_apresAjout_augmente() {
        graphe.ajouterArete(TETE, ANNEAU);
        assertEquals(4, graphe.nombreAretes());
    }

    @Test
    void getSuccesseurs_sommetAvecSuccesseurs_retourneSuccesseurs() {
        Set<String> attendus = Set.of(ANNEAU, TETE);
        assertEquals(attendus, graphe.getSuccesseurs(CHENILLE),
                "Chenille doit avoir Anneau et Tête comme successeurs");
    }

    @Test
    void getSuccesseurs_sommetSansSuccesseur_retourneVide() {
        assertTrue(graphe.getSuccesseurs(ANNEAU).isEmpty());
    }

    @Test
    void getSuccesseurs_sommetInexistant_retourneVide() {
        assertTrue(graphe.getSuccesseurs("inexistant.X").isEmpty());
    }

    @Test
    void getPredecesseurs_sommetAvecPredecesseurs_retournePredecesseurs() {
        assertEquals(Set.of(APPLI), graphe.getPredecesseurs(CHENILLE));
    }

    @Test
    void getPredecesseurs_anneauEstPointeParChenille() {
        assertEquals(Set.of(CHENILLE), graphe.getPredecesseurs(ANNEAU));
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
