import javax.swing.*;
import java.awt.Graphics;
import java.util.ArrayList;

public class stage {
    private int height;
    private int width;
    private boolean isDisplayed;

    private Jframe frame;
    private ArrayList<platform> platforms;

    /** */
    public stage(int width, int height) {
        this.width = width;
        this.height = height;
        this.isDisplayed = false;

        frame = new JFrame("Fighting Game");
        frame.setSize(width, height);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setResizable(false);

        platforms = new ArrayList<>();
    }

    public void show() {
        frame.setVisible(true);
        isDisplayed = true;
    }
    
    public void hide() {
        frame.setVisible(false);
        isDisplayed = false;
    }

}
