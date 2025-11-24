package Jeu;


public abstract class  Carte {                                      //Classe mère de toutes les cartes
    
    int Valeur;                                                     //Valeur de la carte                              

    //Constructeur
    public Carte(int Valeur){                                       
        this.Valeur=Valeur;
    }

    //Fonctions 

    //Permet de transformer une carte en valeur dans matrice, définie dans les classes filles
    public abstract int[][] CtoM(int[][] Matrice);
    

    //Getters

    public int getValeur(){
        return Valeur;
    }



    //Permet de récupérer le chemin d'accès à l'image, définie dans les classes filles
    public abstract String getChemin();
}
