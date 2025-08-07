import java.awt.event.MouseEvent;
import java.awt.event.MouseListener;
import java.awt.event.MouseMotionListener;

public class MouseHandler implements MouseListener, MouseMotionListener {

    public boolean mouseClicked;
    public int x;
    public int y;

    @Override
    public void mousePressed(MouseEvent e) {
        
        int code = e.getButton();

        if (code == MouseEvent.BUTTON1){
            mouseClicked = true;
            x = e.getX();
            y = e.getY();
        }
    }

    @Override
    public void mouseDragged(MouseEvent e) { 
        if (mouseClicked){
            x = e.getX();
            y = e.getY();
        }
    }

    @Override
    public void mouseReleased(MouseEvent e) {
        
        int code = e.getButton();

        if (code == MouseEvent.BUTTON1){
            mouseClicked = false;
        }
    }

    @Override
    public void mouseClicked(MouseEvent e) {
        // not used
    }

    @Override
    public void mouseEntered(MouseEvent e) {
        // not used
    }

    @Override
    public void mouseExited(MouseEvent e) {
        // not used
    }

    @Override
    public void mouseMoved(MouseEvent e) {
        // not used
    }
}
