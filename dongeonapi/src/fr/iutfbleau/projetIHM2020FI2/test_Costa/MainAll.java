package fr.iutfbleau.projetIHM2020FI2.test_Costa;

public class MainAll {
    public static void main(String[] args) {
        DongeonCreator dungeon = new DongeonCreator();
        MainFrame frame = new MainFrame(dungeon);
        frame.setVisible(true);
    }
}
