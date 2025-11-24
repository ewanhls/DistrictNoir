package Interface;
import Controler.*;
import Jeu.*;
import java.awt.*;
import java.util.*;
import javax.swing.*;



//Toute la partie interface a été grandement aidée par l'IA, principalement Copilot

public class FenetrePrincipale extends JFrame {

    //Classe de la fenetre de jeu

    private PanneauPiocheEtPiece panneauWest;
    private PanneauMainIA panneauNorth;
    private PanneauMainUtili panneauSouth;
    private PanneauRiviere panneauCenter;


    public FenetrePrincipale(IA ia, Utilisateur utili, ControlTools Control) {
        super("District Noir");                         //Donne le nom du JFrame
        setDefaultCloseOperation(EXIT_ON_CLOSE);        //Fenetre fermable via la croix           
        setExtendedState(MAXIMIZED_BOTH);               //Fenetre qui prend tout l'écran 
        setLayout(new GridBagLayout());                 //Défini son layout en GridBag. Choix qui me paraissait le plus judicieux.


        // Défini un par un les différentes parties de l'interface

        // WEST   -> Partie avec la pioche et les boutons ramasser. Piece car je souhaite intégrer une animation de lancer de pièce, qui permet de déterminer le J1
        this.panneauWest = new PanneauPiocheEtPiece(Control);               // Instancie le panneau West
        GridBagConstraints gbcWest = new GridBagConstraints();              // Instancie les contraintes qui y sont liées
        gbcWest.fill = GridBagConstraints.BOTH;                             // S'étend dans les deux directions
        gbcWest.gridx = 0;                                                  // Placement du panneau dans le grid Bag: en 0;0
        gbcWest.gridy = 0;
        gbcWest.gridheight = 3;                                             //Donne la taille du panneau: il s'étend sur les trois lignes
        gbcWest.weightx = 0.5;                                              //Donne le poids du panneau sur l'ensemble de la fenetre
        gbcWest.weighty = 1.0;
        add(panneauWest, gbcWest);                                          //Ajoute le panneau à la fenetre

        // NORTH    -> Partie avec la main de l'IA et le bouton pour voir ses acquis
        this.panneauNorth = new PanneauMainIA(ia);                          // Instancie le panneau North
        GridBagConstraints gbcNorth = new GridBagConstraints();             // Instancie les contraintes qui y sont liées
        gbcNorth.gridx = 1;                                                 // Placement du panneau dans le grid Bag: en 1;0
        gbcNorth.gridy = 0;                                                 
        gbcNorth.weighty = 0;                                               // Donne le poids du panneau
        gbcNorth.fill = GridBagConstraints.BOTH;                            //S'étend dans les deux directions
        add(panneauNorth, gbcNorth);                                        //Ajoute le panneau à la fenêtre

        // SOUTH    -> Partie avec la main de l'utilisateur et le bouton pour voir ses acquis
        this.panneauSouth = new PanneauMainUtili(utili);                    // Instancie le panneau South
        GridBagConstraints gbcSouth = new GridBagConstraints();             // Instancie les contraintes
        gbcSouth.gridx = 1;                                                 // Placement du panneau: en 1;2
        gbcSouth.gridy = 2;                         
        gbcSouth.weighty = 0;                                               // Donne le poids du panneau
        gbcSouth.fill = GridBagConstraints.BOTH;                            // S'étend dans les deux directions
        add(panneauSouth, gbcSouth);                                        // L'ajoute au panneau

        // CENTER   -> Partie avec la rivière
        this.panneauCenter = new PanneauRiviere();                          // Instancie le panneau Center
        GridBagConstraints gbcCenter = new GridBagConstraints();            // Instancie les contraites
        gbcCenter.gridx = 1;                                                // Donne la position du panneau dans la fenetre: 1;1
        gbcCenter.gridy = 1;
        gbcCenter.weightx = 1.0;                                            // Donne le poids du panneau dans la fenêtre
        gbcCenter.weighty = 1.0;
        gbcCenter.fill = GridBagConstraints.BOTH;                           // S'étends dans les deux directions
        add(panneauCenter, gbcCenter);                                      // L'ajoute à la fenetre

        setVisible(true);                                                   // Rend la fenetre visible
    }

    // Méthode pour mettre à jour le panneau NORTH (Main de l'IA)
    public void updatePanneauNorth(IA ia) {
        this.panneauNorth.updateMainIA(ia);                                 // Méthode définie dans la classe correspondante
        revalidate();                                                       // Ajoute/retire les composants modifiés
        repaint();                                                          // Redessinne l'interface
    }

    // Méthode pour mettre à jour le panneau SOUTH (Main de l'utilisateur)
    public void updatePanneauSouth(Utilisateur utili, ControlTools Control) {
        panneauSouth.updateMainUtili(utili, Control);                                 // Méthode définie dans la classe correspondante
        revalidate();                                                       // Ajoute/retire les composants modifiés
        repaint();                                                          // Redessinne l'interface
    }

    // Méthode pour mettre à jour le panneau CENTER (Rivière)
    public void updatePanneauCenter(ArrayList<Carte> riviere) {
        panneauCenter.updateRiviere(riviere);                                 // Méthode définie dans la classe correspondante
        revalidate();                                                       // Ajoute/retire les composants modifiés
        repaint();                                                          // Redessinne l'interface
    }

    //méthode pour mettre à jour le panneau WEST (Pioche et pièces)
    public void updatePanneauWest(ArrayList<Carte> Pioche, Utilisateur utili, IA ia, ControlTools Control) {
        panneauWest.updatePiocheEtPiece(Pioche, utili.getRecup(), ia.getRecup(), Control); // Méthode définie dans la classe correspondante
        revalidate();                                                         // Ajoute/retire les composants modifiés                              
        repaint();                                                          // Redessinne l'interface
    }

    // Méthode pour tout refresh
    public void updateAll(ArrayList<Carte> Pioche, ArrayList<Carte> Riviere, Utilisateur utili, IA ia, ControlTools Control) {
        updatePanneauWest(Pioche, utili, ia, Control);
        updatePanneauNorth(ia);
        updatePanneauSouth(utili, Control);
        updatePanneauCenter(Riviere);
        revalidate();
        repaint();
    }
}
