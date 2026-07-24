package Vue;
import Modele.*;

import javax.swing.*;
import java.awt.*;
import java.awt.geom.Path2D;
import java.util.ArrayList;
import javax.imageio.ImageIO; // Pour lire les fichiers image
import java.io.File;
import java.io.IOException;
import java.awt.Image;
import java.util.HashMap;
import java.util.Map;

import Controleur.*;

import static java.lang.Math.PI;

public class VueDesert extends JPanel implements Observer{

    private Controleur ctrl;
    private Jeu J;
    private Desert desert;
    private final int TAILLE = 130;

    private final Map<  TypeCase, Image > dicoImages = new HashMap<>();

    public VueDesert( Controleur ctrl ){
        this.ctrl = ctrl;
        this.J = this.ctrl.getJeu();
        this.desert = J.getDesert();
        //Création de notre dictionnaire d'image avec pour clé le type case et pour valeur une image
        try{
            dicoImages.put(TypeCase.Oasis, ImageIO.read(new File("src/Images/oasis.png")));
            dicoImages.put(TypeCase.Crash, ImageIO.read(new File("src/Images/crash.png")));
            dicoImages.put(TypeCase.Mirage, ImageIO.read(new File("src/Images/mirage.png")));
            dicoImages.put(TypeCase.OeilTempete, ImageIO.read(new File("src/Images/oeilTempete.png")));
            dicoImages.put(TypeCase.Piste, ImageIO.read(new File("src/Images/piste.png")));
            dicoImages.put(TypeCase.Tunnel, ImageIO.read(new File("src/Images/tunnel.png")));
            dicoImages.put(TypeCase.Engrenage, ImageIO.read(new File("src/Images/engrenage.png")));
            dicoImages.put(TypeCase.Crash, ImageIO.read(new File("src/Images/crash.png")));
            dicoImages.put(TypeCase.Case0, ImageIO.read(new File("src/Images/case0.png")));
            dicoImages.put( TypeCase.CaseEngrenage, ImageIO.read( new File("src/Images/CaseEngrenage.png") ) );
            dicoImages.put( TypeCase.CaseEau, ImageIO.read( new File("src/Images/CaseEau.png") ) );
            dicoImages.put( TypeCase.CaseIdC, ImageIO.read( new File( "src/Images/CaseIdCol.png" ) ) );
            dicoImages.put( TypeCase.CaseIdL, ImageIO.read( new File("src/Images/CaseIdLigne.png") ) );

            dicoImages.put( TypeCase.IdLHelice, ImageIO.read( new File( "src/Images/idLHelice.png" ) ) );
            dicoImages.put( TypeCase.IdCHelice, ImageIO.read( new File("src/Images/idCHelice.png") ) );
            dicoImages.put( TypeCase.IdLBoiteVitesse, ImageIO.read( new File("src/Images/idLBoiteVitesse.png") ) );
            dicoImages.put( TypeCase.IdCBoiteVitesse, ImageIO.read( new File("src/Images/idCBoiteVitesse.png") ) );
            dicoImages.put( TypeCase.IdLCristal, ImageIO.read( new File("src/Images/idLCristal.png") ) );
            dicoImages.put( TypeCase.IdCCristal, ImageIO.read( new File("src/Images/idCCristal.png") ) );
            dicoImages.put( TypeCase.IdLSysNav, ImageIO.read( new File("src/Images/idLSysNav.png") ) );
            dicoImages.put( TypeCase.IdCSysNav, ImageIO.read( new File("src/Images/idCSysNav.png") ) );

            dicoImages.put( TypeCase.CaseHelice, ImageIO.read( new File("src/Images/Helice.png") ) );
            dicoImages.put( TypeCase.CaseCristal, ImageIO.read( new File("src/Images/Cristal.png") ) );
            dicoImages.put( TypeCase.CaseBoiteVitesse, ImageIO.read( new File("src/Images/BoiteVitesse.png") ) );
            dicoImages.put( TypeCase.CaseSysNav, ImageIO.read( new File("src/Images/SysNav.png") ) );

        } catch( IOException e ){
            System.out.println(" Erreur : Impossible de charger les images. Vérifie le dossier ressources ");
            e.printStackTrace();
        }

        this.desert.addObserver( this );
        this.setPreferredSize( new Dimension( TAILLE * this.desert.SIZE , TAILLE * this.desert.SIZE ) );
    }



    public void paintComponent( Graphics g ){
        super.paintComponent( g );

        int LargeurGrille = this.desert.SIZE * this.TAILLE; // Largeur en pixel nécéssaire pour le desert
        int HauteurGrille = this.desert.SIZE * this.TAILLE; // Hauteur en pixel nécéssaire pour le desert

        // Calcule de la coordonné ( x, y ) en pixels pour laquelle on va représenter de desert
        int offsetX = ( getWidth() - LargeurGrille) / 2;
        int offsetY = ( getHeight() - HauteurGrille ) / 2; // Ici on fait -80 afin de rapprocher vers la haut de la fenetre le desert

        for( int i = 0; i < this.desert.SIZE; i++ ){
            for( int j = 0; j < this.desert.SIZE; j++ ){
                int x = j * this.TAILLE + offsetX;
                int y = i * this.TAILLE + offsetY;
                Case C = this.desert.getCase( i, j );
                this.paint( g, C, x, y );
            }
        }

        this.paintJoueurs( g, this.J.getJoueurs() );
    }

    // Fonciton qui dessine une case en fonction de son TypeCase, son niveau de sable et si elle est reserve
    private void paint( Graphics g, Case C, int x, int y ) {

        Image img = dicoImages.get( C.getTypeImage() );
        if (C.getPiece() != null && C.getPiece().isVisible()) {
            switch (C.getPiece().getType()) {
                case Helice:
                    img = dicoImages.get(TypeCase.CaseHelice);
                    break;
                case Cristal:
                    img = dicoImages.get(TypeCase.CaseCristal);
                    break;
                case BoiteVitesse:
                    img = dicoImages.get(TypeCase.CaseBoiteVitesse);
                    break;
                case SystemeNavigation:
                    img = dicoImages.get(TypeCase.CaseSysNav);
                    break;
                default:
                    img = dicoImages.get(C.getTypeImage());
                    break;
            }
        }
            g.drawImage(img, x, y, this.TAILLE, this.TAILLE, this);
            g.setColor(new Color(0, 0, 0));
            g.drawRect(x, y, this.TAILLE, this.TAILLE);


            if (C.isEnsable()) {
                Graphics2D g2d = (Graphics2D) g;

                // On calcule le centre de la case actuelle
                int centreX = x + this.TAILLE / 2;
                int centreY = y + this.TAILLE / 2;
                int tailleDune;
                int sable = ((Tuile) C).getNiveauSable();
                switch (sable) {
                    case 0:
                        throw new Error("Il est impossible que la case n'a pas de sable");
                    case 1:
                        tailleDune = (int) (0.40 * this.TAILLE);
                        break;
                    case 2:
                        tailleDune = (int) (0.60 * this.TAILLE);
                        break;
                    case 3:
                        tailleDune = (int) (0.65 * this.TAILLE);
                        break;
                    default:
                        tailleDune = (int) (0.70 * this.TAILLE);
                        break;
                }

                // On déplace le pinceau au centre de la case
                g2d.translate(centreX, centreY);

                // On tourne le papier de 45 degrés
                g2d.rotate(Math.toRadians(45));

                // On dessine le carré (on utilise -taille/2 pour qu'il soit centré sur le point 0,0)
                g2d.setColor(C.getColorSable());
                g2d.fillRect(-tailleDune / 2, -tailleDune / 2, tailleDune, tailleDune);

                // On remet le repere dans le bon sens
                g2d.rotate(Math.toRadians(-45));
                g2d.translate(-centreX, -centreY);
            }
    }

    public void paintJoueurs(Graphics g, ArrayList<Joueur> joueurs) {

        for (int i = 0; i < this.desert.SIZE; i++) {
            for (int j = 0; j < this.desert.SIZE; j++) {
                // joueurs sur cette case
                ArrayList<Joueur> surCase = new ArrayList<>();
                for (Joueur joueur : joueurs) {
                    if (joueur.getCase().getX() == i &&
                            joueur.getCase().getY() == j) {
                        surCase.add(joueur);
                    }
                }

                if (surCase.isEmpty()){
                    continue;
                }

                int x = j * TAILLE + (getWidth() - desert.SIZE * TAILLE) / 2;
                int y = i * TAILLE + (getHeight() - desert.SIZE * TAILLE) / 2;

                int centreX = x + TAILLE / 2;
                int centreY = y + TAILLE / 2;

                int rayon = TAILLE / 7;
                int distance = TAILLE / 4;

                for (int k = 0; k < surCase.size(); k++) {
                    int dx;
                    int dy;
                    Joueur joueur = surCase.get(k);

                    double angle = 2 * PI * k / surCase.size();

                    if( surCase.size() == 1 ){
                        dx = 0;
                        dy = 0;
                    } else {
                        dx = (int) (Math.cos(angle) * distance);
                        dy = (int) (Math.sin(angle) * distance);
                    }
                    int X = centreX + dx - rayon;
                    int Y = centreY + dy - rayon;

                    g.setColor( joueur.getRole().getColor() );
                    g.fillOval( X, Y, 2 * rayon, 2 * rayon );

                    Color contour = new Color( 0, 0, 0 );
                    if( surCase.get( k ).equals( this.ctrl.getCurrentJoueur() ) ){
                        contour = new Color( 255, 0, 0 );
                    }
                    g.setColor( contour );
                    g.drawOval(X, Y, 2 * rayon, 2 * rayon );

                }
            }
        }
    }

    @Override
    public void update(){
        this.repaint();
    }

}
