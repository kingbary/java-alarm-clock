import javax.sound.sampled.*;
import java.io.File;
import java.io.IOException;
import java.time.LocalTime;
import java.util.Scanner;
import java.util.concurrent.CountDownLatch;

public class AlarmClock implements Runnable {

    private final LocalTime alarmTime;
    private final String filePath;
    private final Scanner scanner;

    AlarmClock(LocalTime alarmTime, String filePath, Scanner scanner) {
        this.alarmTime = alarmTime;
        this.filePath = filePath;
        this.scanner = scanner;
    }

    @Override
    public void run() {

        while (LocalTime.now().equals(this.alarmTime)) {
            try {
                Thread.sleep(1000);
                LocalTime now = LocalTime.now();

                System.out.printf("\rCurrent time: %02d:%02d:%02d",
                        now.getHour(),
                        now.getMinute(),
                        now.getSecond());

            } catch (InterruptedException e) {
                System.out.println("Thread was interrupted!");
            }
        }

        System.out.println("\n**ALARM NOISES**");
        playSound();
    }

    private void playSound() {

        File audioFile = new File(this.filePath);
        try (AudioInputStream audioStream = AudioSystem.getAudioInputStream(audioFile)) {
            Clip clip = AudioSystem.getClip();
            clip.open(audioStream);
            clip.start();
            clip.loop(4);
            System.out.print("Press *Enter* to stop alarm: ");
            scanner.nextLine();
            clip.close();
            scanner.close();


        } catch (UnsupportedAudioFileException e) {
            System.out.println("Selected file is not a supported format!");
        } catch (LineUnavailableException e) {
            throw new RuntimeException(e);
        } catch (IOException e) {
            System.out.println("Error reading audio file!");
        }
    }
}
