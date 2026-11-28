package Project;

import javax.swing.*;

public class TetrisFrame extends JFrame {

    public static final int HEIGHT = 668;
    public static final int WIDTH = 300;

    TetrisPanel panel = new TetrisPanel();

    TetrisFrame(){

        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setSize(WIDTH,HEIGHT);
        setResizable(false);
        add(panel);
        setVisible(true);
    }

}
