package fr.iutfbleau.projetIHM2020FI2.ToWork;

public class MainAll {
    
    /** 
     * Méthode principale
     */
    public static void main(String[] args) {
        DongeonCreator dungeon = new DongeonCreator();
        MainFrame frame = new MainFrame(dungeon);
        dungeon.setMainFrame(frame);
        frame.rendreVisible();
        dungeon.updateView();
    }
}
