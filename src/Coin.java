import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

class Coin implements GameObject {
    int x, y;
    final int size = 30;
    int speed = 3;

    Coin(int x) { 
        this.x = x;
        this.y = 0;
    }

    @Override
    public void update() {
        y += speed;
    }

    @Override
    public void draw(Graphics g) {
        g.setColor(Color.YELLOW);
        g.fillOval(x, y, size, size);
        g.setColor(Color.BLACK);
        g.drawString("$", x + 12, y + 16);
    }

    @Override
    public Rectangle getBounds() {
        return new Rectangle(x, y, size, size);
    }
}
