package snake.ui;

import java.awt.*;
import java.awt.event.*;
import javax.swing.*;
import snake.logic.Game;
import snake.util.Constants;

public class GamePanel extends JPanel implements ActionListener {
    private final Game game;
    private final Renderable renderer = new GameRenderer();


    GamePanel() {

        game = new Game(this);

        this.setPreferredSize(
                new Dimension(
                        Constants.SCREEN_WIDTH,
                        Constants.SCREEN_HIGHT
                )
        );

        this.setBackground(Color.BLACK);
        this.setFocusable(true);

        this.addKeyListener(new MyKeyAdapter(game));

        // Start the game only after this panel is created
        game.startGame();
    }


    @Override
    public void paintComponent(Graphics g){
        super.paintComponent(g);
        draw(g);
    }

    public void draw(Graphics g){
        renderer.render(g, game);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        game.tick();
        repaint();
    }
}