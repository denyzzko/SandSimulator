import java.awt.Graphics2D;

import java.awt.Color;

public class Particle {
    GamePanel gameP;

    public int x;
    public int y;
    public double speed;

    public Particle(GamePanel gp, int x, int y){
        this.gameP = gp;
        this.x = x;
        this.y = y;
        this.speed = 2.0;
    }

    public void draw(Graphics2D g2D){
        g2D.setPaint(Color.white);
        g2D.fillRect(x, y, gameP.particleSize, gameP.particleSize);
    }

    public void move(){
        // condition to make sure all particles line up exactly on one line
        if ((y + speed) < (gameP.screenHeight - 25)){
            y += speed;
            speed += 0.1;
        }
        else {
            y = gameP.screenHeight - 25;
        }
    }
}
