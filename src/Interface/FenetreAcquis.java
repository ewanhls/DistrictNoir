package Interface;
import java.awt.*;
import javax.swing.*;

//Toute la partie interface a été grandement aidée par l'IA, principalement Copilot

public class FenetreAcquis extends JFrame {                             //Classe de la fenetre des cartes acquises 
    
    public FenetreAcquis(int Acquis[][], String Nom) {                  //Constructeur de classe, prenant comme argument la matrice des acquis et le nom de l'utilisateur
        super(Nom);                                                     //Appelle le constructeur mère avec le nom
        setDefaultCloseOperation(DISPOSE_ON_CLOSE);                     //Fenetre se fermant par la croix 
        setSize(1000, 800);                                             //Donne la taille de la fenetre
        setLayout(new BorderLayout());                                  //Le type de layout est un border layout

        JPanel panelPrincipal = new JPanel(new BorderLayout());         //Crée le panel principal, en borderlayout
        JPanel grille = new JPanel(new GridBagLayout());                //Crée le panel de grille, en gridbag
        grille.setBackground(Color.LIGHT_GRAY);                         //Défni le fond
        panelPrincipal.add(grille, BorderLayout.CENTER);                //Ajoute la grille dans le panel principal, centré

        GridBagConstraints gbc = new GridBagConstraints();              //Crée les contraintes pour le GridBag
        gbc.insets = new Insets(5, 5, 5, 5);                            //Défini les contraites de positionnement
        gbc.gridy = 0;                                                  //Avec un positionnelent en premiere ligne


        for (int i = 0; i < 4; i++) {                                                                   //Pour quatre case
            gbc.gridx = i;                                                                              //Défini le positionnement en colonne
            String Path = "Assets/ImagesCartes/Soutien" + String.valueOf(i + 5) + ".jpg";               //Récupère le path de l'image
            ImageIcon originalIcon = new ImageIcon(getClass().getClassLoader().getResource(Path));      //Récupère la carte selon le relative path

            
            int targetWidth = (int) (100 );                     // Défini la largeur
            int targetHeight = (int) (150);                     // Défini la hauteur
            int originalWidth = originalIcon.getIconWidth();    //Récupère la largeur de l'image
            int originalHeight = originalIcon.getIconHeight();  //Et sa hauteur

            // Permet de calculer les dimensions proportionnelles selon le ratio de base de l'image
            if (originalWidth > originalHeight) {                                                       
                targetHeight = (int) ((double) originalHeight / originalWidth * targetWidth);
            } else {
                targetWidth = (int) ((double) originalWidth / originalHeight * targetHeight);
            }

            // Redimensionne l'image
            Image scaledImage = originalIcon.getImage().getScaledInstance(targetWidth, targetHeight, Image.SCALE_SMOOTH);
            ImageIcon scaledIcon = new ImageIcon(scaledImage);   //Et crée une image icon 

            int value = Acquis[0][i];                                           //Récupère la valeur du nombre de carte
            grille.add(creerCase(scaledIcon, String.valueOf(value)), gbc);      //Ajoute à la grille une nouvelle case, avec l'image et la valeur
        }

        for (int row = 1; row <= 3; row++) {                                    //Fait la meme chose pour les trois autres lignes, mais avec que trois colonnes
            gbc.gridy = row;                                                    //Défini la position dans la grille selon le numéro de ligne
            for (int col = 0; col < 3; col++) {                                 //Pour les trois colonnes

            
                String Path = new String();                                     //Crée le chemin

                switch (row) {                                                  //Et le change selon la ligne
                    case 1:
                        Path = "Assets/ImagesCartes/Alliance" + String.valueOf(col + 2) + ".jpg";
                        break;
                    case 2:
                        Path = "Assets/ImagesCartes/Trahison" + String.valueOf(col + 1) + ".jpg";
                        break;
                    case 3:
                        Path = "Assets/ImagesCartes/Ville" + String.valueOf(col + 1) + ".jpg";
                        break;
                }

                // Charger l'image avec le relative path
                ImageIcon originalIcon = new ImageIcon(getClass().getClassLoader().getResource(Path));

                
                int targetWidth = (int) (100 );                     //Largeur cible
                int targetHeight = (int) (150);                     //Hauteur cible
                int originalWidth = originalIcon.getIconWidth();    //Récupère la largeur initiale
                int originalHeight = originalIcon.getIconHeight();  //Et sa hauteur

                // De même, on recalcule la taille 
                if (originalWidth > originalHeight) {
                    targetHeight = (int) ((double) originalHeight / originalWidth * targetWidth);
                } else {
                    targetWidth = (int) ((double) originalWidth / originalHeight * targetHeight);
                }

                // Puis on redimensionne l'image
                Image scaledImage = originalIcon.getImage().getScaledInstance(targetWidth, targetHeight, Image.SCALE_SMOOTH);
                ImageIcon scaledIcon = new ImageIcon(scaledImage);

                //Et on pose la carte dans la grille
                gbc.gridx = col;
                int value = Acquis[row][col];
                grille.add(creerCase(scaledIcon, String.valueOf(value)), gbc);
            }
        }

        add(panelPrincipal, BorderLayout.CENTER);
    }

    private JPanel creerCase(ImageIcon icon, String valeur) {                           //Méthode pour créer une case, avec une image et une valeur
        JPanel caseContainer = new JPanel(new FlowLayout(FlowLayout.LEFT, 5, 5));       //Conteneur en FLowLayout, 
        caseContainer.setOpaque(false);                                                 //Transparent

        JLabel caseLabel = new JLabel(icon);                                                  // Crée un nouveau JLabel pour contenir l'image
        caseLabel.setPreferredSize(new Dimension(icon.getIconWidth(), icon.getIconHeight())); // Ajuster à la taille de l'image
        JLabel valeurLabel = new JLabel(valeur);                                              // Et un label contenant la valeur
        valeurLabel.setFont(new Font("Arial", Font.PLAIN, 14));                               // Détermine la police

        caseContainer.add(caseLabel);                                                         //Ajoute l'image
        caseContainer.add(valeurLabel);                                                       //Et la valeur au conteneur
        return caseContainer;                                                                 //Et le retourne
    }
}
