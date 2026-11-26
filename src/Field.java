import java.awt.*;

public class Field {
    int x;
    int y;
    double width;
    double height;

    public Field() {
    }

    public Field(int x, int y) {
        this.x = x;
        this.y = y;
    }

    void paint(Graphics g, int frameWidth, int frameHeight) {
        this.width = frameWidth - 100;
        this.height = frameHeight - 100;
        g.drawRect(x,y, (int) width,(int) height);
    }
}
