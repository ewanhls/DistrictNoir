package Interface;
import Controler.*;
import Jeu.*;
import java.awt.*;
import java.util.*;
import javax.swing.*;

public class PanneauPiocheEtPiece extends JPanel {                              //Classe pour le panneau de gauche

    public PanneauPiocheEtPiece(ControlTools Control) {                         //Constructeur prenant en argument un ControlTools
        super(new BorderLayout());                                              //On crée un border layout
        //setBackground(Color.BLUE);

        
        JButton boutonRamasserHaut = new JButton("Ramasser");                   //Crée un bouton ramasser
        add(boutonRamasserHaut, BorderLayout.NORTH);                            //Et le place en haut du panel

        
        JPanel carteContainer = new JPanel(new GridBagLayout());                //Crée un conteneur pour la pioche, défini en gridBag
        carteContainer.setOpaque(false);                                        //Le rend transparent

        JPanel cartePanel = new JPanel();                                       //Crée un panel
        cartePanel.setPreferredSize(new Dimension(110, 165));                   //Avec une taille définie
        cartePanel.setBackground(Color.LIGHT_GRAY);                             //Une couleur de background
        cartePanel.setBorder(BorderFactory.createLineBorder(Color.BLACK));      //Et une bordure
        carteContainer.add(cartePanel);                                         //On ajoute le panel de carteau conteneur

        add(carteContainer, BorderLayout.CENTER);                               //Puis le conteneur dans le panel

        
        JButton boutonRamasserBas = new JButton("Ramasser");                    //Crée un bouton ramasser
        //boutonRamasserBas.addActionListener(e -> Control.RamasseCliquee(1));  //Avec le clic associé à une fonction 
        add(boutonRamasserBas, BorderLayout.SOUTH);                             //L'ajoute en bas du panel
    }

    public void updatePiocheEtPiece(ArrayList<Carte> Pioche, Boolean RecupUtili , Boolean RecupIA, ControlTools Control) {               //Fonction permettant de mettre à jour le panneau, selon état de la pioche, des ramassages des joueurs
        
        removeAll();                                                    //On supprime tout les composants 
        
        
        if (RecupIA){                                                //Si l'ia peut ramasser
        JButton boutonRamasserHaut = new JButton("Ramasser");        //Crée le bouton ramasser 
        add(boutonRamasserHaut, BorderLayout.NORTH);                 //L'ajoute en haut du panel
        }
        else{                                                       //Sinon
            JButton boutonRamasserHaut = new JButton("Ramassé !");  //Crée un bouton ramassé
            add(boutonRamasserHaut, BorderLayout.NORTH);            //Et l'ajoute en haut 
        }


        if (Pioche.size() != 0) {                                                   //Si la pioche n'est vide
            
            JPanel carteContainer = new JPanel(new GridBagLayout());                //Recrée le conteneur
            carteContainer.setOpaque(false);
        
            JPanel cartePanel = new JPanel();                                       //Et le panel de carte
            cartePanel.setPreferredSize(new Dimension(110, 165));
            cartePanel.setBackground(Color.LIGHT_GRAY);
            cartePanel.setBorder(BorderFactory.createLineBorder(Color.BLACK));
        
            
            String Path = "Assets/ImagesCartes/Dos.jpg";                                                    //Chemin d'accès relatif de l'image
            ImageIcon dosImage = new ImageIcon(getClass().getClassLoader().getResource(Path));              //Récupère l'image selon ce chemin
            Image img = dosImage.getImage().getScaledInstance(110, 165, Image.SCALE_SMOOTH);                // Redimensionne l'image
            JLabel imageLabel = new JLabel(new ImageIcon(img));                                             //Crée un label contenant la carte
        
            cartePanel.setLayout(new BorderLayout());                                                       //On crée un panel
            cartePanel.add(imageLabel, BorderLayout.CENTER);                                                //Dans lequel on met l'image
        
            carteContainer.add(cartePanel);                                                                 //Que l'on ajoute ensuite au conteneur
            add(carteContainer, BorderLayout.CENTER);                                                       //Que l'on ajoute dans le panel, au centre
        }

        else{                                                                                               //Si la pioche est vide, on ne met pas d'image et on le set comme transparent, la pioche apparait comme vide
            
        JPanel carteContainer = new JPanel(new GridBagLayout());
        carteContainer.setOpaque(false);

        JPanel cartePanel = new JPanel();
        cartePanel.setPreferredSize(new Dimension(110, 165));
        //cartePanel.setBackground(Color.RED);
        cartePanel.setBorder(BorderFactory.createLineBorder(Color.BLACK));
        carteContainer.add(cartePanel);

        add(carteContainer, BorderLayout.CENTER);
        }

        
        if (RecupUtili){                                                                    //Si l'utilisateur peut ramasser
            JButton boutonRamasserBas = new JButton("Ramasser");                            //On crée un bouton ramasser
            //boutonRamasserBas.addActionListener(e -> Control.RamasseCliquee(1));
            add(boutonRamasserBas, BorderLayout.SOUTH);                                     //Et le place en bas du panel
        }
        else{
            JButton boutonRamasserBas = new JButton("Ramassé!");                            //Sinon le bouton affiche ramassé
            add(boutonRamasserBas, BorderLayout.SOUTH);
        }

        revalidate();                                                                       //On recalcule les composants
        repaint();                                                                          //On redessine
    }

    }

