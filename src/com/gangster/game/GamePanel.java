
package com.gangster.game;

import java.awt.Color;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.Graphics;
import java.awt.event.ActionEvent;
import java.awt.event.KeyEvent;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ThreadLocalRandom;
import javax.swing.AbstractAction;
import javax.swing.JPanel;
import javax.swing.KeyStroke;
import javax.swing.Timer;

public class GamePanel extends JPanel {
    public static final int WIDTH = 800;
    public static final int HEIGHT = 600;

    private final List<GameEntity> entities = new ArrayList<>();
    private final Timer gameTimer;

    private Player player;
    private int score;
    private int lives;
    private boolean gameOver;

    public GamePanel() {
        setPreferredSize(new Dimension(WIDTH, HEIGHT));
        setBackground(Color.BLACK);
        setFocusable(true);

        setupKeyBindings();
        restartGame();

        gameTimer = new Timer(16, event -> {
            if (!gameOver) {
                updateGame();
            }
            repaint();
        });

        gameTimer.start();
    }

    private void restartGame() {
        entities.clear();
        player = new Player(WIDTH / 2 - 22, HEIGHT - 65);
        score = 0;
        lives = 3;
        gameOver = false;
    }

    private void setupKeyBindings() {
        bindKey("move-left", KeyEvent.VK_LEFT, false,
                () -> player.setMovingLeft(true));
        bindKey("stop-left", KeyEvent.VK_LEFT, true,
                () -> player.setMovingLeft(false));

        bindKey("move-right", KeyEvent.VK_RIGHT, false,
                () -> player.setMovingRight(true));
        bindKey("stop-right", KeyEvent.VK_RIGHT, true,
                () -> player.setMovingRight(false));

        bindKey("move-left-a", KeyEvent.VK_A, false,
                () -> player.setMovingLeft(true));
        bindKey("stop-left-a", KeyEvent.VK_A, true,
                () -> player.setMovingLeft(false));

        bindKey("move-right-d", KeyEvent.VK_D, false,
                () -> player.setMovingRight(true));
        bindKey("stop-right-d", KeyEvent.VK_D, true,
                () -> player.setMovingRight(false));

        bindKey("shoot", KeyEvent.VK_SPACE, false, () -> {
            if (!gameOver) {
                entities.add(player.shoot());
            }
        });

        KeyStroke enterKey = KeyStroke.getKeyStroke(KeyEvent.VK_ENTER, 0);
        getInputMap(WHEN_IN_FOCUSED_WINDOW).put(enterKey, "restart");

        getActionMap().put("restart", new AbstractAction() {
            @Override
            public void actionPerformed(ActionEvent event) {
                if (gameOver) {
                    restartGame();
                }
            }
        });
    }

    private void bindKey(
            String actionName,
            int keyCode,
            boolean keyReleased,
            Runnable action
    ) {
        KeyStroke keyStroke =
                KeyStroke.getKeyStroke(keyCode, 0, keyReleased);

        getInputMap(WHEN_IN_FOCUSED_WINDOW).put(keyStroke, actionName);

        getActionMap().put(actionName, new AbstractAction() {
            @Override
            public void actionPerformed(ActionEvent event) {
                action.run();
            }
        });
    }

    private void updateGame() {
        player.update();

        for (GameEntity entity : entities) {
            entity.update();
        }

        handleCollisions();
        removeDeadEntities();
        spawnEnemy();

        if (lives <= 0) {
            player.destroy();
            gameOver = true;
        }
    }

    private void spawnEnemy() {
        if (ThreadLocalRandom.current().nextInt(35) == 0) {
            entities.add(new Enemy());
        }
    }

    private void handleCollisions() {
        for (GameEntity entity : entities) {
            if (!(entity instanceof Enemy) || !entity.isAlive()) {
                continue;
            }

            Enemy enemy = (Enemy) entity;

            if (enemy.getBounds().intersects(player.getBounds())) {
                enemy.destroy();
                lives--;
                continue;
            }

            for (GameEntity possibleBullet : entities) {
                if (possibleBullet instanceof Bullet
                        && possibleBullet.isAlive()
                        && enemy.getBounds().intersects(
                                possibleBullet.getBounds()
                        )) {
                    enemy.destroy();
                    ((Bullet) possibleBullet).destroy();
                    score += 10;
                    break;
                }
            }
        }
    }

    private void removeDeadEntities() {
        Iterator<GameEntity> iterator = entities.iterator();

        while (iterator.hasNext()) {
            if (!iterator.next().isAlive()) {
                iterator.remove();
            }
        }
    }

    @Override
    protected void paintComponent(Graphics graphics) {
        super.paintComponent(graphics);

        player.draw(graphics);

        for (GameEntity entity : entities) {
            entity.draw(graphics);
        }

        graphics.setColor(Color.WHITE);
        graphics.setFont(new Font("Arial", Font.BOLD, 18));
        graphics.drawString("Score: " + score, 20, 30);
        graphics.drawString("Lives: " + lives, WIDTH - 100, 30);

        graphics.setFont(new Font("Arial", Font.PLAIN, 14));
        graphics.drawString(
                "Move: Arrow keys or A/D     Shoot: Space",
                20,
                HEIGHT - 15
        );

        if (gameOver) {
            graphics.setFont(new Font("Arial", Font.BOLD, 42));
            graphics.drawString(
                    "GAME OVER",
                    WIDTH / 2 - 145,
                    HEIGHT / 2 - 15
            );

            graphics.setFont(new Font("Arial", Font.PLAIN, 20));
            graphics.drawString(
                    "Press ENTER to restart",
                    WIDTH / 2 - 105,
                    HEIGHT / 2 + 25
            );
        }
    }
}
