package Interface;
import Controler.*;
import Jeu.*;
import java.awt.*;
import java.util.*;
import javax.swing.*;

public class PanneauMainUtili extends JPanel {                                              //Défini la classe pour le panel des cartes utilisateurs
    
    public PanneauMainUtili(Utilisateur utili) {                                            //Constructeur 
        super(new BorderLayout());                                                          //Crée un panel avec un borderLayout
        setPreferredSize(new Dimension(0, 250));                                            //D'une taille donnée

        JPanel cartesPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 20, 10));         //Panel interne, contenant les cartes, centrées et espacées
        cartesPanel.setOpaque(false);                                                       //Panel transparent

        for (int i = 0; i < 5; i++) {                                                       //Crée 5 panels, avec des dimensions, un fond et des bordures
            JPanel carte = new JPanel();
            carte.setPreferredSize(new Dimension(150, 225));
            carte.setBackground(Color.WHITE);
            carte.setBorder(BorderFactory.createLineBorder(Color.BLACK));
            cartesPanel.add(carte);                                                        //Les ajoute au panel interne
        }

        add(cartesPanel, BorderLayout.CENTER);                                             //Ajoute le panel interne centré

        JButton boutonVoirAcquis = new JButton("Voir acquis");                             //Ajoute le bouton permettant de voir les acquis
        boutonVoirAcquis.addActionListener(e -> new FenetreAcquis(utili.getAcquis(), utili.getNom()));      //Associé à la création d'une fenetre Acquis de l'utilisateur
        add(boutonVoirAcquis, BorderLayout.EAST);                                          //Place le bouton à droite
    }

    public void updateMainUtili(Utilisateur utili, ControlTools Control) {                  //Méthode pour rafraichir le panel
        
        removeAll();                                                                        //on supprime les composants 

        //setBackground(Color.MAGENTA);
        setPreferredSize(new Dimension(0, 250));                                            //On défini sa taille 

        JPanel cartesPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 20, 10));         //On défini un nouveau panel avec un flowLayout
        cartesPanel.setOpaque(false);                                                       //On rend le panel transparent

        ArrayList<Carte> main = utili.getMain();                                            //On récupère la main de l'utilisateur

        for (int i = 0; i < 5; i++) {                                                       //On crée 5 fois
            JPanel cartePanel = new JPanel();                                               //Un panel avec des dimensions, un fond et bordure
            cartePanel.setPreferredSize(new Dimension(150, 225));
            cartePanel.setBackground(Color.WHITE);
            cartePanel.setBorder(BorderFactory.createLineBorder(Color.BLACK));
    
            if (i < main.size()) {                                                          //Si le numéro du panel est inferieur au nombre de carte dans la main
                
                Carte carte = main.get(i);                                                  //Alors on récupère la carte
                String chemin = carte.getChemin();                                          //Et le chemin de l'image
                try {
                    ImageIcon icon = new ImageIcon(getClass().getClassLoader().getResource(chemin));            //On récupère l'image selon son chemin relatif
                    Image img = icon.getImage().getScaledInstance(150, 225, Image.SCALE_SMOOTH);                //Et la redimensionne
                    JLabel imageLabel = new JLabel(new ImageIcon(img));                                         //Puis l'ajoute à un label
                    cartePanel.setLayout(new BorderLayout());                                                   //Crée un panel en border Layout
                    cartePanel.add(imageLabel, BorderLayout.CENTER);                                            //Ajoute l'image dans le layout
                }
                catch (Exception e) {

                    cartePanel.add(new JLabel("Erreur"));                                                       //Si on trouve pas l'image, on met juste une erreur 
                }

    
                //final int index = i; // Nécessaire pour utiliser l'indice dans le MouseListener
                //cartePanel.addMouseListener(new java.awt.event.MouseAdapter() {
                //    @Override
                //    public void mouseClicked(java.awt.event.MouseEvent e) {
                //        Control.CarteCliquee(index); // Appeler la fonction carteCliquee avec l'indice
                //    }
                //});

                cartesPanel.add(cartePanel);            //Ajoute la carte au panel interne
            }

        add(cartesPanel, BorderLayout.CENTER);          //Ajoute le panel interne au panel de la MainUtili

        JButton boutonVoirAcquis = new JButton("Voir acquis");          //Ajoute le bouton VoirAcquis
        boutonVoirAcquis.addActionListener(e -> {
            FenetreAcquis fenetre = new FenetreAcquis(utili.getAcquis(), utili.getNom()); //Associé à l'ouverture d'une fenetre Acquis
            fenetre.setVisible(true);
        });        add(boutonVoirAcquis, BorderLayout.EAST);                              //Placé à droite

        // Rafraîchir l'affichage
        revalidate();
        repaint();
    }
}
}
