package snake.logic;

import java.awt.event.ActionListener;
import snake.model.Apple;
import snake.model.Snake;
import snake.util.Constants;

public class Game {
    private final Snake snake = new Snake();
    private final Apple apple = new Apple();
    private final GameLoop gameLoop;
    private final Checker[] checkers;

    public Game(ActionListener listener){
        gameLoop = new GameLoop(Constants.DELAY, listener);
        checkers = new Checker[] {
                new AppleChecker(snake, apple),
                new CollisionChecker(snake, gameLoop)
        };
    }

    public void startGame(){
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



 //  every apple = 10 score
    public int getScore(){
        for(Checker checker : checkers){
            if(checker instanceof AppleChecker){
                return ((AppleChecker) checker).getAppleEaten() * 10;
            }
        }
        return 0;
    }


}