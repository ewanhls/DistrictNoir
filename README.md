## Table of Contents
1. [General Info](#general-info)
2. [Technologies](#technologies)
3. [Installation](#installation)
***
### General Info
***
Version Java du jeu de carte District Noir. Ce jeu se joue en 1vs1. 
Vous êtes des parrains de la mafia. Vous vous battez pour prendre le contrôle de la pègre.
Amassez des soutiens, alliances et quartier, tout en vous méfiant des trahison.
Le jeu se déroule en 4 manches. Le joueur commencant est déterminé à chaque tour au hasard. 
Chaque joueur pioche 5 cartes. Puis chacun votre tour, vous allez poser une carte dans la rivière. Lorsque vous le souhaitez, et seulement 1 fois par manche, vous pouvez ramasser les 5 dernières cartes posées dans la rivière, ce sont alors vos cartes acquises. Lorque les joueurs ont posé toutes leur cartes et ramassé une fois, alors la manche suivante commence.
Le jeu se termine au bout de 4 manches.
Comptage des points: Vous regardez vos cartes acquises. Pour chaque type de soutien, le nombre de carte obtenu par chaque joueur est comparé. Celui qui en a le plus obtient les points correspondants. En cas d'égalité, aucun point n'est attribué. Aussi, si le joueur possède toutes les cartes alliances (série), il obtient 5 points supplémentaires, cumulable selon le nombre de série. Les cartes alliances et trahison ajoute ou diminue les scores selon le nombre indiqué.
Si un des joueurs possède toutes les cartes quartiers, alors il gagne la partie. Sinon, le joueur possèdant le plus de points gagne.
Pour plus d'information, vous pouvez vous référer à ce document:
https://cdn.1j1ju.com/medias/2d/85/fb-district-noir-regle.pdf
***
Projet encore en développement.
Animations, sons et multijoueur seront implémentés prochainement.
## Technologies
***
Le jeu demande plusieurs librairies:
* [util]
* [awt]
* [swing]
## Installation
***
Dezippez le dossier. 
***
Pour lancer sous Linux, vous pouvez lancer le .jar depuis le terminal, ou double-cliquer sur DistrictNoir.sh
Pour lancer sous Windows, vous pouvez lancer le .jar depuis le terminal, ou double-cliquer sur le run.bat       
***
ATTENTION:
Si lancé depuis le terminal, le programme peut être stoppé par ctrl+c. Cependant, si il est lancé depuis le .sh ou le .bat, il est impossible de le fermer sans passer par le gestionnaire des tâches.
