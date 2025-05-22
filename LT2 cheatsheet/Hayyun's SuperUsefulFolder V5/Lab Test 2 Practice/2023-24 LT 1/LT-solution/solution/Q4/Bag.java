import java.util.ArrayList;

public class Bag {
   private Person owner;
   private ArrayList<Item> items;

   public Bag(Person owner) {
      this(owner, null);
   }

   public Bag(Person owner, Item[] items) {
      this.owner = owner;

      this.items = new ArrayList<Item>();
      if (items != null)
         for (var item : items)
            this.items.add(item);
   }

   public Person getOwner() {
      return owner;
   }

   public ArrayList<Item> getItems() {
      return items;
   }

   @Override
   public String toString() {
      return "Bag(" + owner.getName() + "-" + items + ")";
   }

}
