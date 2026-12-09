
package snake.ui;

import javax.sound.sampled.*;
import java.io.File;

public class MusicPlayer {

    private static Clip clip;
    private static boolean muted = false;

    public static void play(String filePath) {

        try {

            File file = new File(filePath);

            if (!file.exists()) {
                System.out.println("Music file not found!");
                return;
            }

            AudioInputStream audio =
                    AudioSystem.getAudioInputStream(file);

            clip = AudioSystem.getClip();
            clip.open(audio);

            clip.loop(Clip.LOOP_CONTINUOUSLY);

            if (!muted) {
                clip.start();
            }

        } catch (Exception e) {

            System.out.println(
                    "Music could not be played: " + e.getMessage()
            );
        }
    }

    public static void toggleMute() {

        muted = !muted;

        if (clip == null) {
            return;
        }

        if (muted) {
            clip.stop();
        } else {
            clip.start();
        }
    }

    public static boolean isMuted() {
        return muted;
    }
}
