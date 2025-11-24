package Jeu;
import java.util.*;

public class IA extends Joueur{
    
    
    //Constructeur
    public IA (String Nom){
        super(Nom);
    }

    public int DetTour(){                                                                                  //Méthode qui détermine le tour de l'IA selon une pondération simple, donnant plus de poids aux derniers tours                         
        Random rand = new Random();
        int val=rand.nextInt(10);

        if (val<3){
            return 3;                                                                                      //Renvoie 3 si le nombre aléatoire est inférieur à 3
        }
        else if (val>=3 && val<7){
            return 4;                                                                                      //Si valeur comprise entre 3 et 6, renvoie 4
        }
        else{
            return 5;                                                                                      //Sinon renvoie 5
        }
    }

    public void Tour( ArrayList<Carte> Riviere, int tour, int IARammasse){                                 //Méthode qui gère le tour de l'IA        

        if (tour==IARammasse){                                                                             //Fais ramasser l'IA au tour défini précédemment
            Ramasse(Riviere, super.getMain(),super.getAcquis());                            
                }
        else{
            Poser(Riviere, super.getMain());                                                               //Sinon pose une carte                          
            
                }
                        }

        
    public static void Ramasse(ArrayList<Carte> Riviere, ArrayList<Carte> Main, int[][] Acquis){        //Méthode qui gère le ramassage de l'IA
        
        int nbRamasse = Math.min(5, Riviere.size());                                                    //Prend le minimum entre 5 et la taille de la rivière, gère le cas où il n'y a pas assez de carte
        
        for (int i = 0; i < nbRamasse; i++) {                                                           //Pour le nombre de carte à ramasser
            
            Carte carte = Riviere.get(Riviere.size() - 1);                                              //Prend la dernière carte de la rivière
            Acquis = carte.CtoM(Acquis);                                                                //L'ajoute à la matrice Acquis, grâce à la fonction CtoM
            Riviere.remove(Riviere.size() - 1);                                                         //Et la supprime de la rivière
        }
        }
            


   

    public static void Poser(ArrayList<Carte> Riviere, ArrayList<Carte> Main){                              //Méthode qui gère la pose de l'IA      
        Random rand = new Random();

        if(Main.size() == 1){                                                                               //Si il ne reste qu'une seule carte dans la main,pose la carte
            Riviere.add(Main.get(0));
            Main.remove(0);
        }

        else{
        int Choix = rand.nextInt(Main.size()-1);                                                            //Pose une carte aléatoire                                     
        Riviere.add(Main.get(Choix));
        Main.remove(Choix);
        }
    }

    public void Distrib(ArrayList<Carte> Pioche){                                                           //Distribue 5 cartes au joueur
        for (int i=0;i<5;i++){                                                                          
            Main.add(Pioche.get(0));                                                                        //Ajoute la première carte de la pioche à la main                                       
            Pioche.remove(0);                                                                               //Supprime la carte de la pioche
        }
    }


    //Override de la méthode toString pour afficher les informations du joueur
    @Override
    public String toString(){
        return ("IA:"+ Nom + "Acquis:" + super.getAcquis());
    }



}