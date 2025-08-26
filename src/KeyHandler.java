import java.awt.event.KeyEvent;
import java.awt.event.KeyListener;

public class KeyHandler implements KeyListener {

    public boolean keyPressed;
    public char lastKey;

    @Override
    public void keyTyped(KeyEvent e) {
        
        char key = e.getKeyChar();

        if (key == 'c'){
            lastKey = key;
            keyPressed = true;
        }
    }

    @Override
    public void keyPressed(KeyEvent e) {
        // not used
    }

    @Override
    public void keyReleased(KeyEvent e) {
        // not used
    }
   
}
