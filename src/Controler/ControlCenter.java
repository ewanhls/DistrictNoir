package Controler;
import Interface.*;
import Jeu.*;
import java.util.ArrayList;

public class ControlCenter {
    

    public static void main(String[] args) {                                //Mon main
        
        
        LancerPartie.Regle();                                               //Affiche les règles du jeu selon le choix de l'utilisateur            
        Boolean Fin = false;                                                //Défini la fin de la partie          
        int NbManche = 1;                                                   //Défini le numéro de la manche
        
        Utilisateur Utili = LancerPartie.DefineUtili();                     //Crée l'utilisateur
        IA IAs = LancerPartie.DefineIA();                                   //Crée l'IA  
        ControlTools Control = new ControlTools();                          

        FenetrePrincipale Fenetre = new FenetrePrincipale(IAs, Utili, Control);

        ArrayList<Carte> Pioche = LancerPartie.PiocheDebut();               //Crée la pioche 
        ArrayList<Carte> Riviere = LancerPartie.DefineRiviere(Pioche);      //Crée la rivière
        Fenetre.updatePanneauWest(Pioche, Utili, IAs, Control);

        while (Fin == false && NbManche<5){                                 //Tant que les conditions de victoire ne sont pas remplies et que le nombre de manches est inférieur à 5
            MancheUtil.Manche(Control, Fenetre, IAs, Utili,Riviere,Pioche); //Joue une manche
            //System.out.println("Fin de la manche: " + NbManche);          //Annonce la fin de la manche
            MancheUtil.ResetRecup(Utili,IAs);                               //Réinitialise les récupérations des joueurs    
            Fin = MancheUtil.VerifVictoire(IAs, Utili);                     //Vérifie si un joueur a gagné, si oui met fin à la partie

            NbManche++;
        }

        if(Fin == false){                                                   //Si la condition de victoire n'est pas remplie
            MancheUtil.CalculPoint(Fenetre, IAs, Utili);                             //Calcule les points et annonce le vainqueur
        }
}
}
