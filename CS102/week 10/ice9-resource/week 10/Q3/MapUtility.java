import java.util.*;

public class MapUtility {

    private static Map<String,List<String>> reverse(Map<String,String> input) {
        Map<String,List<String>> result = new HashMap<>();

        Set<String> values = input.keySet();
      
        for (String aValue: values) {
            String aKey = input.get(aValue);

            List<String> valueList = result.get(aKey);
            if (valueList == null) {
                valueList = new ArrayList<>();
                result.put(aKey, valueList);
            }
            valueList.add(aValue);
        }
        return result;
        }
    
    public static void main(String[] args) {
        Map<String,String> input = new HashMap<>();
        input.put("Alfred", "81");
        input.put("Elise", "61");
        input.put("Billy", "41");
        input.put("Daniel", "41");
        input.put("Charlie", "54");


        System.out.println("Input:  " + input);
        Map<String,List<String>> result = reverse(input);
        System.out.println("Output: " + result);

    }
}