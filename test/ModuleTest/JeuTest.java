package ModuleTest;

import Modele.*;

import static org.junit.Assert.*;
import org.junit.Before;
import org.junit.Test;

import java.util.ArrayList;

public class JeuTest {
    //Test
    Jeu jeu2Normal;   // 2 joueurs difficulte Normale
    Jeu jeu3Novice;   // 3 joueurs difficulte Novice
    Jeu jeu5Elite;    // 5 joueurs difficulte Elite

    @Before
    public void initialisationJeu() {
        //2 JOUEURS
        ArrayList<String> jeu2 = new ArrayList<>();
        jeu2.add("A");
        jeu2.add("B");
        //3 JOUEURS
        ArrayList<String> jeu3 = new ArrayList<>();
        jeu3.add("A");
        jeu3.add("B");
        jeu3.add("C");
        //5 JOUEURS
        ArrayList<String> jeu5 = new ArrayList<>();
        jeu5.add("A");
        jeu5.add("B");
        jeu5.add("C");
        jeu5.add("D");
        jeu5.add("E");
        jeu2Normal = new Jeu( jeu2, Difficulte.Normal );
        jeu3Novice = new Jeu( jeu3, Difficulte.Novice );
        jeu5Elite  = new Jeu( jeu5, Difficulte.Elite );
    }
    // ===================================================================================================================================
    // Test contructeur Jeu
    // ===================================================================================================================================
    @Test
    public void Jeu1(){
        assertEquals( 2, jeu2Normal.getJoueurs().size() );
    }

    @Test
    public void Jeu2(){
        // Verifie que le Jeu possede bien un Desert non null
        assertNotNull( jeu2Normal.getDesert() );
    }

    @Test
    public void Jeu3(){
        // Verifie que le nombre de jouers et l'attributs Joueurs sont cohérent
        assertNotNull( jeu2Normal.getJoueurs() );
        for ( Joueur j : jeu2Normal.getJoueurs() ) {
            assertNotNull( j );
        }
    }

    @Test
    public void Jeu4(){
        // Tous les joueurs démarrent sur la case Crash
        Case crash = jeu2Normal.getDesert().getCrash();
        for ( Joueur j : jeu2Normal.getJoueurs() ) {
            assertEquals( crash.getX(), j.getCase().getX() );
            assertEquals( crash.getY(), j.getCase().getY() );
        }
    }

    @Test
    public void Jeu5(){
        // Verifie le bon nombre de CarteTempete a tirer en fonction de la difficulte et du nombre de joueurs
        // Normal avec 2 joueurs : getNiveauTempete = 2 - 1 = 1
        // getNbTirage retourne NbCarteTempete[0] = 2
        assertEquals( 2, jeu2Normal.getNbTirage() );
    }

    @Test
    public void Jeu6() {
        // Novice avec 3 joueurs : getNiveauTempete = 3
        // getNbTirage retourne NbCarteTempete[2] = 3
        assertEquals( 2, jeu3Novice.getNbTirage() );
    }

    @Test
    public void Jeu7() {
        // Elite avec 5 joueurs : getNiveauTempete = 5 + 1 = 6
        // getNbTirage retourne NbCarteTempete[5] = 4
        assertEquals( 4, jeu5Elite.getNbTirage() );
    }
    @Test
    public void Jeu8NiveauTempeteInitialePositif(){
        assertTrue(jeu2Normal.getNiveauTempete()>0);
    }
    // ===================================================================================================================================
    // Test deplacerJoueur(int id, Case C)
    // ===================================================================================================================================
    @Test
    public void deplacerJoueur1(){
        // deplacerJoueur vers null ne change pas la position du joueur
        Joueur J0 = jeu2Normal.getJoueurs().get( 0 );
        Case caseJ0 = J0.getCase();
        jeu2Normal.deplacerJoueur( 0, null );
        assertEquals( caseJ0, J0.getCase() );
    }

    @Test
    public void deplacerJoueur2(){
        // Un joueur ne peut pas se deplacer vers une case avec 2 niveaux de sable
        Desert D = jeu2Normal.getDesert();
        Joueur J0 = jeu2Normal.getJoueurs().get( 0 );

        J0.deplacer( D.getCase( 0, 1 ) );
        Case C11 = D.getCase( 1, 1 );
        C11.ensable(); // Pour que le niveaux de sable est à 2

        jeu2Normal.deplacerJoueur( 0, C11 );
        assertNotEquals( C11, J0.getCase() );
        assertEquals( D.getCase( 0, 1 ), J0.getCase() );
    }

    @Test
    public void deplacerJoueur3(){
        // Un joueur ne peut pas se déplacer si il n'est pas un Alpiniste vers une case avec 2 niveaux de sable sur sa case actuelle
        Desert D = jeu2Normal.getDesert();
        Joueur J0 = jeu2Normal.getJoueurs().get( 0 );
        if (J0.getRole() != Role.Alpiniste){
            J0.deplacer( D.getCase( 1, 1 ) );
            Case C11 = J0.getCase();
            Case C01 = D.getCase( 0, 1 );
            D.getCase( 1, 1 ).ensable(); // Pour que le nveau de sable est à 2

            jeu2Normal.deplacerJoueur( 0, C01 );
            assertNotEquals( C01, J0.getCase() );
            assertEquals( C11, J0.getCase() );
        }
    }
    @Test
    public void deplacerJoueur4VersUneCaseLibre(){
        //Un joueur peut se déplacer vers une case sans sable
        Desert D = jeu2Normal.getDesert();
        Joueur J0 = jeu2Normal.getJoueurs().get(0);
        Case dest = D.getCase(0,1);

        //S'assure que la destination n'est pas bloqué
        while (dest.getNiveauSable()>0){
            dest.desable();
        }
        jeu2Normal.deplacerJoueur(0,dest);
        assertEquals(dest,J0.getCase());
    }
    // ===================================================================================================================================
    //Test desabler(Case C)
    //====================================================================================================================================
    @Test
    public void desabler1(){
        // Désabler une case qui a du sable doit retourner true et réduire le sable
        Desert d = jeu2Normal.getDesert();
        // On cherche une case ensablée
        Case sabler = d.getCase(0,2); //On sait d'après les régles du jeu que cette case est toujours ensablée au début de partie
        int sableAvant = sabler.getNiveauSable();
        boolean resultat = jeu2Normal.desabler( sabler );
        assertTrue( resultat );
        assertEquals( sableAvant - 1, sabler.getNiveauSable() );

    }

    @Test
    public void desablerCaseSansSable() {
        // Désabler une case sans sable doit retourner false
        Desert d = jeu2Normal.getDesert();
        // On cherche une case sans sable
        Case NonSabler = d.getCase(0,0);//On sait d'après les régles du jeu que cette case est toujours pas ensablée au début de partie
        boolean resultat = jeu2Normal.desabler( NonSabler );
        assertFalse( resultat );

        }


    @Test
    public void desablerCasePlusieursNiveauxSable(){
        Desert d = jeu2Normal.getDesert();
        Case sable = d.getCase(0,2);
        sable.ensable();
        int sableAvant = sable.getNiveauSable();
        while (sableAvant >0){
            assertTrue(jeu2Normal.desabler(sable));
            assertEquals(sableAvant-1,sable.getNiveauSable());
            sableAvant--;
        }
    }
    // ===================================================================================================================================
    // Tests de dechainer()
    // ===================================================================================================================================
    @Test
    public void dechainerAugmenteNiveauTempete() {
        // dechainer doit augmenter le nombre de tirages
        int nbTirageAvant = jeu2Normal .getNbTirage();
        jeu2Normal.dechainer();
        int nbTirageApres = jeu2Normal.getNbTirage();
        assertTrue( nbTirageApres >= nbTirageAvant );
    }

    @Test
    public void dechainerPlusieurs() {
        // dechainer 3 fois de suite ne doit pas planter
        jeu2Normal.dechainer();
        jeu2Normal.dechainer();
        jeu2Normal.dechainer();
        assertTrue( jeu2Normal.getNbTirage() >= 0 );
    }

    @Test
    public void dechainerTempeteMax() {
        // Si le niveau tempête atteint NiveauMaxTempete, dechainer modifie le statut du jeu
        while(jeu2Normal.getNiveauTempete()<jeu2Normal.getMaxTempete()){
            jeu2Normal.dechainer();
        }
        assertEquals( TypeStatut.DefaiteTempete, jeu2Normal.getStat().getStatut() );
    }
    // ===================================================================================================================================
    // Tests de getNbTirage()
    // ===================================================================================================================================
    @Test
    public void getNbTiragePositif() {
        assertTrue( jeu2Normal.getNbTirage() > 0 );
    }
    @Test
    public void getNbTirageApresNiveauMax(){
        //Appeler getNbTirage avec un niveau de tempete égale au max ou supérieur renvoi 0
        while (jeu2Normal.getNiveauTempete()<jeu2Normal.getMaxTempete()){
                jeu2Normal.dechainer();
        }
        assertEquals(0,jeu2Normal.getNbTirage());
    }
    // ===================================================================================================================================
    // Tests de checkStatut()
    // ===================================================================================================================================
    @Test
    public void checkStatutNormal() {
        // En début de partie, aucune condition de défaite -> retourne -1
        assertEquals( TypeStatut.EnCours, jeu2Normal.checkStatut().getStatut() );
    }
    // ===================================================================================================================================
    //Tests vagueChaleur()
    // ===================================================================================================================================
    @Test
    public void VagueChaleur1(){
        Joueur j0 = jeu2Normal.getJoueurs().get( 0 );
        while ( j0.getNiveauEau() > 1 ) {
            j0.boire();
        }
        jeu2Normal.vagueChaleur();
        assertEquals( TypeStatut.DefaiteEau, jeu2Normal.getStat().getStatut() );
    }

    @Test
    public void vagueChaleurJoueurEnTunnel(){
        //Un joueur dans un tunnel révélé ne perd pas d'eau lors d'une vague de  chaleur
        Desert D = jeu2Normal.getDesert();
        Joueur J0 = jeu2Normal.getJoueurs().get(0);

        //Trouve un tunnel
        Case tunnel = null;
        for(int x = 0 ; x<5 && tunnel == null;x++){
            for(int y = 0 ; y <5 && tunnel == null;y++){
                Case c = D.getCase(x,y);
                if(c!= null&&c.getType() == TypeCase.Tunnel){
                    tunnel = c;
                }
            }
        }
        if(tunnel!=null){
            J0.deplacer(tunnel);
            int eauAvant = J0.getNiveauEau();
            jeu2Normal.vagueChaleur();
            assertEquals(eauAvant,J0.getNiveauEau());
        }
    }

    @Test
    public void vagueChaleurJoueurHorsTunnel(){
        Joueur J0 = jeu2Normal.getJoueurs().get(0);
        int eauAvant = J0.getNiveauEau();
        jeu2Normal.vagueChaleur();
        assertTrue(eauAvant>J0.getNiveauEau());
    }
    // ===================================================================================================================================
    //Tests souffler(Dir D, int f)
    // ===================================================================================================================================
    @Test
    public void souffler_ajouter(){
        //Souffler vers le Nord de force 1 doit ensabler des cases
        Desert D = jeu2Normal.getDesert();
        int sableAvant = D.quantiteSable();
        jeu2Normal.souffler(Dir.N,1);
        assertTrue(sableAvant<D.quantiteSable());
    }

    @Test
    public void soufflerSableMaxDefaite(){
        Desert D =jeu2Normal.getDesert();
        while (D.quantiteSable()<jeu2Normal.getMaxSable()){
            jeu2Normal.souffler(Dir.N,2);
            jeu2Normal.souffler(Dir.S,2);
        }
        assertEquals(TypeStatut.DefaiteSable,jeu2Normal.getStat().getStatut());
    }
    // ===================================================================================================================================
    //Tests tirageCarteTempete()
    // ===================================================================================================================================
    @Test
    public void tirageCarteTempeteNePlantePas(){
        jeu2Normal.tirageCarteTempete();
    }

    @Test
    public void tirageCarteTempete_plusieursToursConsecutifs(){
        //Plusieurs tours consécutifs ne doivent pas planter (teste le recyclage de pile)
        for(int i = 0; i<10 ;i++){
            jeu2Normal.tirageCarteTempete();
        }
        assertTrue(jeu2Normal.getNbTirage()>=0);
    }
    // ===================================================================================================================================
    //Tests getLogsTempete()
    // ===================================================================================================================================

    @Test
    public void getLogsTempeteVideApresLecture(){
        //Après un appel a getLogsTempete le log est vide
        jeu2Normal.dechainer();
        jeu2Normal.getLogsTempete();//Premier appel : vide le log
        ArrayList<String> logs = jeu2Normal.getLogsTempete(); //Deuxieme appel : doit etre vide
        assertTrue(logs.isEmpty());
    }
    @Test
    public void getLogsTempeteContientEntree(){
        //Après déchainer, le log doit contenir au moins une entrée
        jeu2Normal.dechainer();
        assertFalse(jeu2Normal.getLogsTempete().isEmpty());
    }
    // ===================================================================================================================================
    //Tests ramasser(Case C)
    // ===================================================================================================================================
    @Test
    public void ramasser_caseSansPiece(){
        //Ramasser une case sans pièce doit retourner false
        Desert D = jeu2Normal.getDesert();
        Joueur J0 = jeu2Normal.getJoueurs().get(0);
        Case crash = D.getCrash();
        if(crash.getPiece() == null){
            assertFalse(jeu2Normal.ramasser(crash));
        }

    }
    // ===================================================================================================================================
    //Tests reveler(int id , Case C)
    // ===================================================================================================================================
    @Test
    public void revelerCaseDejaReveler(){
        //Révéler une case deja reveler doit retourner false
        Desert D = jeu2Normal.getDesert();
        Joueur J0 = jeu2Normal.getJoueurs().get(0);
        Case crash = D.getCrash();
        assertFalse(jeu2Normal.reveler(0,crash));
    }
}

