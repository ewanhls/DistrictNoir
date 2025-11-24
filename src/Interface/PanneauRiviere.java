package Interface;
import Jeu.*;
import java.awt.*;
import java.util.*;
import javax.swing.*;

public class PanneauRiviere extends JPanel {                                            //Classe du panneau central
    
    
    public PanneauRiviere() {                                                           //Constructeur sans argument
        super(new GridBagLayout());                                                     //On crée un panel en GridBag Layout
        //setBackground(Color.CYAN);

        JPanel cartesPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 10, 10));     //Le panneau interne contenant les cartes, sous forme d'un flowLayout centrant les éléments, avec un espacement de 10
        cartesPanel.setOpaque(false);                                                   //Rend le panel transparent

        for (int i = 0; i < 12; i++) {                                                  //Pour 12 panneau,
            JPanel carte = new JPanel();                                                //on crée le panneau
            carte.setPreferredSize(new Dimension(100, 150));                            //Lui donne des dimensions
            //carte.setBackground(Color.RED);
            carte.setBorder(BorderFactory.createLineBorder(Color.BLACK));               //Lui applique une bordure
            cartesPanel.add(carte);                                                     //Et l'ajoute au panel de carte
        }

        GridBagConstraints gbc = new GridBagConstraints();                              //Initialise des contraintes
        gbc.gridy = 0;                                                                  //Le panneau interne se place au premier
        gbc.anchor = GridBagConstraints.CENTER;                                         //Le panneau se place au milieu du panneau central
        add(cartesPanel, gbc);                                                          //On ajoute ensuite le panneau interne au panneau central
    }   

    public void updateRiviere(ArrayList<Carte> Riviere) {                               //Méthode permettant de rafraichir le panneau principal selon les cartes de la rivière
        
        removeAll();                                                                    //On supprime les anciens composants 
    
        
        JPanel cartesPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 10, 10));     //On recrée le panneau interne
        cartesPanel.setOpaque(false);
    
        // Parcourir les cartes de la rivière
        for (int i = 0; i < 12; i++) {                                                  //Pour 12 cartes,
            JPanel cartePanel = new JPanel();                                           //On crée un panel
            cartePanel.setPreferredSize(new Dimension(100, 150));                       //Lui donne des dimensions
            cartePanel.setBackground(Color.LIGHT_GRAY);                                 //Fond pour les panels ne contenant pas de cartes
            cartePanel.setBorder(BorderFactory.createLineBorder(Color.BLACK));          //Lui donne des bordures noires
    
            if (i < Riviere.size()) {                                                   //Pour toutes les cartes de la riviere
                      
                Carte carte = Riviere.get(i);                                           //On recupère la carte
                String chemin = carte.getChemin();                                      //Et le chemin d'accès correspondant
                try {
                    ImageIcon icon = new ImageIcon(getClass().getClassLoader().getResource(chemin));            //On récupère l'image grâce à l'adresse relative
                    Image img = icon.getImage().getScaledInstance(100, 150, Image.SCALE_SMOOTH);                //On redimensionne l'image
                    JLabel imageLabel = new JLabel(new ImageIcon(img));                                         //Crée un label conetnant l'image redimensionnée
                    cartePanel.setLayout(new BorderLayout());                                                   //Crée un panel carte
                    cartePanel.add(imageLabel, BorderLayout.CENTER);                                            //Intègre l'image au panel
                } catch (Exception e) {
                    cartePanel.add(new JLabel("Erreur"));                                                       //Si on arrive pas à récupérer les images, on affiche "erreur" dans le panel
                }
            }
    
            cartesPanel.add(cartePanel);                                                                        //On ajoute la nouvelle carte au Panel
        }
    
        // Ajouter le conteneur au panneau principal
        GridBagConstraints gbc = new GridBagConstraints();    //Crée des contraintes
        gbc.gridy = 0;                                        //De position
        gbc.anchor = GridBagConstraints.CENTER;               //Et de centrage
        add(cartesPanel, gbc);                                //Ajoute le panel cartes au panel central selon les contraintes
    
        // Rafraîchir l'affichage   
        revalidate();                                         //Recalcule les composants    
        repaint();                                            //Redessine l'interface
    }
}
