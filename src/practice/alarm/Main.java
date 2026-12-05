package practice.alarm;

import java.io.File;
import java.io.IOException;
import java.time.LocalTime;
import java.time.format.DateTimeParseException;
import java.util.Scanner;
import java.util.Timer;
import java.util.TimerTask;

import javax.sound.sampled.AudioInputStream;
import javax.sound.sampled.AudioSystem;
import javax.sound.sampled.Clip;
import javax.sound.sampled.LineUnavailableException;
import javax.sound.sampled.UnsupportedAudioFileException;

public class Main {
    public static void main(String[] args) {
        String userAlarm;
        String filePath = "src/practice/alarm/Alarm.wav";
        File file = new File(filePath);
        Clip clip = readingClip(file);

        LocalTime alarm;
        Scanner scanner = new Scanner(System.in);

        Timer timer = new Timer();
        TimerTask timerTask = createTimerTask();
        TimerTask timerTask2 = createTimerTask();
        
        System.out.print("Insert a time to set an alarm(HH:MM:SS): ");
        userAlarm = scanner.nextLine();

        try {
            alarm = LocalTime.parse(userAlarm);
            MyRunnable myRunnable = new MyRunnable(alarm);
            Thread thread = new Thread(myRunnable);
            thread.setDaemon(true);
            thread.start();

            System.out.print("Waiting the hour");
            timer.schedule(timerTask, 1000, 1350);

            while (myRunnable.monitor() != true) {
                waiting(1000);
            }
            timerTask.cancel();
            waiting(100);
            System.out.println();
            clip.start();
            char userQuit;
            do {
                System.out.println("The alarm is ringing!!");
                System.out.println("Press 'q' to stop!");
                userQuit = scanner.next().toUpperCase().charAt(0);
            } while (userQuit != 'Q');

            clip.stop();
            System.out.print("Exiting");
            timer.schedule(timerTask2, 0, 1000);
            waiting(3000);
            timer.cancel();

        } catch (

        DateTimeParseException e) {
            System.out.println("Insert a correct time format.(Follow the shape: HH:MM:SS).");
            System.out.print("Exiting");
            timer.schedule(timerTask, 0, 1350);
            waiting(4050);
            timer.cancel();
        }

        scanner.close();
    }

    static Clip readingClip(File file) {
        try {
            AudioInputStream audioInputStream = AudioSystem.getAudioInputStream(file);
            try {
                Clip clip = AudioSystem.getClip();
                clip.open(audioInputStream);
                return clip;
            } catch (LineUnavailableException e) {
                System.out.println("Cannot could create the clip.");
            }

        } catch (UnsupportedAudioFileException | IOException e) {
            System.out.println("Fail at reading the file");
        }
        return null;

    }

    static void waiting(long ms) {
        try {
            Thread.sleep(ms);
        } catch (InterruptedException e) {
            System.out.println("Cannot sleep");
        }
    }

    static TimerTask createTimerTask()
    {
        TimerTask timerTask = new TimerTask() {

            @Override
            public void run() {
                System.out.print(".");
            }
        };
        return timerTask;
    }
}

    