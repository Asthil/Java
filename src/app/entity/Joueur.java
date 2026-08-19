package app.entity;

public class Joueur {

    private int xa;
    private int ya;

    public Joueur(int x, int y) {
        this.xa = x;
        this.ya = y;

    }

    public void deplacement(int dx, int dy, String[][] grille) {
        int newPosX = xa + dx;
        int newPosY = ya + dy; 

        if(newPosX < 0 || newPosX >= grille[0].length || newPosY < 0 || newPosY >= grille.length)
            return;

        if(grille[newPosY][newPosX].equals("/"))
            return;

        grille[ya][xa] = "-";
        xa = newPosX;
        ya = newPosY;
        grille[ya][xa] = "X";
    }

    public void positionnementAbsolu(int x, int y, String[][] grille) {
        System.out.println("test");
        ya = 1;
        xa = 2;
        grille[x][y] = "X";
    }

    public int getX() { return xa; }
    public int getY() { return ya; }

}
