import java.util.*;

public class Q5 {
    private static String removeSpaces(String s) {
        //return s.replace(" ", "");
        String result = "";
        for (int i = 0; i < s.length(); i++) {
            char ch = s.charAt(i);
            if (' ' != ch) {
                result += ch;
            }
        }
        return result;
    }
    public static List<Term> splitIntoTerms(String poly) {
        List<Term> result = new ArrayList<>();
        int start = 0;
        for (int i = 0; i < poly.length(); i++) {
            char ch = poly.charAt(i);
            if ('+' == ch || '-' == ch) {
                String term = poly.substring(start, i);
                result.add(getTerm(term));
                start = i;
            }
        }
        result.add(getTerm(poly.substring(start)));
        return result;
    }

    public static Term getTerm(String termStr) {
        // 3
        int idx = termStr.indexOf('x');

        if (idx == -1) {
            return new Term(Integer.parseInt(termStr), 0);
        }

        // the string contains 'x' -> x^3
        String coeffStr = termStr.substring(0, idx);
        String powerStr = termStr.substring(idx + 1);

        if (powerStr.startsWith("^")) {
            powerStr = powerStr.substring(1);
        }

        int coeff = 1;
        if (!coeffStr.isEmpty()) {
            coeff = Integer.parseInt(coeffStr);
        }
        
        int power = 1;
        if (!powerStr.isEmpty()) {
            power = Integer.parseInt(powerStr);
        }
        return new Term(coeff, power);
    }

    public static String multiply(String poly1, String poly2) {
        poly1 = removeSpaces(poly1);
        poly2 = removeSpaces(poly2);

        List<Term> terms1 = splitIntoTerms(poly1);
        List<Term> terms2 = splitIntoTerms(poly2);
        Collections.sort(terms1, Collections.reverseOrder());
        Collections.sort(terms2, Collections.reverseOrder());
        

        List<Term> result = new ArrayList<>();
        int largestPower = terms1.get(0).getPower() + terms2.get(0).getPower();
        for (int i = 0; i <= largestPower; i++) {
            result.add(new Term(0, i)); 
        }

        for (Term t1 : terms1) {
            for (Term t2 : terms2) {
                int coeff = t1.getCoeff() * t2.getCoeff();
                int power = t1.getPower() + t2.getPower();
                Term curr = result.get(power);
                curr.addCoeff(coeff);
            }
        }

        Collections.sort(result, Collections.reverseOrder());

        String resultStr = "";
        for (Term term : result) {
            resultStr += term.toString();
        }
        if (resultStr.startsWith(" + ")) {
            resultStr = resultStr.substring(3);
        }
        return resultStr;
    }
    public static void main(String[] args) {
        // System.out.println(getTerm("3"));
        // removeSpaces: "3x^3+4x-1"
        // splitIntoTerms: "3x^3" "4x" "-1"
        // Term getTerm(String): "3x^3+4 x -    1" => (3, 3), (4, 1) (-1, 0)
        int tcNum = 1;
        {
            try {
                String poly1 = "3x^3+4 x -    1";
                String poly2= "5x^3 - 4 x^2 + 2x +3";
                System.out.printf("TC%d: multiply(\"%s\", \"%s\")%n", tcNum++, poly1, poly2);
                String expected = "15x^6 - 12x^5 + 26x^4 - 12x^3 + 12x^2 + 10x - 3";
                String actual = "" + multiply(poly1, poly2);;
                System.out.println("Expected:" + expected);
                System.out.println("Actual  :" + actual);
                if (expected.equals(actual)) {
                    System.out.println("Result  :Passed");
                } else {
                    System.out.println("Result  :Failed");
                }
            } catch (Throwable e) {
                System.out.println(e);
                System.out.println("Result  :Failed");
            }
            System.out.println();
        }
        {
            try {
                String poly1 = "4x^2 - 3";
                String poly2= "3x^3 + 4x - 1"; 
                System.out.printf("TC%d: multiply(\"%s\", \"%s\")%n", tcNum++, poly1, poly2);
                String expected = "12x^5 + 7x^3 - 4x^2 - 12x + 3";
                String actual = "" + multiply(poly1, poly2);
                System.out.println("Expected:" + expected);
                System.out.println("Actual  :" + actual);
                if (expected.equals(actual)) {
                    System.out.println("Result  :Passed");
                } else {
                    System.out.println("Result  :Failed");
                }
            } catch (Throwable e) {
                System.out.println("Result  :Failed");
            }
            System.out.println();
        }
        {
            try {
                String poly1 = "4 x^10 - 3";
                String poly2= "2x + 3x - 1"; 
                System.out.printf("TC%d: multiply(\"%s\", \"%s\")%n", tcNum++, poly1, poly2);
                String expected = "20x^11 - 4x^10 - 15x + 3";
                String actual = "" + multiply(poly1, poly2);
                System.out.println("Expected:" + expected);
                System.out.println("Actual  :" + actual);
                if (expected.equals(actual)) {
                    System.out.println("Result  :Passed");
                } else {
                    System.out.println("Result  :Failed");
                }
            } catch (Throwable e) {
                System.out.println("Result  :Failed");
            }
            System.out.println();
        }
    }
}
