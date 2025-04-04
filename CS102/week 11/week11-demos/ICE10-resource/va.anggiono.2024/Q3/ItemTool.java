import java.util.*;


public class ItemTool {
    public static List<InventoryItem> getAllInventoryItemsLighterThan(List<InventoryItem> items, double weight){
        List<InventoryItem> allInventoryItems = new ArrayList<>();
        for (InventoryItem inventoryItem : items) {
            if (inventoryItem.getWeight() < weight){
                allInventoryItems.add(inventoryItem);
            }
        }
        return allInventoryItems;
    }

    public static List<Magazine> getAllMagazines(InventoryItem[] items){
        List<InventoryItem> allMagazines = Arrays.asList(items);
        List<Magazine> magazines = new ArrayList<>();
        for (InventoryItem item : allMagazines) {
            if (item instanceof Magazine) {
                magazines.add((Magazine) item);
            }
        }
        return magazines;
    }

    public static List<InventoryItem> getAllNonBooksOfCategory(InventoryItem[] items, char category){
        List<InventoryItem> nonBookCategory = new ArrayList<>();
        List<InventoryItem> tempItems = Arrays.asList(items);
        for (InventoryItem item : tempItems){
            if (!(item instanceof Book) && item.getCategory() == category) {
                nonBookCategory.add(item);
            }
        }
        return nonBookCategory;
    }

    public static Laptop[] getAllLaptopsWithNumCpuGreaterThan(Map<String,InventoryItem> map, int numCpu){
        List<Laptop> laptops = new ArrayList<>();
        for (InventoryItem item : map.values()) {
            if (item instanceof Laptop) {
                Laptop laptop = (Laptop) item;
                if (laptop.getNumCpu() > numCpu) {
                    laptops.add(laptop);
                }
            }
        }
        return laptops.toArray(new Laptop[laptops.size()]);
    }
}
