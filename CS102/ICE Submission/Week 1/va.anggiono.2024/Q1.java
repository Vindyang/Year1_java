public class Q1 {

      //method to calculate the sum of number
      public static int sumOfDigits(int number) {
        number = Math.abs(number); //handle negative numbers
        int totalSum = 0;

        while (number != 0) {
            int digit = number % 10; //get the last digit
            totalSum += digit;
            number /= 10;
        }

        return totalSum;
    }
    public static void main(String[] args) {
        System.out.println("Test 1");
        int result = sumOfDigits(123);
        System.out.println("Expected:6");
        System.out.println("Actual  :" + result);
        System.out.println();

        System.out.println("Test 2");
        result = sumOfDigits(-354);
        System.out.println("Expected:12");
        System.out.println("Actual  :" + result);
        System.out.println();
    }
}
