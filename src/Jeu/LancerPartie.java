
package Jeu;
import java.util.*;
import javax.swing.JOptionPane;

//Passage du code d'une version "terminal" à une version interface grandement aidée par l'IA, notamment Copilot

public class LancerPartie {             //Classe regroupant les méthodes de lancement de la partie
    
    public static Utilisateur DefineUtili() {                           //Définie l'utilisateur
        String nom = JOptionPane.showInputDialog(null, "Entrez le nom du joueur :", "Nom du joueur", JOptionPane.PLAIN_MESSAGE);      //Récupère l'entrée utilisateur via une fenetre d'input
    
        //Si l'utilisateur annule ou ne met rien, on lui attribue un nom par défaut
        if (nom == null || nom.trim().isEmpty()) {
            nom = "Joueur";
        }
        //Crée et retourne le nouvel utilisateur crée
        return new Utilisateur(nom);
    }

    public static IA DefineIA() {                                       //Défini l'IA
        String nom = JOptionPane.showInputDialog(null, "Entrez le nom de l'IA :", "Nom de l'IA", JOptionPane.PLAIN_MESSAGE);          //Récupère l'entrée utilisateur via une fenetre d'input
    
        //Si l'utilisateur annule ou ne met rien, on attribue un nom par défaut à l'IA
        if (nom == null || nom.trim().isEmpty()) {
            nom = "IA"; 
        }
        //Crée et retourne la nouvelle IA crée
        return new IA(nom);
    }

    public static void Regle() {                //Méthode permettant d'afficher les règles du jeu si l'utilisateur le souhaite
        int choix = JOptionPane.showConfirmDialog(          //Récupère le choix de l'utilisateur via une fenetre de choix oui/non
            null,
            "Voulez-vous voir les règles du jeu ?",
            "Règles du jeu",
            JOptionPane.YES_NO_OPTION
        );
    
        if (choix == JOptionPane.YES_OPTION) {                      //Si l'utilisateur a choisi de voir les règles
            String regles = "Voici les règles du jeu :\n" +
                                "\n" +
                                "- Le but du jeu est d être le parrain de la mafia le plus puissant.\n" +
                                "- Le jeu se déroule en 4 manches, de 6 tours chacun.\n" +
                                "- A chaque tour, vous avez le choix entre poser une de vos carte dans la rivière, ou acquérir les 5 dernières cartes de la rivière.\n" +
                                "- Attetion, vous ne pouvez ramasser qu une seule fois par manche.\n" +
                                "- Le joueur qui a le plus de points ou qui contrôle tout les quartiers à la fin du jeu gagne.";
    
            JOptionPane.showMessageDialog(null, regles, "Règles", JOptionPane.INFORMATION_MESSAGE);         //Affiche les règles du jeu dans une fenetre d'information
        } else {
            JOptionPane.showMessageDialog(null, "Pas de problème, on peut commencer à jouer !", "C’est parti", JOptionPane.INFORMATION_MESSAGE);            //Si l'utilisateur ne veut pas voir les règles, on lui affiche un message de confirmation
        }
    }




    public static ArrayList<Carte> PiocheDebut(){                             //Méthode permettant de créer la pioche de départ
        int[][] pioche ={{5,6,7,8},{0,4,2,1},{3,4,2,0},{1,1,1,0}};            //Crée la pioche avec le nombre de carte correspondant

        ArrayList<Carte> Pioche = new ArrayList<>();                          //Instancie la pioche sous forme d'une Arraylist de carte

        for (int i=0;i<4;i++){                                                //Parcours les lignes de la pioche, chaque ligne correspondant à un type de carte
            for (int j=0;j<4;j++){                                            //Parcours les colonnes de la pioche, chaque colonne correspondant à une valeur                        
                for (int k=0;k<pioche[i][j];k++){                             //Ajoute le nombre de carte correspondant
                    switch (i) {                                              //Selon la ligne de la pioche
                        case 0:                                                 
                            Pioche.add(new CarteSoutien(j+5));
                            break;
                        case 1:
                            Pioche.add(new CarteAlliance(j+1));
                            break;
                        case 2:
                            Pioche.add(new CarteTrahison(j+1));
                            break;
                        case 3:
                            if (j==3){}
                            else{
                                Pioche.add(new CarteVille(j));
                            }
                            break;
                    }
                }
            }
        }
        Collections.shuffle(Pioche);                                          //Mélange la pioche

        for (int i=0;i<3;i++){                                                //Enlève 3 cartes de la pioche
            Pioche.remove(0);
        }
       
        return Pioche;

    }    

    public static ArrayList<Carte> DefineRiviere(ArrayList<Carte> Pioche){  //Défini la rivière
        
        ArrayList<Carte> Riviere = new ArrayList<>();                       //Instancie la rivière sous forme d'une Arraylist de carte    
        for (int i=0;i<2;i++){                                              //Ajoute 2 cartes à la rivière           
            Riviere.add(Pioche.get(0));     
            Pioche.remove(0);                                               //Et les retire de la pioche
        }
        return Riviere;
    }
    


}
