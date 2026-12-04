import java.awt.*;

public class Ball {
    double x;
    double y; // координаты центра
    double size; // диаметр
    double vx;
    double vy;

    public Ball(int x, int y, int size, double vx, double vy) {
        this.x = x;
        this.y = y;
        this.size = size;
        this.vx = vx;
        this.vy = vy;
    }

    void paint(Graphics g) {
        g.drawOval((int) (x-size/2), (int) (y-size/2), (int)size, (int)size);
    }

    void update() {
        x+=vx;
        y+=vy;

        if ((vx * vx + vy * vy) > 0.01) {
            double v = Math.sqrt(vx*vx+vy*vy);
            double vNew = v - 2/size;
            vx*=vNew/v;
            vy*=vNew/v;
        } else {
            vx=0;
            vy=0;
        }
    }

    void hit(Ball ball) {
        double dx = this.x - ball.x;
        double dy = this.y - ball.y;
        if ((int)(dx*dx+dy*dy)<=(int)((this.size/2+ball.size/2)*(this.size/2+ball.size/2))) {
            this.vx += ball.vx;
            ball.vx = this.vx - ball.vx;
            this.vx = this.vx - ball.vx;
            this.vy += ball.vy;
            ball.vy = this.vy - ball.vy;
            this.vy = this.vy - ball.vy;
        }
    }

    void hitWall(Field field) {
        if(((this.x+size/2)>=(field.width+50)) || ((this.x-size/2)<=50)) {
            vx*=-1;
    }
        if(((this.y+size/2)>=(field.height+50)) || ((this.y-size/2)<=50)) {
            vy*=-1;
        }
    }

    void CheckThePocket(Pocket pocket) {
        if (Math.pow(this.x-pocket.x, 2)+Math.pow(this.y-pocket.y, 2)<Math.pow(pocket.size/2, 2)) {
            this.x=-100;
            this.y=-100;
            this.size=0;
            this.vx=0;
            this.vy=0;
        }
    }
}
