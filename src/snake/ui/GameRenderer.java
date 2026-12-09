package snake.ui;

import java.awt.*;
import java.util.Random;
import snake.logic.Game;
import snake.model.Snake;
import snake.model.Tile;
import snake.util.Constants;

public class GameRenderer implements Renderable {
    private final Random random = new Random();

    @Override
    public void render(Graphics g, Game game){
        if(game.isRunning()){
            Tile apple = game.getApple().getPosition();
            g.setColor(Color.RED);
            g.fillOval(apple.getX(), apple.getY(), Constants.UNIT_SIZE, Constants.UNIT_SIZE);

            Snake snake = game.getSnake();
            for (int i = 0; i < snake.getBodyparts(); i++) {
                Tile part = snake.getPart(i);
                if (i == 0) {
                    g.setColor(Color.GREEN);
                } else {
                    g.setColor(new Color(random.nextInt(255),random.nextInt(255),random.nextInt(255)));
                }
                g.fillRect(part.getX(), part.getY(), Constants.UNIT_SIZE, Constants.UNIT_SIZE);
            }

            // score
            g.setColor(Color.WHITE);
            g.setFont(new Font("Ink Free", Font.BOLD, 20));
            g.drawString("Score: " + game.getScore(), 10, 30);
        } else {
            gameOver(g, game.getScore());
        }
    }

    private void gameOver(Graphics g, int score){
        g.setColor(Color.RED);
        g.setFont(new Font("Ink Free", Font.BOLD, 75));
        FontMetrics metrics = g.getFontMetrics(g.getFont());
        g.drawString("GAME OVER!",(Constants.SCREEN_WIDTH - metrics.stringWidth("GAME OVER!"))/2,Constants.SCREEN_HIGHT/2);

        g.setFont(new Font("Ink Free", Font.BOLD, 25));
        FontMetrics m2 = g.getFontMetrics(g.getFont());
        g.drawString("Press Enter or Space to Restart",
                (Constants.SCREEN_WIDTH - m2.stringWidth("Press Enter or Space to Restart")) / 2,
                Constants.SCREEN_HIGHT / 2 + 60);

        g.setColor(Color.YELLOW);
        g.setFont(new Font("Ink Free", Font.BOLD, 30));
        FontMetrics m3 = g.getFontMetrics(g.getFont());
        String scoreText = "Total Score: " + score;
        g.drawString(scoreText,
                (Constants.SCREEN_WIDTH - m3.stringWidth(scoreText)) / 2,
                Constants.SCREEN_HIGHT / 2 + 120);
    }
}