package fr.iutfbleau.projetIHM2020FI2.ToWork;

public class MainAll {
    public static void main(String[] args) {
        DongeonCreator dungeon = new DongeonCreator();
        MainFrame frame = new MainFrame(dungeon);
        dungeon.setMainFrame(frame);
        dungeon.updateView();
        frame.rendreVisible();
    }
}
