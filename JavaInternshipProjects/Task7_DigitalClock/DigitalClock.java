import java.time.LocalTime;
import java.time.format.DateTimeFormatter;

public class DigitalClock {

    public static void main(String[] args) {

        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("HH:mm:ss");

        System.out.println("=== Digital Clock ===");

        while (true) {
            LocalTime time = LocalTime.now();
            String currentTime = time.format(formatter);

            System.out.print("\rCurrent Time: " + currentTime);

            try {
                Thread.sleep(1000); // update every second
            } catch (InterruptedException e) {
                System.out.println("Clock interrupted.");
            }
        }
    }
}
