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
    KeyHandler keyHandler = new KeyHandler();

    boolean[][] occupied = new boolean[screenColNum][screenRowNum];
    List<Particle> allParticles = new ArrayList<Particle>();

    Color currentColor = Color.WHITE;

    public GamePanel(){
        this.setPreferredSize(new Dimension(screenWidth, screenHeight));
        this.setBackground(Color.black);
        this.setDoubleBuffered(true);

        this.addMouseListener(mouseHandler);
        this.addMouseMotionListener(mouseHandler);
        this.addKeyListener(keyHandler);
        this.setFocusable(true);
        this.requestFocusInWindow();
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
        final int PARTICLE_CREATE_SPEED = 7;
        int slowDowner = 0;

        while (gameThread != null){
            
            double nextDrawTime = System.nanoTime() + drawInterval;

            // update position
            update();
            // draw to the screen
            repaint();

            slowDowner++;

            if (keyHandler.keyPressed == true && keyHandler.lastKey == 'c'){
                if (currentColor == Color.WHITE){
                    System.out.println("Color: RED");
                    currentColor = Color.RED;
                }
                else if (currentColor == Color.RED){
                    System.out.println("Color: GREEN");
                    currentColor = Color.GREEN;
                }
                else if (currentColor == Color.GREEN){
                    System.out.println("Color: BLUE");
                    currentColor = Color.CYAN;
                }
                else if (currentColor == Color.CYAN){
                    System.out.println("Color: WHITE");
                    currentColor = Color.WHITE;
                }
                keyHandler.keyPressed = false;
            }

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
        Particle particle = new Particle(this, col, row, currentColor);
        allParticles.add(particle);
        occupied[col][row] = true;
    }
}
