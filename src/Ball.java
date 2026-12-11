import java.awt.*;

public class Ball {
    double x;
    double y; // координаты центра
    double size; // диаметр
    double vx;
    double vy;
    double mass;

    public Ball(int x, int y, int size, double vx, double vy) {
        this.x = x;
        this.y = y;
        this.size = size;
        this.vx = vx;
        this.vy = vy;
        this.mass=4/3*3.14*(size/2)*(size/2);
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
        double dx = ball.x - this.x;
        double dy = ball.y - this.y;
        double distance = Math.hypot(dx, dy);
        double nx = dx/distance;
        double ny = dy/distance;
        double tx = -ny;
        double ty = nx;
        if(distance==0 || distance > this.size/2+ball.size/2) {
            return;
        }
        if ((int)(dx*dx+dy*dy)<=(int)((this.size/2+ball.size/2)*(this.size/2+ball.size/2))) {
            double v1n=this.vx*nx+this.vy*ny;
            double v1t=this.vx*tx+this.vy*ty;
            double v2n=ball.vx*nx+ball.vy*ny;
            double v2t=ball.vx*tx+ball.vy*ty;
            if (v1n<v2n) {
                return;
            }
            double v = this.mass + ball.mass;
            double newV1n = ((this.mass-ball.mass)*v1n + 2*ball.mass*v2n)/(this.mass+ball.mass);
            double newV2n = ((ball.mass-this.mass)*v2n + 2*this.mass*v1n)/(this.mass+ball.mass);
            this.vx=newV1n*nx+v1t*tx;
            this.vy=newV1n*ny+v1t*ty;
            ball.vx=newV2n*nx+v2t*tx;
            ball.vy=newV2n*ny+v2t*ty;
            if((this.size/2+ball.size/2)>distance) {
                this.x-=nx*(this.size/2+ball.size/2-distance)*(ball.mass/(this.mass+ball.mass));
                this.y-=ny*(this.size/2+ball.size/2-distance)*(ball.mass/(this.mass+ball.mass));
                ball.x+=nx*(this.size/2+ball.size/2-distance)*(this.mass/(this.mass+ball.mass));
                ball.y+=ny*(this.size/2+ball.size/2-distance)*(this.mass/(this.mass+ball.mass));
            }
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
            this.x=-1000;
            this.y=-1000;
            this.size=0;
            this.vx=0;
            this.vy=0;
        }
    }
}
