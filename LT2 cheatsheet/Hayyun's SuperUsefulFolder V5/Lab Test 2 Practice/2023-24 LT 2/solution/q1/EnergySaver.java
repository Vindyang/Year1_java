/*
 * Name    :
 * Email ID:
 */

public class EnergySaver {
   // The room being managed by this object.
   private Room room;
   // Keep track of the last call of room.isOccupied()
   private boolean wasOccupied;

   /**
    * Constructor
    * 
    * @param room The room being managed by this object.
    */
   public EnergySaver(Room room) {
      this.room = room;
      run();
   }

   public boolean wasOccupied() {
      return wasOccupied;
   }

   public void setWasOccupied(boolean wasOccupied) {
      this.wasOccupied = wasOccupied;
   }

   /**
    * Check the occupancy of the room to manage the electrical devices.
    */
   public void run() {
      // TODO
      if (room.isOccupied()) {
         // have people
         if (!wasOccupied()) {
            // people just came in
            for (var device : room.getDevices()) {
               if (device.isAutoOn()) {
                  device.turnOn();
               }
            }
         }

         setWasOccupied(true);
      } else {
         // no people
         for (var device : room.getDevices()) {
            device.turnOff();
         }
         setWasOccupied(false);
      }
   }
}
