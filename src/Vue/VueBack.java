package Vue;
import javax.imageio.ImageIO;
import javax.swing.*;
import java.awt.*;
import java.io.File;
import java.io.IOException;

public class VueBack extends JPanel {
    private Image fond;

    public VueBack(String chem) {
        try {
            fond = ImageIO.read(new File(chem));
        } catch (IOException e) {
            System.out.println(" Erreur : Impossible de charger l'image de fond. Vérifie le dossier ressources ");
            e.printStackTrace();
        }
    }

    @Override
    public void paintComponent(Graphics g){
        super.paintComponent(g);
        if(this.fond!=null){
            g.drawImage(this.fond,0,0,getWidth(),getHeight(),this);
        }
    }
}
