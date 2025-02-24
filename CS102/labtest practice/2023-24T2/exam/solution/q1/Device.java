
// Do NOT edit

/**
 * Represent an electric device
 */
public interface Device {

   /**
    * Turn this device
    */
   void turnOn();

   /**
    * Turn off this device
    */
   void turnOff();

   /**
    * Indicates whether this device is to be automatically on when there is 1 or
    * more occupants have just entered the room.
    * 
    * @return true if this device is to be automatically on when there is 1 or more
    *         occupants have just entered the room. Otherwise, false.
    */
   boolean isAutoOn();
}
