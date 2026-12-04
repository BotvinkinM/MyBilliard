import java.awt.*;

public class Pocket {
    double x;
    double y;
    double size; // диаметр

    public Pocket(double x, double y, double size) {
        this.x = x;
        this.y = y;
        this.size = size;
    }

    public void paint(Graphics g) {
        g.drawOval((int) (x-size/2), (int) (y-size/2), (int) size,(int) size);
    }
}
