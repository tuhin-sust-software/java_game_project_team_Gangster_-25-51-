//package snake.ui;
//
//import java.awt.event.KeyAdapter;
//import java.awt.event.KeyEvent;
//import java.lang.reflect.Field;
//import java.util.Arrays;
//import snake.logic.Game;
//import snake.model.Snake;
//
///**
// * Custom key controller - handles both direction change AND restart.
// * Uses reflection to reset private fields without touching existing files.
// */
//public class GameController extends KeyAdapter {
//    private final Game game;
//    private final Snake snake;
//
//    public GameController(Game game){
//        this.game  = game;
//        this.snake = game.getSnake();
//    }
//
//    @Override
//    public void keyPressed(KeyEvent e){
//        // Game over hole → for Enter and Space key
//        if(e.getKeyCode() == KeyEvent.VK_ENTER || e.getKeyCode() == KeyEvent.VK_SPACE){
//            game.restart();
//            return;
//        }
//        if(!game.isRunning()){
//            return;
//        }
//
//        // Normal gameplay - direction change
//        switch (e.getKeyCode()){
//            case KeyEvent.VK_LEFT:
//                if(snake.getDirection() != 'R') snake.setDirection('L');
//                break;
//            case KeyEvent.VK_RIGHT:
//                if(snake.getDirection() != 'L') snake.setDirection('R');
//                break;
//            case KeyEvent.VK_UP:
//                if(snake.getDirection() != 'D') snake.setDirection('U');
//                break;
//            case KeyEvent.VK_DOWN:
//                if(snake.getDirection() != 'U') snake.setDirection('D');
//                break;
//        }
//    }
//
//    private void restartGame(){
//        try {
//            // 1) Snake reset - bodyparts, x[], y[] private, tai reflection
//            setPrivateField(snake, "bodyparts", 6);
//            clearIntArray(snake, "x");
//            clearIntArray(snake, "y");
//            snake.setDirection('R');   // ei setter public, tai easy
//
//            // 2) AppleChecker.appleEaten reset (score count)
//            resetAppleCounter();
//
//            // 3) Apple respawn + timer restart
//            //    startGame() vitore: apple.respawn() + gameLoop.start()
//            game.startGame();
//
//        } catch (Exception ex){
//            ex.printStackTrace();
//        }
//    }
//
//    private void resetAppleCounter() {
//        try {
//            Field checkersField = Game.class.getDeclaredField("checkers");
//            checkersField.setAccessible(true);
//            Object[] checkers = (Object[]) checkersField.get(game);
//
//            for (Object checker : checkers){
//                if (checker.getClass().getSimpleName().equals("AppleChecker")){
//                    Field eatenField = checker.getClass().getDeclaredField("appleEaten");
//                    eatenField.setAccessible(true);
//                    eatenField.setInt(checker, 0);
//                }
//            }
//        } catch (Exception ignored){
//            // score field na thakleo problem nei
//        }
//    }
//
//    private void setPrivateField(Object target, String name, Object value) throws Exception {
//        Field f = target.getClass().getDeclaredField(name);
//        f.setAccessible(true);
//        f.set(target, value);
//    }
//
//    private void clearIntArray(Object target, String name) throws Exception {
//        Field f = target.getClass().getDeclaredField(name);
//        f.setAccessible(true);
//        int[] arr = (int[]) f.get(target);
//        Arrays.fill(arr, 0);
//    }
//}