import java.util.Scanner;
import java.time.LocalTime;

interface Alarm {
    void setAlarm(String time);
    void showAlarm();
}
abstract class Weekday implements Alarm {

}
class MondayAlarm extends Weekday {
    String time;

    public void setAlarm(String time) {
        this.time = time;
    }
    public void showAlarm() {
      LocalTime alarm = LocalTime.parse(time);
      LocalTime now = LocalTime.now();

      if (alarm.isBefore(now)) {
          System.out.println("You have set an alarm for tomorrow!");
      } else {
          System.out.println("Wake ya up at " + time + "!");
      }
    }
}
public class Monday {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        MondayAlarm mondayAlarm = new MondayAlarm();
        String name = System.getProperty("user.name");

        System.out.println("--------------------ALARM CLOCK--------------------");
        System.out.println();
        System.out.println("Hello, " + name + ". It's Monday, at exactly " + LocalTime.now() + "!");
        System.out.println();
        System.out.print("Set your alarm in this time format (HH:MM): ");
        String time = sc.nextLine();

        System.out.println("Your alarm has been set, " + name + "!");
        System.out.println();
        System.out.println("---------------------------------------------------");
        
        System.out.println();
        mondayAlarm.setAlarm(time);
        mondayAlarm.showAlarm();

        sc.close();
    } 
}
