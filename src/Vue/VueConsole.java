package Vue;

import Modele.*;
import Controleur.*;

import javax.swing.*;
import java.awt.*;
import java.util.ArrayList;

public class VueConsole extends JPanel implements Observer{
    private Controleur ctrl ;
    private JTextArea textArea;
    private JScrollPane scrollPane;
    private  ArrayList<String> Historique;
    public VueConsole(Controleur Ctrl, int w, int h){
        this.ctrl = Ctrl;
        this.Historique = new ArrayList<>();
        this.ctrl.getJeu().addObserver(this);
        this.setLayout(new BorderLayout());

        this.setPreferredSize(new Dimension(w / 4,h / 2));
        this.setMaximumSize(new Dimension(w / 4, h / 2));

        //Création zone de texte non éditable
        this.textArea = new JTextArea();
        this.textArea.setEditable(false);
        this.textArea.setFont(new Font(Font.MONOSPACED, Font.PLAIN, 15));
        this.textArea.setBackground(new Color(20, 20, 20));
        this.textArea.setForeground(new Color(255, 255, 255));
        this.textArea.setLineWrap(true);

        //Création d'un scroll automatique
        this.scrollPane = new JScrollPane(this.textArea);
        this.scrollPane.setVerticalScrollBarPolicy(JScrollPane.VERTICAL_SCROLLBAR_ALWAYS);

        //Création Jlabel Historique
        JLabel titre = new JLabel("\uD83D\uDCCB Actions precedente");
        titre.setFont(new Font(Font.MONOSPACED, Font.BOLD, 14));
        titre.setBackground(new Color(40, 40, 40));
        titre.setForeground(Color.BLACK);

        this.add(titre,BorderLayout.NORTH);
        this.add(scrollPane,BorderLayout.CENTER);

    }

    //Méthode pour ajouter un message dans la console
    public void log(String mes){
        this.Historique.add(mes);
        this.textArea.append(mes +"\n");
        //Scroll vers le bas
        this.textArea.setCaretPosition(this.textArea.getDocument().getLength());
    }

    @Override
    public void update() {

    }
}
