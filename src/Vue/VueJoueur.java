package Vue;
import Modele.*;
import Controleur.*;
import javax.swing.*;
import java.awt.*;

public class VueJoueur extends JPanel implements Observer {
    private Controleur ctrl;
    private Joueur J;
    private JLabel positionLabel; // On met en attribut de la Classe cas 2 JLabel étant donné que ce ne sont que c'est JLabel qui changera en au fil du Jeu
    private JLabel niveauEauLabel;

    public VueJoueur( Controleur ctrl ,Joueur joueur, int width, int height ){
        // Ici, on met en parameter du constructeur un controleur pour verifier
        // s'il s'agit de la vue du Joueur qui est actuellement le controleur et donc mettre sa couleur en rouge.
        this.ctrl = ctrl;
        this.J = joueur;
        this.J.addObserver( this );
        this.setPreferredSize( new Dimension( width , height ) );

        Color C = new Color( 0, 0, 0 ) ;
        if( this.ctrl.getCurrentJoueur().equals( this.J ) ){
            C = new Color( 255, 0, 0 );
        }

        this.setBorder( BorderFactory.createLineBorder( C, 4 ) );
        this.setLayout( new GridLayout( 4, 0 ) );
        this.setBackground( this.J.getRole().getColor() ); // On initialise la couleur de la grille en fonction du Role du Joueur




        JLabel nomLabel = new JLabel( J.getNom() );
        nomLabel.setFont( new Font( "Arial", Font.BOLD, 25 ) );
        nomLabel.setHorizontalAlignment( SwingConstants.CENTER );

        JLabel roleLabel = new JLabel( " Role : " +this.J.getRole().toString() );
        roleLabel.setFont( new Font( "Arial", Font.PLAIN, 20 ) );


        this.positionLabel = new JLabel( " Position : " + this.J.getCase().getPosition() );
        this.positionLabel.setFont( new Font( "Arial", Font.PLAIN, 20 ) );


        this.niveauEauLabel = new JLabel( " Niveau Eau : " + this.J.getNiveauEau() );
        this.niveauEauLabel.setFont( new Font( "Arial", Font.PLAIN, 20 ) );



        this.add( nomLabel );
        this.add( roleLabel );
        this.add( this.positionLabel );
        this.add( this.niveauEauLabel );

    }

    public Joueur getJoueur(){
        return this.J;
    }


    @Override
    public void update(){
        this.positionLabel.setText( " Position : " + this.J.getCase().getPosition() );
        this.niveauEauLabel.setText( " Niveau Eau : " + this.J.getNiveauEau() );

        Color C = new Color( 0, 0, 0 );
        if( this.ctrl.getCurrentJoueur().equals( this.J ) ){
            C = new Color( 255, 0, 0 );
        }
        this.setBorder( BorderFactory.createLineBorder( C, 4 ) );
        this.repaint();
    }

}
