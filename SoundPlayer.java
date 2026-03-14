import javax.sound.sampled.AudioSystem;
import javax.sound.sampled.Clip;
import javax.sound.sampled.AudioInputStream;
import java.io.File;
import java.io.IOException;

public class SoundPlayer {

    public static void playSound(String soundFile) {
        try {
            // Charge le fichier audio
            File audioFile = new File(soundFile);
            AudioInputStream audioStream = AudioSystem.getAudioInputStream(audioFile);
            Clip clip = AudioSystem.getClip();
            clip.open(audioStream);
            
            // Joue le son
            clip.start();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
