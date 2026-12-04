import java.awt.*;

class Alien implements GameObject {
    int x, y;
    final int size = 30;
    int speed = 4;

    Alien(int x) {
        this.x = x;
        this.y = 0;
    }

    @Override
    public void update() {
        y += speed;
    }

    @Override
    public void draw(Graphics g) {
        g.setColor(Color.RED);
        g.fillOval(x, y, size, size);

        g.setColor(Color.BLACK);
        g.fillOval(x+5 , y+5 , 4, 4);
        g.fillOval(x + 11, y + 6, 4, 4);

        g.drawArc(x + 5, y + 8, 10, 8, 180, 180);
    }

    @Override
    public Rectangle getBounds() {
        return new Rectangle(x, y, size, size);
    }
}