import java.awt.*;

public class Ball {
    double x;
    double y; // координаты центра
    double size; // диаметр
    double vx;
    double vy;
    double mass;
    double omega;
    double inertia;

    public Ball(int x, int y, int size, double vx, double vy, double omega) {
        this.x = x;
        this.y = y;
        this.size = size;
        this.vx = vx;
        this.vy = vy;
        this.mass=4.0/3.0*3.14*(size/2)*(size/2);
        this.omega=omega;
        double r = size / 2.0;
        this.inertia = 0.4 * this.mass * r * r;
    }

    static final double MU_COLLISION = 0.06;

    void paint(Graphics g) {
        g.drawOval((int) (x-size/2), (int) (y-size/2), (int)size, (int)size);
    }

    void update() {
        double dt = 0.5;
        x+=vx*dt;
        y+=vy*dt;

        if ((vx * vx + vy * vy) > 0.01) {
            double v = Math.sqrt(vx*vx+vy*vy);
            double vNew = v - 2/size;
            vx*=vNew/v;
            vy*=vNew/v;
        } else {
            vx=0;
            vy=0;
        }

        double spinDrag = 0.02 * dt;
        if (Math.abs(omega) > spinDrag) {
            omega -= Math.signum(omega) * spinDrag;
        } else {
            omega = 0;
        }
    }

    void hit(Ball ball) {
        double dx = ball.x - this.x;
        double dy = ball.y - this.y;
        double distance = Math.hypot(dx, dy);
        double r1 = this.size / 2.0;
        double r2 = ball.size / 2.0;

        if (distance == 0 || distance > r1 + r2) {
            return;
        }

        double nx = dx / distance;
        double ny = dy / distance;
        double tx = -ny;
        double ty = nx;

        if ((int) (dx * dx + dy * dy) <= (int) ((r1 + r2) * (r1 + r2))) {
            double v1n = this.vx * nx + this.vy * ny;
            double v1t = this.vx * tx + this.vy * ty;
            double v2n = ball.vx * nx + ball.vy * ny;
            double v2t = ball.vx * tx + ball.vy * ty;

            if (v1n < v2n) {
                return;
            }

            double invM1 = 1.0 / this.mass;
            double invM2 = 1.0 / ball.mass;
            double invI1 = 1.0 / this.inertia;
            double invI2 = 1.0 / ball.inertia;

            double jn = 2.0 * (v1n - v2n) / (invM1 + invM2);

            double newV1n = v1n - jn * invM1;
            double newV2n = v2n + jn * invM2;

            double vRelT = (v1t + this.omega * r1) - (v2t - ball.omega * r2);

            double effMassT = invM1 + invM2 + r1 * r1 * invI1 + r2 * r2 * invI2;
            double jt = -vRelT / effMassT;

            double maxJt = MU_COLLISION * jn;
            if (jt > maxJt) jt = maxJt;
            if (jt < -maxJt) jt = -maxJt;

            double newV1t = v1t + jt * invM1;
            double newV2t = v2t - jt * invM2;

            this.omega += jt * r1 * invI1;
            ball.omega += jt * r2 * invI2;

            this.vx = newV1n * nx + newV1t * tx;
            this.vy = newV1n * ny + newV1t * ty;
            ball.vx = newV2n * nx + newV2t * tx;
            ball.vy = newV2n * ny + newV2t * ty;

            if (r1 + r2 > distance) {
                double overlap = r1 + r2 - distance;
                double totalMass = this.mass + ball.mass;
                this.x -= nx * overlap * (ball.mass / totalMass);
                this.y -= ny * overlap * (ball.mass / totalMass);
                ball.x += nx * overlap * (this.mass / totalMass);
                ball.y += ny * overlap * (this.mass / totalMass);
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
            this.omega=0;
        }
    }
}
