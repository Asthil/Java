package app.location;

public class Maison {


    public Maison(String[][] grille) {
        
        for(int i = 0 ; i < 5 ; i++) {
            for(int j = 0 ; j < 5 ; j++) {
                if(j > 0 && j < 4 && i > 0 && i < 4)
                    grille[i][j] = "-";
                else
                    grille[i][j] = "/";
            }
        }
    }
    public void AffichageMaison(String[][] grille) {
        for(int i = 0 ; i < 5 ; i++) {
            for(int j = 0 ; j < 5 ; j++) {
                System.out.print(grille[i][j]);
            }
            System.out.println();
        }

    }
    
}
