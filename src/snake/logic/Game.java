
package snake.logic;

import java.awt.event.ActionListener;

import snake.model.Apple;
import snake.model.Snake;
import snake.model.SpecialApple;
import snake.model.PoisonApple;
import snake.util.Constants;

public class Game {

    private final Snake snake = new Snake();

    private final Apple apple = new Apple();
    private final SpecialApple specialApple = new SpecialApple();
    private final PoisonApple poisonApple = new PoisonApple();

    private final GameLoop gameLoop;

    private final AppleChecker appleChecker;
    private final SpecialAppleChecker specialAppleChecker;
    private final PoisonAppleChecker poisonAppleChecker;

    private final Checker[] checkers;

    public Game(ActionListener listener) {

        gameLoop = new GameLoop(Constants.DELAY, listener);

        appleChecker = new AppleChecker(snake, apple);

        specialAppleChecker =
                new SpecialAppleChecker(
                        snake,
                        specialApple,
                        appleChecker
                );

        poisonAppleChecker =
                new PoisonAppleChecker(
                        snake,
                        poisonApple,
                        appleChecker
                );

        checkers = new Checker[] {
                appleChecker,
                specialAppleChecker,
                poisonAppleChecker,
                new CollisionChecker(snake, gameLoop)
        };
    }

    public void startGame() {
        apple.respawn();
        gameLoop.start();
    }

    public void restart() {

        snake.reset();

        appleChecker.reset();
        specialAppleChecker.reset();
        poisonAppleChecker.reset();

        apple.respawn();

        gameLoop.start();
    }

    public void tick() {

        if (gameLoop.isRunning()) {

            snake.move();

            for (Checker checker : checkers) {
                checker.check();
            }
        }
    }

    public Snake getSnake() {
        return snake;
    }

    public Apple getApple() {
        return apple;
    }

    public SpecialApple getSpecialApple() {
        return specialApple;
    }

    public PoisonApple getPoisonApple() {
        return poisonApple;
    }

    public boolean isRunning() {
        return gameLoop.isRunning();
    }

    public int getScore() {

        return appleChecker.getAppleEaten() * 10
                + specialAppleChecker.getBonusScore()
                - poisonAppleChecker.getPenaltyScore();
    }
}
