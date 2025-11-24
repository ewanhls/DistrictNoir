package Jeu;
import java.util.*;

public class Joueur{                //Classe mère de tous les joueurs

    String Nom;                     //Nom du joueur
    ArrayList<Carte> Main;          //Main du joueur, sous forme d'une Arraylist de cartes
    public int [][] Acquis;         //Acquis du joueur, sous forme d'un tableau 2D
    Boolean Recup;                  //Boolean qui indique si le joueur a ramassé ou non pour une manche

    public Joueur(String Nom){
        this.Nom = Nom;
        this.Main = new ArrayList<>();
        this.Acquis = new int [4][4];
        this.Recup = true;
    }
    


    //Getters

    public String getNom(){
        return Nom;
    }

    public ArrayList<Carte> getMain(){
        return Main;
    }
    
    public int[][] getAcquis(){
        return Acquis;
    }

    public Boolean getRecup(){
        return Recup;
    }

    //Setters
     
    public void setNom(String Nom){
        this.Nom=Nom;
    }  

    public void setMain(ArrayList<Carte> Main){
        this.Main=Main;
    }

    public void setAcquis(int[][] Acquis){
        this.Acquis=Acquis;
    } 

    public void setRecup(Boolean Recup){
        this.Recup=Recup;
    }
    @Override
    public String toString(){
        return (Nom);
    }


}
