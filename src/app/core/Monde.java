package app.core;

import app.entity.Joueur;
import app.entity.Npc;
import app.fonctionnalite.Inventory;
import app.fonctionnalite.Item;
import app.location.Maison;
import app.location.Donjon;
import app.map.Map;

import java.util.Scanner;


public class Monde {

    private String[][] grilleMap;
    private String[][] grilleMaison;
    private String[][] grilleDonjon;

    private String deplacement_joueur;

    private int MaisonX = 2;
    private int MaisonY = 2;

    private int NpcX = 2;
    private int NpcY = 3;

    private int DonjonX = 5;
    private int DonjonY = 5;

    private Scanner scanner = new Scanner(System.in);

    private boolean dansLaMaison = false;
    private boolean discussionNPC = false;


    public Monde() {

        grilleMap = new String[10][10];
        grilleMaison = new String[5][5];

        Map map = new Map(grilleMap);
        Maison maison = new Maison(grilleMaison);

        Joueur joueur = new Joueur(1, 1);
        joueur.deplacement(0, 0, grilleMap);


        Inventory inventory = new Inventory();
        Item epee = new Item("Epée", "Arme", 20);
        Item cle = new Item("Clé", "Utilitaire", 0);

        map.Maison(grilleMap, MaisonY, MaisonX);
        map.Donjon(grilleMap, DonjonY, DonjonX);


        map.AffichageMap(grilleMap);

        while (true) {
            deplacement_joueur = scanner.nextLine();

            int dx = 0;
            int dy = 0;

            switch(deplacement_joueur) {
                case "z" -> dy = -1;
                case "s" -> dy = 1;
                case "q" -> dx = -1;
                case "d" -> dx = 1;
                case "e" -> inventory.displayItems();
                    
                
            }   
            if(dansLaMaison) {
                joueur.deplacement(dx, dy, grilleMaison);
            }
            else {
                joueur.deplacement(dx, dy, grilleMap);
            }

            if(joueur.getX() == MaisonX && joueur.getY() == MaisonY && dansLaMaison == false && discussionNPC == false) {

                dansLaMaison = true;

                System.out.println("Vous rentrez dans la maison");
                joueur.positionnementAbsolu(1, 2, grilleMaison);

            }
            if(joueur.getX() == NpcX && joueur.getY() == NpcY && discussionNPC == false) {
                discussionNPC = true;
                dansLaMaison = false;
                Npc npc = new Npc();
                npc.Dialogue();
                inventory.addItem(epee);
                inventory.addItem(cle);
                
            }

            else if(dansLaMaison == false) {
                map.Maison(grilleMap, MaisonY, MaisonX);
                map.NPC(grilleMaison, NpcY, NpcX);
                map.AffichageMap(grilleMap);
            }
            else {
                map.NPC(grilleMaison, NpcY, NpcX);
                maison.AffichageMaison(grilleMaison);
            }

            if(joueur.getX() == DonjonX && joueur.getY() == DonjonY){
                joueur.deplacement(dx, dy, grilleDonjon);
            }

            }
          
    }
}
