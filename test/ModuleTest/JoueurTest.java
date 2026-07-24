package ModuleTest;

import Modele.*;
import static org.junit.Assert.*;

import org.junit.Before;
import org.junit.Test;

public class JoueurTest {

@Test
public void JoueurTest1(){
    Case c = new Mirage(5,5,1);
     Joueur j0 = new Joueur("Peter",Role.PorteuseEau,c);
     assertEquals(Role.PorteuseEau,j0.getRole());
     assertEquals("Peter",j0.getNom());
     assertEquals(c,j0.getCase());
     assertEquals(6,j0.getNiveauEau());
}

@Test
public void boireTest1(){
    Joueur j1 = new Joueur("BlaBla",Role.Alpiniste,new Tuile(5,5));
    int n = j1.getNiveauEau();
    for(int i = 1 ; i<=n;i++){
        j1.boire();
        assertEquals(n-i,j1.getNiveauEau());
    }


}
@Test
public void boireTest2(){
    Joueur j1 = new Joueur("BlaBla",Role.Alpiniste,new Tuile(5,5));
    int n = j1.getNiveauEau();
    for(int i = 1 ; i<=n;i++){
        j1.boire();
    }
    assertThrows(Error.class, () -> {
        j1.boire();
    });
}

@Test
    public void deplacerTest1(){
        Joueur j2 = new Joueur("J2",Role.Explorateur,new Crash(4,2,1));
        Case n = new Tuile(6,2);
        Case a = j2.getCase();
        j2.deplacer(n);
        assertEquals(j2.getCase(),n);

    }

}
