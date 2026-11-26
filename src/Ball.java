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
        if(vx>0.00001) {
            vx -= 1/(size/2);
        } else if (vx<-0.00001) {
            vx += 1/(size/2);
        }
        if(vy>0.00001) {
            vy -= 1/(size/2);
        } else if (vy<-0.00001) {
            vy += 1/(size/2);
        }


        System.out.println(vx + " " + vy);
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
            System.out.println("BUMMMM");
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
}
