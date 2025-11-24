package Interface;
import Jeu.*;
import java.awt.*;
import java.util.*;
import javax.swing.*;

public class PanneauMainIA extends JPanel {                                     //Classe pour le panneau de mainIA

    public PanneauMainIA(IA ia) {                                                   //Constructeur
        super(new BorderLayout());                                                  //Crée un nouveau borderlayout
        setPreferredSize(new Dimension(0, 250));                                    //Avec des dimensions définies

        JPanel cartesPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 20, 10)); //Sous panneau avec un flowLayout pour les cartes, centré et espacé
        cartesPanel.setOpaque(false);                                               //Transparent

        for (int i = 0; i < 5; i++) {                                               //Pour 5 cartes
            JPanel carte = new JPanel();                                            //on crée un panel 
            carte.setPreferredSize(new Dimension(150, 225));                        //Avec des dimensions, un fond et des bordures
            carte.setBackground(Color.WHITE);
            carte.setBorder(BorderFactory.createLineBorder(Color.BLACK));       
            cartesPanel.add(carte);                                                 //Puis on l'ajoute au sous panneau
        }

        add(cartesPanel, BorderLayout.CENTER);                                      //Et on ajoute le sous-panneau

        JButton boutonVoirAcquis = new JButton("Voir acquis");                      //Crée un bouton VoirAcquis
        boutonVoirAcquis.addActionListener(e -> new FenetreAcquis(ia.getAcquis(), ia.getNom()));    //Créant une nouvelle fenetre des acquis IA lorsque cliqué
        add(boutonVoirAcquis, BorderLayout.EAST);                                   //Et positionné à droite
    }

    public void updateMainIA(IA ia) {                                               //Méthode pour mettre à jour le panneau avec la main de l'IA

        removeAll();                                                                //Retire tous les éléments
    
        JPanel cartesPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 20, 10)); //Recrée le sous panel
        cartesPanel.setOpaque(false);

        ArrayList<Carte> main = ia.getMain();                                       //Récupère la main du joueur
        for (Carte carte : main) {                                                  //Pour chaque carte dans la main de l'ia
            String Path = "Assets/ImagesCartes/Dos.jpg";                            //On prend le chamin relatif
            JPanel cartePanel = new JPanel();                                       //Crée un panel pour la carte, avec des dimensions, un fond et des bordures
            cartePanel.setPreferredSize(new Dimension(150, 225));
            cartePanel.setBackground(Color.WHITE);
            cartePanel.setBorder(BorderFactory.createLineBorder(Color.BLACK));

            try {                                                       
                ImageIcon icon = new ImageIcon(getClass().getClassLoader().getResource(Path));      //Essaie de récupérer l'image
                Image img = icon.getImage().getScaledInstance(150, 225, Image.SCALE_SMOOTH);        //Et la redimenssionne 
                JLabel label = new JLabel(new ImageIcon(img));                                      //Puis l'ajoute à un label
                cartePanel.setLayout(new BorderLayout());                                           //Défini le layout
                cartePanel.add(label, BorderLayout.CENTER);                                         //Ajoute l'image
            } catch (Exception e) { 
                cartePanel.add(new JLabel("Erreur"));                                               //Si il a une erreur avec le chargement de l'image, met juste une erreur
            }

            cartesPanel.add(cartePanel);                                                            //Ajoute le la carte au sous panel
        }

        add(cartesPanel, BorderLayout.CENTER);                                                      //Ajoute le sous panel à la fenetre

        JButton boutonVoirAcquis = new JButton("Voir acquis");                                      //Ajoute le bouton voir acquis, lié à l'ouverture d'une fentre acquis d'IA
        boutonVoirAcquis.addActionListener(e -> {   
            FenetreAcquis fenetre = new FenetreAcquis(ia.getAcquis(), ia.getNom());
            fenetre.setVisible(true);
        });        add(boutonVoirAcquis, BorderLayout.EAST);

        revalidate();
        repaint();
    }
}
