package Vue;

import Modele.*;
import Controleur.*;

import javax.swing.*;
import java.awt.*;
import java.util.ArrayList;

public class VueAcceuil extends JPanel implements Observer {

    private ControleurAcceuil ctrl;
    private JFrame frame;
    private ArrayList< String > noms;
    private JPanel data;


    public VueAcceuil( ControleurAcceuil ctrlAcceuil ){

        this.ctrl = ctrlAcceuil;
        frame = new JFrame("Jumanji");
        this.noms = new ArrayList<>();
        this.data = new JPanel();
        this.data.setOpaque(false);





        this.ctrl.addObserver( this );
        data.setFocusable( false );
        data.setLayout( new BoxLayout( data, BoxLayout.Y_AXIS ) );

        frame.setContentPane( new VueBack("src/Images/backgroundAcceuil.png") );
        frame.setPreferredSize( new Dimension( 700, 550 ) );

        JLabel nomJeu = new JLabel("Jumanji");
        nomJeu.setFont(new Font(Font.MONOSPACED,Font.BOLD,60));
        nomJeu.setFocusable( false );
        nomJeu.setHorizontalAlignment(SwingConstants.CENTER);

        //Création d'un Jpanel pour stocker les noms rajouté par le bouton AjouterJoueur
        JPanel listNoms = new JPanel();
        listNoms.setLayout( new BoxLayout( listNoms, BoxLayout.Y_AXIS ) );
        listNoms.setFocusable( false );
        listNoms.setOpaque(false);
        data.add( listNoms );

        //Création du boutton AjouterJoueur
        JButton AjouterJoueur = new JButton( "Ajouter un joueur" );
        AjouterJoueur.setFocusable( false );
        AjouterJoueur.setAlignmentX(Component.CENTER_ALIGNMENT);
        data.add( AjouterJoueur );
        AjouterJoueur.addActionListener(e -> {
                String nom = JOptionPane.showInputDialog( this, "Aller entre ton nom : " );
                if( noms.size() < 5 && nom != null && !noms.contains(nom) ){
                    this.noms.add( nom );
                    JLabel nouveauNom = new JLabel( "Joueur " + noms.size() + " : " + nom );

                    nouveauNom.setForeground(Color.white);
                    nouveauNom.setFont(nouveauNom.getFont().deriveFont(16f));
                    nouveauNom.setAlignmentX(Component.CENTER_ALIGNMENT);

                    nouveauNom.setFocusable( false );

                    listNoms.add( nouveauNom );
                    listNoms.revalidate();
                    listNoms.repaint();
                }
            }
        );


        //Création d'un JComboBox pour choisir le niveau de difficulté
        JComboBox< Difficulte > nivDiff = new JComboBox<>( Difficulte.values() );
        nivDiff.setFocusable( false );
        nivDiff.setAlignmentX(Component.CENTER_ALIGNMENT);
        data.add( nivDiff );

        //Création du boutton Jouer
        JButton Jouer = new JButton("Jouer");
        data.add( Jouer );
        Jouer.setFocusable( false );
        Jouer.setAlignmentX(Component.CENTER_ALIGNMENT);
        Jouer.addActionListener( e -> this.ctrl.lancerPartie( noms, ( Difficulte ) nivDiff.getSelectedItem() ) );

        //Création d'un Jpanel pour stocker la data et les mettre au milieu de la frame sans prendre tout le centre
        JPanel inter = new JPanel(new GridBagLayout());
        inter.setOpaque(false);
        inter.add(this.data);

        frame.setLayout(new BorderLayout());
        frame.add(nomJeu,BorderLayout.NORTH);
        frame.add( inter ,BorderLayout.CENTER);
        frame.pack();
        frame.setResizable(false);
        frame.setDefaultCloseOperation( JFrame.EXIT_ON_CLOSE );
        frame.setVisible( true );
        frame.setLocationRelativeTo( null );
    }

    @Override
    public void update(){
        frame.dispose(); // Permet de fermer le JPanel VueAcceuil quand controlleurAcceuil le signale
    }

}
