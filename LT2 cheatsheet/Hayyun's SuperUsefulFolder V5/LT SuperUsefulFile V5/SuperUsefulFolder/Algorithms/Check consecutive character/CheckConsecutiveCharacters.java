public class CheckConsecutiveCharacters {
    public static void main(String[] args) {
        char[] arr1 = {'a', 'd'};
        String[] arr2 = {"apple", "adventure", "bad", "cad"};

        // Convert arr1 to a String
        String pattern = new String(arr1);

        for (String word : arr2) {  // Loop through each word in arr2
            if (word.contains(pattern)) {  // Check if word contains arr1 in order
                System.out.println("The word '" + word + "' contains '" + pattern + "' in order");
            }
        }

        System.out.println();
        System.out.println("-------------------------");
        char[] arr3 = {'a', 'd'};
        String[] arr4 = {"apple", "dog", "banana", "cat"};

        for (String word : arr2) {  // Loop through each word in arr2
            for (char ch : arr1) {  // Loop through each character in arr1
                if (word.indexOf(ch) != -1) {  // Check if the word contains the character
                    System.out.println("The word '" + word + "' contains the letter '" + ch + "'");
                }
            }
        }
    }
}
