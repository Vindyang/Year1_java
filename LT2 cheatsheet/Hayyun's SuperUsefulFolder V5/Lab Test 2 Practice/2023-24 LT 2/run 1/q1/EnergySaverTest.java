
// Do NOT edit
import java.util.List;
import java.util.Objects;

class RoomImpl implements Room {
   private int count;
   private List<Device> devices;

   public RoomImpl(int count, List<Device> devices) {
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

class DeviceImpl implements Device {
   private String name;
   private boolean autoOn;
   private boolean on;

   public DeviceImpl(String name, boolean autoOn) {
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

public class EnergySaverTest {
   public static void main(String[] args) {
      Device light1 = new DeviceImpl("Light 1", false);
      Device light2 = new DeviceImpl("Light 2", true);
      Device fan1 = new DeviceImpl("Fan 1", true);
      Device fan2 = new DeviceImpl("Fan 2", false);
      RoomImpl room = new RoomImpl(0, List.of(light1, light2, fan1, fan2));
      System.out.println("--- Initial state ---");
      System.out.println(room + "\n");

      EnergySaver saver = new EnergySaver(room);


      {
         System.out.println("--- 1. One person enters ---");
         room.setCount(1);
         saver.run();

         String expected = "[Light 1()=OFF, Light 2(auto on)=ON, Fan 1(auto on)=ON, Fan 2()=OFF]";
         String actual = room.toString();
         boolean pass = expected.equals(actual);

         System.out.printf("Expected: %s%n", expected);
         System.out.printf("Actual:   %s%n", actual);
         System.out.printf("%s%n%n", pass ? "PASS" : "FAIL");
      }

      {
         System.out.println("--- 2. OFF Fan 1. Another person enters. Total two. ---");
         fan1.turnOff();
         room.setCount(2);
         saver.run();

         String expected = "[Light 1()=OFF, Light 2(auto on)=ON, Fan 1(auto on)=OFF, Fan 2()=OFF]";
         String actual = room.toString();
         boolean pass = expected.equals(actual);

         System.out.printf("Expected: %s%n", expected);
         System.out.printf("Actual:   %s%n", actual);
         System.out.printf("%s%n%n", pass ? "PASS" : "FAIL");
      }

      {
         System.out.println("--- 3. ON Light 1 and Fan 2. One person left. Total one in room. ---");
         light1.turnOn();
         fan2.turnOn();
         room.setCount(1);
         saver.run();

         String expected = "[Light 1()=ON, Light 2(auto on)=ON, Fan 1(auto on)=OFF, Fan 2()=ON]";
         String actual = room.toString();
         boolean pass = expected.equals(actual);

         System.out.printf("Expected: %s%n", expected);
         System.out.printf("Actual:   %s%n", actual);
         System.out.printf("%s%n%n", pass ? "PASS" : "FAIL");
      }

      {
         System.out.println("--- 4. Everyone left. ---");
         room.setCount(0);
         saver.run();

         String expected = "[Light 1()=OFF, Light 2(auto on)=OFF, Fan 1(auto on)=OFF, Fan 2()=OFF]";
         String actual = room.toString();
         boolean pass = expected.equals(actual);

         System.out.printf("Expected: %s%n", expected);
         System.out.printf("Actual:   %s%n", actual);
         System.out.printf("%s%n%n", pass ? "PASS" : "FAIL");
      }

      {
         System.out.println("--- 5. Still empty. ---");
         room.setCount(0);
         saver.run();

         String expected = "[Light 1()=OFF, Light 2(auto on)=OFF, Fan 1(auto on)=OFF, Fan 2()=OFF]";
         String actual = room.toString();
         boolean pass = expected.equals(actual);

         System.out.printf("Expected: %s%n", expected);
         System.out.printf("Actual:   %s%n", actual);
         System.out.printf("%s%n%n", pass ? "PASS" : "FAIL");
      }
   }
}
