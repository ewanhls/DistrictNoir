package Jeu;


public class CarteSoutien extends Carte{
    
    public String Chemin;       //Chemin d'accès de l'image dans les fichiers

    //Constructeur
    public CarteSoutien(int Valeur){
            super(Valeur);
            this.Chemin="Assets/ImagesCartes/Soutien"+String.valueOf(Valeur)+".jpg";
    }


    //Permet de transformer une carte en valeur dans matrice
    public int[][] CtoM(int[][] Matrice){
        Matrice [0][this.Valeur - 5] ++;
        return Matrice;
    }

    //Getters

    public String getChemin(){
        return(Chemin);
    }


    //Override de la fonction toString pour afficher le type de la carte et sa valeur

    @Override

    public String toString(){
        return ("Soutien: "+ getValeur());
    }


    
}
