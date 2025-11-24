package Jeu;

public class CarteVille extends Carte{
    

    public String NomQuartier;      //Nom du quartier
    public String Chemin;           //Chemin d'accèes dans les fichiers


    //Constructeur
    public CarteVille(int Valeur){
                super(Valeur);
                this.Chemin="Assets/ImagesCartes/Ville"+(Valeur+1)+".jpg";
                switch (Valeur){                    //Selon la valeur de la carte, on affecte un nom de quartier
                    case 0:
                        this.NomQuartier = "Docks";
                        break;
                    case 1:
                        this.NomQuartier = "Hometown";
                        break;
                    case 2:
                        this.NomQuartier = "Police Station";
                        break;
                    case 3:
                        this.NomQuartier = "How did you get here?";
                        break;
                }
    
            }

    //Permet de transformer une carte en valeur dans matrice
    public int[][] CtoM(int[][] Matrice){
        Matrice [3][this.Valeur] ++;

        return Matrice;

    }



    //Getters

    public String getNomQuartier(){
        return(NomQuartier);
    }

    public String getChemin(){
        return(Chemin);
    }


    //Override de la fonction toString pour afficher le type de la carte et le nom du quartier

    @Override

    public String toString(){
        return ("Ville: "+ this.NomQuartier);
    }


}
