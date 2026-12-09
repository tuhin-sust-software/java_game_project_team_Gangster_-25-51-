package snake.ui;

import javax.sound.sampled.*;
import java.io.File;

public class MusicPlayer {
    private static Clip clip;

    // 🎵 Ekbar call korlei music loop hoye cholbe
    public static void play(String filePath){
        try {
            // File na thakle silently skip
            File file = new File(filePath);
            if (!file.exists()){
                System.out.println("⚠️ Music file paоа jayni: " + filePath);
                return;
            }

            AudioInputStream audio = AudioSystem.getAudioInputStream(file);
            clip = AudioSystem.getClip();
            clip.open(audio);
            clip.loop(Clip.LOOP_CONTINUOUSLY);   // 🔁 bar bar loop
            clip.start();
            System.out.println("🎵 Music started!");
        } catch (Exception e){
            System.out.println("⚠️ Music play hoyni: " + e.getMessage());
            // Game crash korbe na — continue korbe
        }
    }
}