package ModuleTest;

import Modele.*;
import static org.junit.Assert.*;

import org.junit.Before;
import org.junit.Test;

public class DesertTest{

    // On utilise qu'un attribut Desert qui va être initialiser dans le Before
    // pour ensuite a chaque test de le réutiliser sans changer son état
    Desert D;

    @Before
    public void initialisationDesert(){
        D = new Desert();
    }

    @Test
    public void getCaseCentreEstOeilTempete(){
        // La case centrale (2,2) est toujours l'OeilTempete
        Case c = D.getCase(2, 2);
        assertNotNull(c);
        assertTrue(c instanceof OeilTempete);
    }

    @Test
    public void getCaseCoord(){
        // On verifie la cohéren
        Case c = D.getCase(1, 3);
        assertEquals(1, c.getX());
        assertEquals(3, c.getY());
    }

    @Test(expected = Error.class)
    public void getCaseHorsRangeLigneNegative(){
        D.getCase(-1, 0);
    }

    @Test(expected = Error.class)
    public void getCaseHorsRangeColonneNegative(){
        D.getCase(0, -1);
    }

    @Test(expected = Error.class)
    public void getCaseHorsRangeLigneTropGrande(){
        D.getCase(5, 0);
    }

    @Test(expected = Error.class)
    public void getCaseHorsRangeColonneTropGrande(){
        D.getCase(0, 5);
    }

    // =========================================================
    // Tests de getCrash()
    // =========================================================

    @Test
    public void getCrashNonNull(){
        // Verifie qu'il y a toujours une Case Crash dans le Desert
        assertNotNull(D.getCrash());
    }

    @Test
    public void getCrash1(){
        // Verifie que la méthode getCrash() renvoie bien une Case Crash
        assertTrue(D.getCrash() instanceof Crash);
    }


    // =========================================================
    // Tests de quantiteSable()
    // =========================================================

    @Test
    public void quantiteSable1(){
        // Verifie que le niveau global de sable ne peut pas être negatif
        assertTrue(D.quantiteSable() >= 0);
    }

    @Test
    public void quantiteSable2(){
        assertEquals( D.quantiteSable(), 8 );
    }

    @Test
    public void quantiteSable3(){
        // Verifie que si on desable une Case, la quantite de sable diminue
        Case C02 = D.getCase( 0, 2 );
        Case C13 = D.getCase( 1, 3 );
        assertEquals( D.quantiteSable(), 8 );

        C13.desable();
        assertEquals( D.quantiteSable(), 7 );

        C02.desable();
        assertEquals( D.quantiteSable(), 6 );

    }

    // =========================================================
    // Tests de getVoisin(Case C, Dir D)
    // =========================================================

    @Test
    public void getVoisin1() {
        // Verifie que si le voisin est l'OeilTempete, on retourne null
        Case C32 = D.getCase( 3, 2 );
        assertNull( D.getVoisin( C32, Dir.N ) );
    }

    @Test
    public void getVoisin2() {
        Case C30 = D.getCase(3, 0);
        Case C20 = D.getVoisin( C30, Dir.N );
        assertNotNull( C20 );
        assertEquals(2, C20.getX());
        assertEquals(0, C20.getY());
    }

    @Test
    public void getVoisin3() {
        // (1,0) -> Sud -> (2,0) doit être valide
        Case C10 = D.getCase(1, 0);
        Case C20 = D.getVoisin( C10, Dir.S );
        assertNotNull( C20 );
        assertEquals( 2, C20.getX() );
        assertEquals( 0, C20.getY() );
    }

    @Test
    public void getVoisin4() {
        // (0,0) -> Est -> (0,1) doit être valide
        Case C00 = D.getCase(0, 0);
        Case C01 = D.getVoisin( C00, Dir.E );
        assertNotNull( C01 );
        assertEquals( 0, C01.getX() );
        assertEquals( 1, C01.getY() );
    }

    @Test
    public void getVoisin5(){
        // (0,4) -> Ouest -> (0,3) doit être valide
        Case C04 = D.getCase(0, 4);
        Case C03 = D.getVoisin( C04, Dir.W );
        assertNotNull( C03 );
        assertEquals( 0, C03.getX() );
        assertEquals( 3, C03.getY() );
    }


    @Test
    public void getVoisin6(){
        // Bord Ouest : (i, 0) -> Ouest doit retourner null
        Case C10 = D.getCase(1, 0);
        assertNull( D.getVoisin( C10, Dir.W ) );
    }

    @Test
    public void getVoisin7(){
        // Direction Center ne déplace pas : retourne la case elle-même
        Case C00 = D.getCase(0, 0);
        Case C = D.getVoisin( C00, Dir.Center );
        assertNotNull( C );
        assertEquals( C00.getX(), C.getX() );
        assertEquals( C00.getY(), C.getY() );
    }


    // Test methode souffler(Dir D, int f)
    @Test
    public void souffler1(){
        // Après souffler vers le Nord (force 1), l'OeilTempete descend (vers le Sud)
        Case oeilAvant = D.getCase(2, 2);
        D.souffler(Dir.N, 1);

        // L'ancien emplacement n'est plus l'OeilTempete
        Case ancienOeil = D.getCase(2, 2);
        assertFalse( ancienOeil instanceof OeilTempete );

        Case nouvelOeil = D.getCase(3, 2);
        assertTrue( nouvelOeil instanceof OeilTempete );
    }

    @Test
    public void souffler2(){
        // Souffler avec force 2 deplace l'oeilTempete de 2 cases
        D.souffler( Dir.N, 2 );
        Case Oeil = D.getCase( 4, 2 );
        assertTrue( Oeil instanceof OeilTempete );
    }

    @Test
    public void souffler3(){
        // Si la force dépasse le bord, l'œil s'arrête au bord
        D.souffler( Dir.N, 10 );
        Case C42 = D.getCase( 4, 2 );
        assertTrue( C42 instanceof OeilTempete );
    }

    @Test
    public void souffler4(){
        // Verifie que la methode souffler( Dir D, int f ) augmente la quantite de sable dans le Desert
        int quantiteSable = D.quantiteSable();
        D.souffler( Dir.E, 1 );
        assertTrue( D.quantiteSable() > quantiteSable );
    }
}

