
// Do NOT edit
import java.util.List;

/**
 * Represent a room
 */
public interface Room {
   /**
    * Indicate whether there are people in this room.
    * @return true if there are people in this room. Otherwise, false.
    */
   boolean isOccupied();

   /**
    * List of devices in this room
    * @return List of devices in this room
    */
   List<Device> getDevices();
}
