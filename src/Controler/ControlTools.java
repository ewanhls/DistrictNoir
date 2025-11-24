package Controler;

import java.util.ArrayList;

public class ControlTools {
    


    //Résidus de la version interface 


    private boolean attendreActionCarte = false;
    private ArrayList<Integer> actionsCarte = new ArrayList<>();

    public void demandeCarte() {
        attendreActionCarte = true;
        actionsCarte.clear(); 
    }

    public void CarteCliquee(int index) {
        if (attendreActionCarte) {
            attendreActionCarte = false;

        }
    }

    public boolean enAttente() {
        return attendreActionCarte;
    } 

}
