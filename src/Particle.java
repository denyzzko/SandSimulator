import java.awt.Graphics2D;

import java.awt.Color;

public class Particle {
    GamePanel gameP;

    public int x;
    public int y;
    public Color color;
    public double speed;
    boolean alive;

    public Particle(GamePanel gp, int col, int row, Color color){
        this.gameP = gp;
        this.x = col * gameP.particleSize;
        this.y = row * gameP.particleSize;
        this.color = color;
        this.speed = 2.0;
        this.alive = true;
    }

    public void draw(Graphics2D g2D){
        g2D.setPaint(color);
        g2D.fillRect(x, y, gameP.particleSize, gameP.particleSize);
    }

    public void move(){
        // TO-DO: speed logic
        // TO-DO: color (button press c changes color)
        // TO-DO: shape for particles drawing (O draws circle, L draws L-shape, ...)

        // current particle position in 2d array
        int currentCol = x / gameP.particleSize;
        int currentRow = y / gameP.particleSize;

        // stop at bottom and unalive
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
                double randomNumber = Math.random();
                
                if (randomNumber < 0.5){
                    // right
                    if (!tryGoRight()){
                        // left
                        if(!tryGoLeft()){
                            // stay where it was and unalive so its position is no longer being updated
                            alive = false;
                        }
                    }
                }
                else {
                    // left
                    if (!tryGoLeft()){
                        // right
                        if(!tryGoRight()){
                            // stay where it was and unalive so its position is no longer being updated
                            alive = false;
                        }
                    }
                }
            }
        }
        
    }

    public boolean tryGoRight(){
        double randomNumber = Math.random();
        // for more real life like effect (makes send "thicker")
        if (randomNumber <= 0.06) return false;
        
        int currentCol = x / gameP.particleSize;
        int currentRow = y / gameP.particleSize;

        if (currentCol+1 <= gameP.screenColNum-1 && gameP.occupied[currentCol + 1][currentRow + 1] == false){
            gameP.occupied[currentCol][currentRow] = false;
            gameP.occupied[currentCol + 1][currentRow + 1] = true;
            x = (currentCol + 1) * gameP.particleSize;
            y = (currentRow + 1) * gameP.particleSize;
            return true;        
        }
        return false;
    }

    public boolean tryGoLeft(){
        double randomNumber = Math.random();
        // for more real life like effect (makes send "thicker")
        if (randomNumber <= 0.06) return false;

        int currentCol = x / gameP.particleSize;
        int currentRow = y / gameP.particleSize;
        
        if (currentCol-1 >= 0 && gameP.occupied[currentCol - 1][currentRow + 1] == false){
            gameP.occupied[currentCol][currentRow] = false;
            gameP.occupied[currentCol - 1][currentRow + 1] = true;
            x = (currentCol - 1) * gameP.particleSize;
            y = (currentRow + 1) * gameP.particleSize;
            return true;
        }
        return false;
    }
}
