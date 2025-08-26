import java.awt.Color;
import java.awt.Dimension;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.util.ArrayList;
import java.util.List;

import javax.swing.JPanel;

public class GamePanel extends JPanel implements Runnable {
    
    final int particleSize = 8;
    final int screenColNum = 128;
    final int screenRowNum = 96;

    final int screenWidth = screenColNum * particleSize;
    final int screenHeight = screenRowNum * particleSize;

    final int fps = 120;

    Thread gameThread;
    MouseHandler mouseHandler = new MouseHandler();

    boolean[][] occupied = new boolean[screenColNum][screenRowNum];
    List<Particle> allParticles = new ArrayList<Particle>();

    public GamePanel(){
        this.setPreferredSize(new Dimension(screenWidth, screenHeight));
        this.setBackground(Color.black);
        this.setDoubleBuffered(true);

        this.addMouseListener(mouseHandler);
        this.addMouseMotionListener(mouseHandler);
        this.setFocusable(true);
    }

    // GAME LOOP

    public void startGameThread(){
        gameThread = new Thread(this);
        gameThread.start();
    }

    @Override
    public void run() {

        double drawInterval = 1000000000/fps;
        
        // slows down particle creation when holding mouse
        final int PARTICLE_CREATE_SPEED = 6;
        int slowDowner = 0;

        while (gameThread != null){
            
            double nextDrawTime = System.nanoTime() + drawInterval;

            // update position
            update();
            // draw to the screen
            repaint();

            slowDowner++;

            if (mouseHandler.mouseClicked == true && slowDowner % PARTICLE_CREATE_SPEED == 0){
                //System.out.println("click X: " + mouseHandler.x + " Y: " + mouseHandler.y);
                createParticle(mouseHandler.x, mouseHandler.y);
                slowDowner = 0;
            }

            try {
                // Sleep for specific interval to ensure correct FPS
                double remainingTime = nextDrawTime - System.nanoTime();
                double remainingTimeMS = remainingTime/1000000;

                if (remainingTimeMS < 0){
                    remainingTimeMS = 0;
                }

                Thread.sleep((long)remainingTimeMS);
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    public void update(){
        for(Particle p: allParticles){
            if (p.alive){
                p.move();
            }
        }
    }
    public void paintComponent(Graphics g){
        super.paintComponent(g);

        Graphics2D g2D = (Graphics2D)g;

        for(Particle p: allParticles){
            p.draw(g2D);
        }   
    }

    public void createParticle(int x, int y) {
        int col = x / particleSize;
        int row = y / particleSize;
        Particle particle = new Particle(this, col, row);
        allParticles.add(particle);
        occupied[col][row] = true;
    }
}
