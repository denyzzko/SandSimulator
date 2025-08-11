import java.awt.Graphics2D;

import java.awt.Color;

public class Particle {
    GamePanel gameP;

    public int x;
    public int y;
    public double speed;
    boolean alive;

    public Particle(GamePanel gp, int col, int row){
        this.gameP = gp;
        this.x = col * gameP.particleSize;
        this.y = row * gameP.particleSize;
        this.speed = 2.0;
        this.alive = true;
    }

    public void draw(Graphics2D g2D){
        g2D.setPaint(Color.white);
        g2D.fillRect(x, y, gameP.particleSize, gameP.particleSize);
    }

    public void move(){
        /* condition to make sure all particles line up exactly on one line
        if ((y + speed) < (gameP.screenHeight - 25)){
            y += speed;
            speed += 0.1;
        }
        else {
            y = gameP.screenHeight - 25;
        }
        */
        // current particle position in 2d array
        int currentCol = x / gameP.particleSize;
        int currentRow = y / gameP.particleSize;

        if (currentRow >= gameP.screenRowNum - 2){
            alive = false;
            return;
        }

        if (currentRow < gameP.screenRowNum - 2){
            // check if particle is free to move directly one position down
            if (gameP.occupied[currentCol][currentRow + 1] == false){
                gameP.occupied[currentCol][currentRow] = false;
                gameP.occupied[currentCol][currentRow + 1] = true;
                y = (currentRow + 1) * gameP.particleSize;
            }
            else {
                // it was not free
                System.out.println("NOT FREE MOVE RIGHT");
                double randomNumber = Math.random();
                if (randomNumber < 0.5 && gameP.occupied[currentCol + 1][currentRow + 1] == false){
                    // try right
                    gameP.occupied[currentCol][currentRow] = false;
                    gameP.occupied[currentCol + 1][currentRow + 1] = true;
                    x = (currentCol + 1) * gameP.particleSize;
                    y = (currentRow + 1) * gameP.particleSize;
                }
                else if (randomNumber >= 0.5 && gameP.occupied[currentCol - 1][currentRow + 1] == false){
                    // try left
                    gameP.occupied[currentCol][currentRow] = false;
                    gameP.occupied[currentCol - 1][currentRow + 1] = true;
                    x = (currentCol - 1) * gameP.particleSize;
                    y = (currentRow + 1) * gameP.particleSize;
                }
                else{
                    // stay where it was and unalive so its position is no longer being updated
                    alive = false;
                }
                
            }
        }
        
    }
}
