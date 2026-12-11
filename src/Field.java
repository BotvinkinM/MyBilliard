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
        this.width = frameWidth - 150;
        this.height = frameHeight - 150;
        g.drawRect(x,y, (int) width,(int) height);
    }
}
