package Modele;
import Vue.*;
import Controleur.*;

public class Main {
    public static void main(String[] args) {
        ControleurAcceuil ctrl = new ControleurAcceuil();
        VueAcceuil VAcceuil = new VueAcceuil( ctrl );
        }
}
