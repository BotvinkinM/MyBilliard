import javax.swing.*;
import java.util.ArrayList;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        ArrayList<Ball> balls = new ArrayList<>();
        Field field = new Field(50, 50);
        Ball ball1 = new Ball(480,460,40,0, -8);
        Ball ball2 = new Ball(300,300,40,-2,-2);
        Ball ball3 = new Ball(300, 675, 40, -5, -7);
        balls.add(ball1);
        balls.add(ball2);
        balls.add(ball3);

        ArrayList<Pocket> pockets = new ArrayList<Pocket>();
        for (int i=0; i < 6; i++) {
            Pocket pocket = new Pocket(0,0,80);
            pockets.add(pocket);
        }

        JFrame frame = new JFrame();
        frame.setSize(1000, 800);
        MyPanel panel = new MyPanel(balls, field, frame.getSize().width, frame.getSize().height, pockets);
        frame.add(panel);
        frame.setVisible(true);
        frame.setDefaultCloseOperation(WindowConstants.EXIT_ON_CLOSE);

        while (true) {
            panel.frameWidth = frame.getSize().width;
            panel.frameHeight = frame.getSize().height;
            frame.repaint();
        }
    }
}