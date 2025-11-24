package Jeu;

public class CarteAlliance extends Carte {
    

    public String Chemin;       //Chemin d'accès de l'image dans les fichiers


    //Constructeur
    public CarteAlliance(int Valeur){                               
            super(Valeur);
            this.Chemin="Assets/ImagesCartes/Alliance"+String.valueOf(Valeur)+".jpg";
    }


    //Permet de transformer une carte en valeur dans matrice
    public int[][] CtoM(int[][] Matrice){
        Matrice [1][this.Valeur-1] ++;

        return Matrice;

    }

    //Getters
    public String getChemin(){
        return(Chemin);
    }


    //Override de la fonction toString pour afficher le type de la carte et sa valeur

    @Override

    public String toString(){
        return ("Alliance: +"+ getValeur());
    }
}
