package Project;

import java.awt.*;

public class Project {
    public static void main(String[] args){

        EventQueue.invokeLater(new Runnable() {
            @Override
            public void run() {
                TetrisFrame frame = new TetrisFrame();
            }
        });
    }
}
