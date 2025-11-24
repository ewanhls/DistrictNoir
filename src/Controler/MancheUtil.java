package Controler;
import Interface.*; // Ajoutez cette importation en haut du fichier
import Jeu.*;
import java.util.*;
import javax.swing.*;


public class MancheUtil {
    


    public static void Manche(ControlTools Control, FenetrePrincipale Fenetre,IA IA , Utilisateur Utili, ArrayList<Carte> Riviere, ArrayList<Carte> Pioche ){     //Défini la manche      
       
        Fenetre.updateAll(Pioche, Riviere, Utili, IA, Control);                                                   //Met à jour l'ensemble de la fenêtre principale
        Utili.Distrib(Pioche);                                                                                    //Distribue les 5 cartes au joueur Utilisateur
        IA.Distrib(Pioche);                                                                                       //Distribue les 5 cartes à l'IA                                                 
        Fenetre.updateAll(Pioche, Riviere, Utili, IA, Control);                                                   //Met à jour l'ensemble de la fenêtre principale
        int IARammasse=IA.DetTour();                                                                              //Détermine à quel tour l'IA devra ramasser


        Joueur J1 = determineJ1(IA,Utili);                                                                        //Détermine le joueur qui commence
        JOptionPane.showMessageDialog(null,"Le joueur "+ J1.getNom() +" commence","Information", JOptionPane.INFORMATION_MESSAGE);               //Et l'annonce via une pop-up


        if (J1.equals(IA)){                                                                                       //Si le joueur qui commence est l'IA                            
            for (int i=0;i<6;i++){                                                                                //Pour 5 manches
                IA.Tour(Riviere,i,IARammasse);                                                                    //L'IA joue                         
                ControlRefresh.RefreshNorth(Fenetre,IA);                                                          //Met à jour la partie de fenêtre principale avec les cartes de l'IA
                ControlRefresh.RefreshCenter(Fenetre,Riviere);                                                    //Met à jour la partie de fenêtre principale avec les cartes de la rivière
                Utili.Tour(Riviere,IA,Fenetre);                                                                   //Puis l'utilisateur joue
                ControlRefresh.RefreshSouth(Fenetre,Utili,Control);                                               //Met à jour la partie de fenêtre principale avec les cartes de l'utilisateur          
                ControlRefresh.RefreshCenter(Fenetre,Riviere);                                                    //Met à jour la partie de fenêtre principale avec les cartes de la rivière

            }}
        
        else{                                                                                                      //Si le joueur qui commence est l'utilisateur
            for (int i=0;i<6;i++){                                                                                 //Pour 5 manches             
                Utili.Tour(Riviere,IA,Fenetre);                                                                    //L'utilisateur joue      
                ControlRefresh.RefreshSouth(Fenetre,Utili,Control);                                                //Met à jour la partie de fenêtre principale avec les cartes de l'utilisateur                 
                ControlRefresh.RefreshCenter(Fenetre,Riviere);                                                     //Met à jour la partie de fenêtre principale avec les cartes de la rivière
                IA.Tour(Riviere,i,IARammasse);                                                                     //Puis l'IA joue                   
                ControlRefresh.RefreshNorth(Fenetre,IA);                                                           //Met à jour la partie de fenêtre principale avec les cartes de l'IA
                ControlRefresh.RefreshCenter(Fenetre,Riviere);                                                     //Met à jour la partie de fenêtre principale avec les cartes de la rivière
            }
        }

        
    }

    public static void ResetRecup(Utilisateur Utili, IA IA){                                                      //Réinitialise le booléen de récupération des cartes
        
        Utili.setRecup(true);
        IA.setRecup(true);
    }

    public static Joueur determineJ1(IA IA , Utilisateur Utili){                                                   //Défini le joueur qui commence
        Random rand = new Random();
        if (rand.nextInt(2) == 1){
            return IA;
        } 
        else{
            return Utili;
        }
    }

    public static void CalculPoint(FenetrePrincipale Fenetre,Joueur IA, Utilisateur Utili){                       //Calcule les points de chaque joueur
        
        int PointsIA = 0;                                                                                         //Initialise les points des joueurs à 0
        int PointsUtili = 0;                                                                                      
        int[][] MatriceIA = IA.getAcquis();                                                                       //Récupère les matrices Acquis des joueurs
        int[][] MatriceUtili = Utili.getAcquis();
        FenetreAcquis FenetreIA = new FenetreAcquis(Utili.getAcquis(),  Utili.getNom());                          //Crée des instances de fenetres Acquis
        FenetreAcquis FenetreUtili = new FenetreAcquis(IA.getAcquis(),  IA.getNom());

        FenetreIA.setVisible(true);                                                                               //Affiche les fenêtres Acquis
        FenetreUtili.setVisible(true);

            PointsIA += 5*Minimum(MatriceIA);                                                                       //Ajoute 5 points pour chaque série complète de cartes Soutiens                                                 
            PointsUtili += 5*Minimum(MatriceUtili);

            for (int k=0;k<4;k++){                                                                                  //Parcours les colonnes de la matrice, chaque colonne correspondant à un type de carte                       

                if (MatriceIA[0][k] > MatriceUtili[0][k]){                                                          //Si un des joueurs a plus de cartes Soutiens que l'autre
                    PointsIA += k+5;                                                                                //Donne les points correpsondant
                }
                else if (MatriceIA[0][k] < MatriceUtili[0][k]){
                    PointsUtili += k+5;  
                } 

                for (int i=1;i<3;i++){                                                                              //Parcours les lignes 2 et 3 de la matrice          

                    if (i==1){                                                                                      //La ligne 1 correspond aux cartes Alliances
                        PointsIA += MatriceIA[i][k] * (k+1);                                                        //Donne les points correspondants
                        PointsUtili += MatriceUtili[i][k] * (k+1);
                    }
                    else if (i==2){ 
                        PointsIA += MatriceIA[i][k] * -(k+1);                                                       //La ligne 2 correspond aux cartes Trahison                      
                        PointsUtili += MatriceUtili[i][k] * -(k+1);                                                 //Enlève les points correspondants
                    }
                }
            }

            if (PointsIA > PointsUtili){                                                                                                                            //Si l'IA a plus de points
            //Affiche le vainqueur et les points des joueurs
            JOptionPane.showMessageDialog(null, "Le vainqueur est " + IA.getNom() + ", il possède le plus de points ("+PointsIA+")\nLe joueur "+Utili.getNom()+" a fini avec "+ PointsUtili, "Victoire", JOptionPane.INFORMATION_MESSAGE);
        }
            else if (PointsIA < PointsUtili){                                                                                                                       //Si l'utilisateur a plus de points
            //Affiche le vainqueur et les points des joueurs
            JOptionPane.showMessageDialog(null, "Le vainqueur est " + Utili.getNom() + ", il possède le plus de points ("+PointsUtili+")\nLe joueur "+IA.getNom()+" a fini avec "+ PointsIA, "Victoire", JOptionPane.INFORMATION_MESSAGE);
        }
            else{
                JOptionPane.showMessageDialog(null, "Egalite\nLes deux joueurs ont "+PointsIA+" points.", "Victoire", JOptionPane.INFORMATION_MESSAGE);       
            }
        }

    public static int Score(int[][] Matrice){                                                                 //Prends le score de la première ligne de la matrice
        int score = 0;                                                                                             // Initialise le score à 0
        for (int i = 0; i < Matrice[0].length; i++) {                                                             //Parcours la ligne
            score += Matrice[0][i];                                                                                //Ajoute les éléments de la ligne au score
        }
        return score;                                                                                              //Retourne le score
    }
    public static int Minimum(int[][] Matrice) {                                                                        //Prends le minimum de la première ligne de la matrice
        int min = Matrice[0][0];                                                                                        // Initialise le minimum avec le premier élément de la ligne                                    
        
        for (int i = 0; i < Matrice[0].length; i++) {                                                                   //Parcours la ligne
            if (Matrice[0][i] < min) {                                                                                  //Si l'élément est plus petit que le minimum                                    
                min = Matrice[0][i];                                                                                    // Mettre à jour le minimum si un élément plus petit est trouvé
            }
        }
        return min;                                                                                                     //Retourne le minimum   
    }

    public static Boolean VerifVictoire(Joueur IA, Utilisateur Utili){                                                      //Vérifie si un joueur a gagné en contrôlant la ville
        int[][] MatriceIA = IA.getAcquis();                                                                                 //Récupère les matrices Acquis                                
        int[][] MatriceUtili = Utili.getAcquis();

        if (MatriceIA[3][0] == 1 && MatriceIA[3][1] == 1 && MatriceIA[3][2] == 1 ){                                         //Si l'IA possède tous les quartier de la ville     
        //Affiche le vainqueur       
        JOptionPane.showMessageDialog(null, "Le vainqueur est " + IA.getNom() + ", il contrôle la ville", "Victoire", JOptionPane.INFORMATION_MESSAGE);            return true;
        }   
        else if (MatriceUtili[3][0] == 1 && MatriceUtili[3][1] == 1 && MatriceUtili[3][2] == 1){                           //Si l'utilisateur possède tous les quartier de la ville  
        //Affiche le vainqueur                   
        JOptionPane.showMessageDialog(null, "Le vainqueur est " + Utili.getNom() + ", il contrôle la ville", "Victoire", JOptionPane.INFORMATION_MESSAGE);            return true;
        }
        else{
            return false;
        }
        
    
}
}
