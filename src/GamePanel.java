import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Random;

class GamePanel extends JPanel implements ActionListener, KeyListener {

    Shuttle shuttle = new Shuttle(275);
    Image background;
    ArrayList<GameObject> objects = new ArrayList<>();
    Timer timer = new Timer(16, this); // ~60 FPS
    Random random = new Random();

    int score = 0;
    boolean gameOver = false;

    GamePanel() {
        background = new ImageIcon("backgroundCollectorCoin.png").getImage();
        setFocusable(true);
        addKeyListener(this);
        timer.start();
    }


    @Override
    public void actionPerformed(ActionEvent e) {
        if (gameOver) return;

        if (random.nextInt(100) < 2)
            objects.add(new Coin(random.nextInt(580)));

        if (random.nextInt(100) < 1)
            objects.add(new Alien(random.nextInt(580)));

        Iterator<GameObject> it = objects.iterator();
        while (it.hasNext()) {
            GameObject obj = it.next();
            obj.update();

            if (obj.getBounds().intersects(shuttle.getBounds())) {
                if (obj instanceof Coin) {
                    score+=5;
                    it.remove();
                } else if (obj instanceof Alien) {
                    gameOver = true;
                }
            }

            if (obj.getBounds().y > 600)
                it.remove();
        }

        repaint();
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        g.drawImage(background, 0, 0, getWidth(), getHeight(), null);

        shuttle.draw(g);
        for (GameObject obj : objects)
            obj.draw(g);

        g.setColor(Color.WHITE);
        g.drawString("Score: " + score, 10, 20);

        if (gameOver) {
            g.drawString("GAME OVER", 260, 300);
        }
    }

    @Override
    public void keyPressed(KeyEvent e) {
        if (e.getKeyCode() == KeyEvent.VK_LEFT)
            shuttle.moveLeft();
        if (e.getKeyCode() == KeyEvent.VK_RIGHT)
            shuttle.moveRight();
    }

    public void keyReleased(KeyEvent e) {}
    public void keyTyped(KeyEvent e) {}
}
