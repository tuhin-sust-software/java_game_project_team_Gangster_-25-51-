package snake.logic;

import java.awt.event.ActionListener;
import snake.model.Apple;
import snake.model.Snake;
import snake.util.Constants;

public class Game {
    private final Snake snake = new Snake();
    private final Apple apple = new Apple();
    private final GameLoop gameLoop;
    private final AppleChecker appleChecker;
    private final Checker[] checkers;

    public Game(ActionListener listener){
        gameLoop = new GameLoop(Constants.DELAY, listener);
        appleChecker = new AppleChecker(snake, apple);
        checkers = new Checker[] {
                appleChecker,
                new CollisionChecker(snake, gameLoop)
        };
    }

    public void startGame(){
        apple.respawn();
        gameLoop.start();
    }

    public void restart(){
        snake.reset();
        appleChecker.reset();
        apple.respawn();
        gameLoop.start();
    }

    public void tick(){
        if(gameLoop.isRunning()){
            snake.move();
            for(Checker checker : checkers){
                checker.check();
            }
        }
    }

    public Snake getSnake(){
        return snake;
    }

    public Apple getApple(){
        return apple;
    }

    public boolean isRunning(){
        return gameLoop.isRunning();
    }

    public int getScore(){
        return appleChecker.getAppleEaten();
    }
}