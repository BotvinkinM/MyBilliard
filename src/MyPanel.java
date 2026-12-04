import javax.swing.*;
import java.awt.*;
import java.util.ArrayList;

public class MyPanel extends JPanel {
    ArrayList<Ball> balls = new ArrayList<>();
    Field field = new Field();
    int frameWidth;
    int frameHeight;
    ArrayList<Pocket> pockets = new ArrayList<>();

    public MyPanel(ArrayList<Ball> balls, Field field, int frameWidth, int frameHeight, ArrayList<Pocket> pockets) {
        this.balls = balls;
        this.field=field;
        this.frameWidth = frameWidth;
        this.frameHeight = frameHeight;
        this.pockets = pockets;
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);

        field.paint(g, frameWidth, frameHeight);

        for (int i = 0; i<balls.size(); i++) {
            balls.get(i).paint(g);
        }
        for(Ball ball : balls) {
            ball.update();
        }
        for (int i=0; i<balls.size(); i++) {
            for (int j=0; j<i; j++) {
                balls.get(i).hit(balls.get(j));
            }
            balls.get(i).hitWall(field);
        }

        pockets.get(0).x=field.x-pockets.get(0).size/2;
        pockets.get(0).y=field.y-pockets.get(0).size/2;
        pockets.get(1).x=field.x+field.width/2-pockets.get(1).size/2;
        pockets.get(1).y=field.y-pockets.get(1).size/2;
        pockets.get(2).x=field.x+field.width-pockets.get(2).size/2;
        pockets.get(2).y=field.y-pockets.get(2).size/2;
        pockets.get(3).x=field.x+field.width-pockets.get(2).size/2;
        pockets.get(3).y=field.y+field.height-pockets.get(2).size/2;
        pockets.get(4).x=field.x+field.width/2-pockets.get(2).size/2;
        pockets.get(4).y=field.y+field.height-pockets.get(2).size/2;
        pockets.get(5).x=field.x-pockets.get(2).size/2;
        pockets.get(5).y=field.y+field.height-pockets.get(2).size/2;

        for (Pocket pocket : pockets) {
            pocket.paint(g);
        }
    }
}
