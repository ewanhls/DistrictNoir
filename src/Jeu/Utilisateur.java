package Jeu;
import Interface.*;
import java.util.*;
import javax.swing.JOptionPane;


//Ici, le passage entre la version "terminal" et la version interface s'est faite avec l'aide précieuse de l'IA, principalement Copilot

public class Utilisateur extends Joueur{


    //Constructeur
    public Utilisateur (String Nom){
        super(Nom);
    }


    //Méthodes

    public void Tour(ArrayList<Carte> Riviere, IA ia, FenetrePrincipale Fenetre) {          // Méthode qui gère le tour de l'utilisateur
        
    // Dans le cas où l'utilisateur n'a pas de carte dans sa main, il doit dans tout les cas ramasser
        if (this.Main.size() == 0) {
            Ramasse(Riviere, super.getMain(), super.getAcquis());   // Ramasse la rivière
            this.Recup = false;                                     // Remet la variable Recup à false
            JOptionPane.showMessageDialog(null, "Vous n'aviez plus de cartes, vous avez ramassé", "Information", JOptionPane.INFORMATION_MESSAGE); // Et l'annonce
        
        } else {                                    //Si il a encore des cartes
            if (this.Recup) {                       //Si il a encore le choix entre ramasser et poser 
                String[] options = {"Ramasser", "Poser", "Voir Acquis Utilisateur", "Voir Acquis IA"};              //Ensemble des options possibles

                boolean choixValide = false;                            // Variable pour vérifier si un choix valide a été fait, ce qui permet de ne pas faire avancer le jeu si il souhaite simplement ouvrir les acquis
                FenetreAcquis fenetreUtilisateur = null;                // Référence pour la fenêtre des acquis utilisateur
                FenetreAcquis fenetreIA = null;                         // Référence pour la fenêtre des acquis IA

                while (!choixValide) {                                  // Boucle jusqu'à ce qu'un choix valide soit fait: soit poser, soit ramasser
                    int choix = JOptionPane.showOptionDialog(           //On lui affiche ses options dans une fenêtre
                        null,                                           //On le centre dans l'écran
                        "Vous avez le choix entre ramasser, poser une carte ou voir les acquis.",                   //Affiche les différents choix possibles
                        "Choix de l'action",                                                                        //Nom de la fenetre
                        JOptionPane.DEFAULT_OPTION,                                                                 //Je fournis moi même les différentes options
                        JOptionPane.QUESTION_MESSAGE,                                                               //Donne le type de message
                        null,                                                                                       //Pas d'icône perso                             
                        options,                                                                                    //Les options possibles définies précédemment                 
                        options[0]                                                                                  //On met la première option par défaut, c'est-à-dire ramasser                 
                    );

                    if (choix == 0) {                                   // Si l'utilisateur choisit "Ramasser"
                        JOptionPane.showMessageDialog(null, "Vous avez choisi de ramasser", "Information", JOptionPane.INFORMATION_MESSAGE);        // On l'en informe
                        Ramasse(Riviere, super.getMain(), super.getAcquis());                                                                       // Ramasse la rivière
                        this.Recup = false;                                                                                                         // On remet la variable Recup à false
                        choixValide = true;                                                                                                         // Ramasser étant un choix valide, on sort de la boucle
                    
                    } else if (choix == 1) {                            // Si l'utilisateur choisit "Poser"
                        JOptionPane.showMessageDialog(null, "Vous avez choisi de poser une carte", "Information", JOptionPane.INFORMATION_MESSAGE); //On l'en informe
                        Poser(Riviere, super.getMain());                                                                                            // L'utilisateur pose une carte
                        choixValide = true;                                                                                                         // Poser étant un choix valide, on sort de la boucle
                    
                    } else if (choix == 2) {                                                                                                        // Si l'utilisateur choisit "Voir Acquis Utilisateur"
                        if (fenetreUtilisateur == null) {                                                                                           // Si la fenêtre n'existe pas
                            fenetreUtilisateur = new FenetreAcquis(super.getAcquis(), "Acquis de l'Utilisateur");                               // Crée la fenêtre acquis utilisateur
                            fenetreUtilisateur.setVisible(true);                                                                                    // Affiche la fenêtre des acquis utilisateur                       
                        }
                    } else if (choix == 3) {                                                                                                        // Si l'utilisateur choisit "Voir Acquis IA"
                        if (fenetreIA == null) {                                                                                                    // Si la fenêtre n'existe pas
                            fenetreIA = new FenetreAcquis(ia.getAcquis(), "Acquis de l'IA");                                                    // Crée la fenêtre acquis IA
                            fenetreIA.setVisible(true);                                                                                             // Affiche la fenêtre des acquis IA
                        }
                    } else {
                        // Si l'utilisateur ferme la fenêtre sans choisir, on force une action, que l'on choisi en tant que poser
                        JOptionPane.showMessageDialog(null, "Vous devez choisir une action. Par défaut, vous posez une carte.", "Attention", JOptionPane.WARNING_MESSAGE);              //Préviens l'utilisateur
                        Poser(Riviere, super.getMain());                                                                                                                                // L'utilisateur pose une carte
                        choixValide = true;                                                                                                                                             // Sortir de la boucle
                    }

                    // Fermer les fenêtres "Acquis" si elles sont ouvertes
                    if (choixValide) {                                                  // Si l'utilisateur choisie une option valide
                        if (fenetreUtilisateur != null) {                               // Si la fenêtre des acquis utilisateur est ouverte
                            fenetreUtilisateur.dispose();                               // On la ferme
                            fenetreUtilisateur = null;                                  // Réinitialiser la référence
                        }
                        if (fenetreIA != null) {                                        // Si la fenêtre des acquis IA est ouverte
                            fenetreIA.dispose();                                        // On la ferme
                            fenetreIA = null;                                           // Réinitialiser la référence
                        }
                    }
                }

            } else {                                                                    // Si l'utilisateur ne peut pas ramasser
                
            // Options pour les boutons
                String[] options = {"Poser une carte", "Voir Acquis Utilisateur", "Voir Acquis IA"};

                boolean choixValide = false;                                            // Variable pour vérifier si un choix valide a été fait
                FenetreAcquis fenetreUtilisateur = null;                                // Référence pour la fenêtre des acquis utilisateur
                FenetreAcquis fenetreIA = null;                                         // Référence pour la fenêtre des acquis IA

                while (!choixValide) { // Boucle jusqu'à ce qu'un choix valide soit fait
                    // Affiche une boîte de dialogue avec les options 
                    int choix = JOptionPane.showOptionDialog(
                        null,
                        "Vous pouvez poser une carte ou consulter les acquis.",
                        "Choix de l'action",
                        JOptionPane.DEFAULT_OPTION,
                        JOptionPane.INFORMATION_MESSAGE,
                        null,
                        options,
                        options[0]
                    );

                    if (choix == 0) {                                                               // Si l'utilisateur choisit de poser
                        Poser(Riviere, super.getMain());                                            // On lance la méthode de pose
                        choixValide = true;                                                         // On indique qu'un choix valide a été fait
                    
                    } else if (choix == 1) {                                                        // Si l'utilisateur choisit "Voir Acquis Utilisateur"
                        if (fenetreUtilisateur == null) {                                           // Si la fenêtre n'existe pas
                            fenetreUtilisateur = new FenetreAcquis(super.getAcquis(), "Acquis de l'Utilisateur");           //L'instancie
                            fenetreUtilisateur.setVisible(true);                                                                // Et l'affiche
                        }
                    
                    } else if (choix == 2) {                                                        // Si l'utilisateur choisit "Voir Acquis IA"
                        if (fenetreIA == null) {                                                    // Créer la fenêtre si elle n'existe pas
                            fenetreIA = new FenetreAcquis(super.getAcquis(), "Acquis de l'IA"); // L'instancie
                            fenetreIA.setVisible(true);                                             // Et l'affiche
                        }
                    } else {
                        // Si l'utilisateur ferme la boîte de dialogue sans choisir, on force une action, que l'on choisit comme étant  la pose d'une carte
                        JOptionPane.showMessageDialog(null, "Vous devez poser une carte.", "Attention", JOptionPane.WARNING_MESSAGE);
                        Poser(Riviere, super.getMain());
                        choixValide = true; // Sortir de la boucle
                    }

                    // Fermer les fenêtres "Acquis" si elles sont ouvertes
                    if (choixValide) {
                        if (fenetreUtilisateur != null) {
                            fenetreUtilisateur.dispose();
                            fenetreUtilisateur = null; // Réinitialiser la référence
                        }
                        if (fenetreIA != null) {
                            fenetreIA.dispose();
                            fenetreIA = null; // Réinitialiser la référence
                        }
                    }
                }
            }
        }
    }




    public static void Ramasse(ArrayList<Carte> Riviere, ArrayList<Carte> Main, int[][] Acquis){        //Méthode qui gère le ramassage de la rivière
       
        int nbRamasse = Math.min(5, Riviere.size());                                                    //Prend le minimum entre 5 et la taille de la rivière, gère le cas où il n'y a pas assez de carte
        JOptionPane.showMessageDialog(null, "Vous avez ramassé", "Information", JOptionPane.INFORMATION_MESSAGE);           //Indique le ramassage des cartes à l'utilisateur        
        for (int i = 0; i < nbRamasse; i++) {                                                           //Pour le nombre de carte à ramasser

            Carte carte = Riviere.get(Riviere.size() - 1);                                              //Prend la dernière carte de la rivière
            Acquis = carte.CtoM(Acquis);                                                                //L'ajoute à la matrice Acquis, grâce à la fonction CtoM
            Riviere.remove(Riviere.size() - 1);                                                         //Et la supprime de la rivière
    }
}
    
public static void Poser(ArrayList<Carte> Riviere, ArrayList<Carte> Main) { // Méthode qui gère la pose de carte dans la rivière
    if (Main.isEmpty()) {                                                   //Si la main est vide (pas censé arriver)
        JOptionPane.showMessageDialog(null, "Votre main est vide, vous ne pouvez pas poser de carte.", "Erreur", JOptionPane.ERROR_MESSAGE);        //Affiche une erreur
        return;
    }

    // Préparer les options pour la liste déroulante
    String[] options = new String[Main.size()];               //Crée la liste des options, de la même longueur que la main
    for (int i = 0; i < Main.size(); i++) {
        options[i] = (i + 1) + ": " + Main.get(i).toString(); // Récupère les toString de toutes les cartes
    }

    // Afficher une boîte de dialogue avec une liste déroulante
    String choix = (String) JOptionPane.showInputDialog(
        null,
        "Quelle carte voulez-vous poser ?",
        "Choix de la carte",
        JOptionPane.QUESTION_MESSAGE,
        null,
        options,
        options[0]
    );

    if (choix != null) {                                    // Si l'utilisateur a fait un choix
        int index = Integer.parseInt(choix.split(":")[0]) - 1; // On prend l'indice de ce choix
        Riviere.add(Main.get(index));                          // Et on ajoute la carte choisie à la rivière
        JOptionPane.showMessageDialog(null, "Vous avez posé la carte " + Main.get(index), "Information", JOptionPane.INFORMATION_MESSAGE);              //Et on l'annonce à l'utilisateur
        Main.remove(index); // Supprimer la carte de la main
    } else {
        // Si l'utilisateur ferme la fenêtre sans choisir, on force une action, ici la pose de la première carte
        JOptionPane.showMessageDialog(null, "Vous devez poser une carte. Par défaut, vous posez la première carte.", "Attention", JOptionPane.WARNING_MESSAGE);
        Riviere.add(Main.get(0)); // Ajouter la première carte de la main à la rivière
        Main.remove(0); // Supprimer la première carte de la main
    }
}

    public void Distrib(ArrayList<Carte> Pioche){                                                       //Distribue 5 cartes au joueur
        for (int i=0;i<5;i++){                                                                          
            Main.add(Pioche.get(0));                                                                    //Ajoute la première carte de la pioche à la main                                       
            Pioche.remove(0);                                                                           //Supprime la carte de la pioche
        }
    }


    //Override de la méthode toString pour afficher les informations du joueur
    @Override
    public String toString(){
        return ("Utilisateur:"+ Nom + "Main:" + super.getMain() + "Acquis:" + super.getAcquis());
    }
    
}
