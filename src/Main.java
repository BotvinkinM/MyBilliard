import javax.swing.*;
import java.util.ArrayList;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        ArrayList<Ball> balls = new ArrayList<>();
        Field field = new Field(50, 50);
        Ball ball1 = new Ball(250,200,80,10, 2);
        Ball ball2 = new Ball(400,400,80,-2,-2);
        balls.add(ball1);
        balls.add(ball2);

        JFrame frame = new JFrame();
        frame.setSize(1000, 1000);
        MyPanel panel = new MyPanel(balls, field, frame.getSize().width, frame.getSize().height);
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