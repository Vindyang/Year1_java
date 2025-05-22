public class DataTypesExample {
    public static void main(String[] args) {
        // Character methods
        System.out.println(Character.isLetter('A'));  // true
        System.out.println(Character.isDigit('5'));  // true
        System.out.println(Character.isWhitespace(' '));  // true
        System.out.println(Character.isUpperCase('B'));  // true
        System.out.println(Character.isLowerCase('c'));  // true
        System.out.println(Character.toLowerCase('C'));  // 'c'
        System.out.println(Character.toUpperCase('d'));  // 'D'
        System.out.println(Character.isLetterOrDigit('1'));  // true
        System.out.println(Character.isAlphabetic('A'));  // true
        System.out.println(Character.isDefined('©'));  // true
        System.out.println(Character.isJavaIdentifierStart('a'));  // true
        System.out.println(Character.isJavaIdentifierPart('_'));  // true
        System.out.println(Character.isSurrogate('\uD800'));  // true

        // Double methods
        System.out.println(Double.parseDouble("3.14"));  // 3.14
        System.out.println(Double.valueOf(3.14));  // 3.14
        System.out.println(Double.isNaN(0.0 / 0.0));  // true
        System.out.println(Double.isInfinite(1.0 / 0.0));  // true
        System.out.println(Double.compare(3.14, 2.71));  // 1
        System.out.println(Double.doubleToLongBits(3.14));  // 4614253070214989087
        System.out.println(Double.longBitsToDouble(4614253070214989087L));  // 3.14
        System.out.println(Double.toHexString(3.14));  // "0x1.91eb851eb851fp1"

        // Integer methods
        System.out.println(Integer.parseInt("123"));  // 123
        System.out.println(Integer.valueOf(123));  // 123
        System.out.println(Integer.toString(123));  // "123"
        System.out.println(Integer.compare(5, 10));  // -1
        System.out.println(Integer.highestOneBit(10));  // 8
        System.out.println(Integer.lowestOneBit(10));  // 2
        System.out.println(Integer.bitCount(10));  // 2
        System.out.println(Integer.reverse(10));  // 1342177280
        System.out.println(Integer.reverseBytes(10));  // 167772160
        System.out.println(Integer.toBinaryString(10));  // "1010"
        System.out.println(Integer.toHexString(255));  // "ff"
        System.out.println(Integer.toOctalString(10));  // "12"

        // String methods
        String str = "Hello";
        System.out.println(str.length());  // 5
        System.out.println(str.charAt(1));  // 'e'
        System.out.println(str.substring(1, 4));  // "ell"
        System.out.println(str.toLowerCase());  // "hello"
        System.out.println(str.toUpperCase());  // "HELLO"
        System.out.println(str.equals("hello"));  // false
        System.out.println(str.equalsIgnoreCase("HELLO"));  // true
        System.out.println(str.contains("lo"));  // true
        System.out.println(str.startsWith("He"));  // true
        System.out.println(str.endsWith("o"));  // true
        System.out.println(str.indexOf('l'));  // 2
        System.out.println(str.lastIndexOf('l'));  // 3
        System.out.println(str.replace('l', 'x'));  // "Hexxo"
        System.out.println(str.replaceAll("l", "x"));  // "Hexxo"
        System.out.println(str.trim());  // "Hello"
        System.out.println(str.concat(" World"));  // "Hello World"
        System.out.println(str.repeat(3));  // "HelloHelloHello"
        poly1 = poly1.replaceAll(" ", ""); // replace all spaces
        poly2 = poly2.replaceAll(" ", "");

        String[] line1 = poly1.split("[+-]"); // to split by + or -
        String[] line2 = poly2.split("[+-]");

        // Boolean methods
        System.out.println(Boolean.parseBoolean("true"));  // true
        System.out.println(Boolean.valueOf(true));  // true
        System.out.println(Boolean.toString(false));  // "false"
        System.out.println(Boolean.logicalAnd(true, false));  // false
        System.out.println(Boolean.logicalOr(true, false));  // true
        System.out.println(Boolean.logicalXor(true, false));  // true

        // Long methods
        System.out.println(Long.parseLong("123456789"));  // 123456789
        System.out.println(Long.valueOf(123456789L));  // 123456789
        System.out.println(Long.toString(123456789L));  // "123456789"
        System.out.println(Long.compare(123456789L, 987654321L));  // -1
        System.out.println(Long.highestOneBit(10));  // 8
        System.out.println(Long.lowestOneBit(10));  // 2
        System.out.println(Long.bitCount(10));  // 2
        System.out.println(Long.reverse(10));  // 1152921504606846976
        System.out.println(Long.reverseBytes(10));  // 720575940379279360
        System.out.println(Long.toBinaryString(10));  // "1010"
        System.out.println(Long.toHexString(255));  // "ff"
        System.out.println(Long.toOctalString(10));  // "12"
    }
}
