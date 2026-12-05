package practice.alarm;

import java.time.LocalTime;

public class MyRunnable implements Runnable {
    LocalTime alarm;
    LocalTime actual;
    Boolean alarmTime;

    MyRunnable(LocalTime alarm) {
        this.alarm = alarm;
        alarmTime = false;
        actual = LocalTime.now();
    }

    @Override
    public void run() {
        try {
            while(actual.isBefore(alarm))
            {
                actual = LocalTime.now();
                Thread.sleep(1000);
            }
            alarmTime = true;

        } catch (InterruptedException e) {
            System.out.println("Fail in Thread");
        }
    }

    public boolean monitor() {
        return alarmTime;
    }
}
