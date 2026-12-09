package snake.logic;

import java.util.Random;
import snake.model.Snake;
import snake.util.Constants;

// Bonus Food Class
class BonusFood {

    Random random = new Random();

    int x, y;
    boolean active = false;

    // Create bonus food at a random position
    public void spawn() {

        int maxX = Constants.SCREEN_WIDTH / Constants.UNIT_SIZE;
        int maxY = Constants.SCREEN_HIGHT / Constants.UNIT_SIZE;

        x = random.nextInt(maxX) * Constants.UNIT_SIZE;
        y = random.nextInt(maxY) * Constants.UNIT_SIZE;

        active = true;
    }

    public void deactivate() {
        active = false;
    }

    public boolean isActive() {
        return active;
    }

    public int getX() {
        return x;
    }

    public int getY() {
        return y;
    }
}


// Bonus Food Checker Class
public class BonusFoodChecker extends SnakeChecker {

    private BonusFood bonusFood;
    private AppleChecker appleChecker;

    private int lastAppleCount = 0;
    private int bonusScore = 0;

    public BonusFoodChecker(Snake snake, AppleChecker appleChecker) {

        super(snake);

        bonusFood = new BonusFood();
        this.appleChecker = appleChecker;
    }

    @Override
    public void check() {

        int appleCount = appleChecker.getAppleEaten();

        // Reset bonus when game restarts
        if (appleCount < lastAppleCount) {

            lastAppleCount = 0;
            bonusScore = 0;

            bonusFood.deactivate();
        }

        // Spawn bonus food after every 4 apples
        if (appleCount > 0 && appleCount % 4 == 0
                && appleCount != lastAppleCount) {

            bonusFood.spawn();

            lastAppleCount = appleCount;
        }

        // Check if snake eats bonus food
        if (bonusFood.isActive()
                && snake.getHead().getX() == bonusFood.getX()
                && snake.getHead().getY() == bonusFood.getY()) {

            snake.grow();
            snake.grow();

            bonusScore = bonusScore + 50;

            bonusFood.deactivate();
        }
    }

     // Return bonus score
    public int getBonusScore() {
        return bonusScore;
    }

    // Return bonus food information
    public boolean isBonusActive() {
        return bonusFood.isActive();
    }

    public int getBonusX() {
        return bonusFood.getX();
    }

    public int getBonusY() {
        return bonusFood.getY();
    }
}