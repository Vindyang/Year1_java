
// Do NOT edit
import java.util.List;
import java.util.Objects;

class RoomG implements Room {
   private int count;
   private List<Device> devices;

   public RoomG(int count, List<Device> devices) {
      this.count = count;
      this.devices = devices;
   }

   public int getCount() {
      return count;
   }

   public void setCount(int count) {
      this.count = count;
   }

   @Override
   public boolean isOccupied() {
      return count > 0;
   }

   @Override
   public List<Device> getDevices() {
      return devices;
   }

   @Override
   public String toString() {
      return Objects.toString(devices);
   }

}

class DeviceG implements Device {
   private String name;
   private boolean autoOn;
   private boolean on;

   public DeviceG(String name, boolean autoOn) {
      this.name = name;
      this.autoOn = autoOn;
      this.on = false;
   }

   @Override
   public void turnOn() {
      on = true;
   }

   @Override
   public void turnOff() {
      on = false;
   }

   @Override
   public boolean isAutoOn() {
      return autoOn;
   }

   @Override
   public String toString() {
      return name + "(" + (autoOn ? "auto on" : "") + ")=" + (on ? "ON" : "OFF");
   }

}

public class GradeEnergySaver {

   public static void main(String[] args) {
      final boolean VERBOSE = args.length == 0;

      Device lamp1 = new DeviceG("Lamp 1", false);
      Device lamp2 = new DeviceG("Lamp 2", true);
      Device aircon1 = new DeviceG("Aircon 1", true);
      Device aircon2 = new DeviceG("Aircon 2", false);
      RoomG room = new RoomG(0, List.of(lamp1, aircon1, lamp2, aircon2));

      if (VERBOSE) {
         System.out.println("--- Initial state ---");
         System.out.println(room + "\n");
      }
      EnergySaver saver = new EnergySaver(room);

      double total = 0.0;

      {
         double score = 2.0;
         if (VERBOSE)
            System.out.println("--- 1. One person enters ---");
         room.setCount(1);
         saver.run();

         String expected = "[Lamp 1()=OFF, Aircon 1(auto on)=ON, Lamp 2(auto on)=ON, Aircon 2()=OFF]";
         String actual = room.toString();
         boolean pass = expected.equals(actual);

         if (VERBOSE) {
            System.out.printf("Expected: %s%n", expected);
            System.out.printf("Actual:   %s%n", actual);
            System.out.printf("%.2f%n%n", pass ? score : 0);
         } else {
            System.out.printf(",%.2f", pass ? score : 0);
         }

         total += pass ? score : 0;
      }

      {
         double score = 2.0;
         if (VERBOSE)
            System.out.println("--- 2. OFF Aircon 1. Another person enters. Total two. ---");
         aircon1.turnOff();
         room.setCount(2);
         saver.run();

         String expected = "[Lamp 1()=OFF, Aircon 1(auto on)=OFF, Lamp 2(auto on)=ON, Aircon 2()=OFF]";
         String actual = room.toString();
         boolean pass = expected.equals(actual);

         if (VERBOSE) {
            System.out.printf("Expected: %s%n", expected);
            System.out.printf("Actual:   %s%n", actual);
            System.out.printf("%.2f%n%n", pass ? score : 0);
         } else {
            System.out.printf(",%.2f", pass ? score : 0);
         }

         total += pass ? score : 0;
      }

      {
         double score = 2.0;
         if (VERBOSE)
            System.out.println("--- 3. ON Lamp 1 and Aircon 2. One person left. Total one in room. ---");
         lamp1.turnOn();
         aircon2.turnOn();
         room.setCount(1);
         saver.run();

         String expected = "[Lamp 1()=ON, Aircon 1(auto on)=OFF, Lamp 2(auto on)=ON, Aircon 2()=ON]";
         String actual = room.toString();
         boolean pass = expected.equals(actual);

         if (VERBOSE) {
            System.out.printf("Expected: %s%n", expected);
            System.out.printf("Actual:   %s%n", actual);
            System.out.printf("%.2f%n%n", pass ? score : 0);
         } else {
            System.out.printf(",%.2f", pass ? score : 0);
         }

         total += pass ? score : 0;
      }

      {
         double score = 2.0;
         if (VERBOSE)
            System.out.println("--- 4. Everyone left. ---");
         room.setCount(0);
         saver.run();

         String expected = "[Lamp 1()=OFF, Aircon 1(auto on)=OFF, Lamp 2(auto on)=OFF, Aircon 2()=OFF]";
         String actual = room.toString();
         boolean pass = expected.equals(actual);

         if (VERBOSE) {
            System.out.printf("Expected: %s%n", expected);
            System.out.printf("Actual:   %s%n", actual);
            System.out.printf("%.2f%n%n", pass ? score : 0);
         } else {
            System.out.printf(",%.2f", pass ? score : 0);
         }

         total += pass ? score : 0;
      }

      {
         double score = 2.0;
         if (VERBOSE)
            System.out.println("--- 5. Still empty. ---");
         room.setCount(0);
         saver.run();

         String expected = "[Lamp 1()=OFF, Aircon 1(auto on)=OFF, Lamp 2(auto on)=OFF, Aircon 2()=OFF]";
         String actual = room.toString();
         boolean pass = expected.equals(actual);

         if (VERBOSE) {
            System.out.printf("Expected: %s%n", expected);
            System.out.printf("Actual:   %s%n", actual);
            System.out.printf("%.2f%n%n", pass ? score : 0);
         } else {
            System.out.printf(",%.2f", pass ? score : 0);
         }

         total += pass ? score : 0;
      }

      if (VERBOSE) {
         System.out.printf("Total: %.2f%n", total);

      } else {
         System.out.printf(",%.2f%n", total);
      }
   }
}
