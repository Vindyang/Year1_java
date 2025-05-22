public class LargeCalculator {

    public String plus(String num1, String num2) {
        // Step 1: Pad the shorter string with leading zeros to make the lengths equal
        int len1 = num1.length();
        int len2 = num2.length();
        
        // Determine the maximum length of both numbers
        int maxLength = Math.max(len1, len2);
        
        // Pad the shorter number with leading zeros
        if (len1 < maxLength) {
            num1 = "0".repeat(maxLength - len1) + num1;
        } else if (len2 < maxLength) {
            num2 = "0".repeat(maxLength - len2) + num2;
        }

        StringBuilder result = new StringBuilder();
        int carry = 0;

        // Step 2: Add digits from right to left
        for (int i = maxLength - 1; i >= 0; i--) {
            int digit1 = num1.charAt(i) - '0';  // Convert char to int
            int digit2 = num2.charAt(i) - '0';  // Convert char to int
            int sum = digit1 + digit2 + carry;

            // Calculate the new digit and the carry
            carry = sum / 10;
            result.append(sum % 10);
        }

        // Step 3: If there's a carry left, append it to the result
        if (carry != 0) {
            result.append(carry);
        }

        // Step 4: The result is built in reverse order, so reverse it before returning
        return result.reverse().toString();
    }
}
