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

