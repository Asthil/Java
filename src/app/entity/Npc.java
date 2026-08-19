package app.entity;

import java.util.Scanner;


public class Npc {

    @SuppressWarnings("FieldMayBeFinal")
    private Scanner scanner = new Scanner(System.in);

    public void Dialogue() {
        System.out.println("John : Bonsoir inconnu qui est tu ?");
        System.out.println("Votre nom : ");
        String name = scanner.nextLine();
        System.out.println("John : Bienvenue dans ma maison " + name);
        System.out.println("John : J'attendais ton arriver " + name);
        System.out.println("John : Au sud ce trouve un dangereux donjon que nul n'a réussi à vaincre je suis sur que tu sera la personne qui y arrivera");
        System.out.println("John : Attends j'ai une chose à te passer en dehors de ma maison");
        System.out.println("John : Tient tu en aura bien besoin.");

        System.out.println("System : Vous avez obtenu une épée et une clé appuyer sur e pour ouvrir votre inventaire");
    }
}
