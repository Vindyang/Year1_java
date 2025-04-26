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
      boolean checkOccupied = room.isOccupied();

      if (checkOccupied) {
         boolean roomWasOccupied = wasOccupied();
         if (!roomWasOccupied) {
            for (Device d : room.getDevices()) {
               if (d.isAutoOn()) {
                  d.turnOn();
               }
            }
         }
         setWasOccupied(true);
      } else {
         for (Device d : room.getDevices()) {
            d.turnOff();
         }
         setWasOccupied(false);
      } 
   }
}
