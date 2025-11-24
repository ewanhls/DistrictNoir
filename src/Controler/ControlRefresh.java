package Controler;
import Jeu.*;

import java.util.ArrayList;

import Interface.*;

//Reste de la tentative de ré-achitecture de mon code sous forme VMC
//VMC = Vue, Modèle, Controler



public class ControlRefresh {               //Ensemble de fonctions permettant de rafraichir les panneaux de la fenêtre principale
    
    public static void RefreshWest(FenetrePrincipale Fenetre, ArrayList<Carte> Pioche, Utilisateur utili, IA ia, ControlTools Control){
        Fenetre.updatePanneauWest(Pioche, utili, ia, Control);
    }

    public static void RefreshNorth(FenetrePrincipale Fenetre, IA ia){
        Fenetre.updatePanneauNorth(ia);
    }

    public static void RefreshSouth(FenetrePrincipale Fenetre, Utilisateur utili, ControlTools Control){
        Fenetre.updatePanneauSouth(utili,Control);
    }

    public static void RefreshCenter(FenetrePrincipale Fenetre, ArrayList<Carte> Riviere){
        Fenetre.updatePanneauCenter(Riviere);
    }
    
}
