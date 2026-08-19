package app.map;

public class Map {
    public Map(String[][] grille) {
        for(int i = 0 ; i < 10 ; i++) {
            for(int j = 0 ; j < 10 ; j++) {
                if(j > 0 && j < 9 && i > 0 && i < 9) 
                    grille[i][j] = "-";
                else
                    grille[i][j] = "/";
            }
        }
    }
    public void AffichageMap(String[][] grille) {
        for(int i = 0 ; i < 10 ; i++) {
            for(int j = 0 ; j < 10 ; j++) {
                System.out.print(grille[i][j]);
            }
            System.out.println();
        }  
    }

    public void Maison(String[][] grille, int y, int x) {
        // On initialise la maison
        grille[y][x] = "M";
    }

    public void NPC(String[][] grille, int y, int x) {
        grille[y][x] = "P";
    }

    public void Donjon(String[][] grille, int y, int x) {
        grille[y][x] = "D";
    }

}
