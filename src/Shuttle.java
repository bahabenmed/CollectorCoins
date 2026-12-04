import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

class Shuttle implements GameObject {
    Image spaceship;
    int x;
    final int y = 480;
    final int width = 50;
    final int height = 80;
    int speed = 6;

    Shuttle(int startX) {
        this.x = startX;
        spaceship = new ImageIcon("spaceship.png").getImage();
    }

    void moveLeft() {
        x -= speed;
        if (x < 0) x = 0;
    }

    void moveRight() {
        x += speed;
        if (x > 550) x = 550;
    }

    @Override
    public void update() {}

    @Override
    public void draw(Graphics g) {
        g.drawImage(spaceship, x, y, width, height, null);
    }


    @Override
    public Rectangle getBounds() {
        return new Rectangle(x, y, width, height);
    }
}
