import java.util.*;

public class Q5 {

    public static Term getTerm(String term) {
        int idx = term.indexOf("x^");
        if (idx != -1) {
            return new Term(
                    Integer.parseInt(term.substring(0, idx)),
                    Integer.parseInt(term.substring(idx + 2)));
        }

        idx = term.indexOf("x");
        if (idx != -1) {
            if (term.length() == 1) {
                return new Term(1, 1);
            }
            return new Term(Integer.parseInt(term.substring(0, idx)), 1);
        }

        return new Term(Integer.parseInt(term), 0);
    }

    public static String removeSpaces(String poly) {
        String result = "";
        for (int i = 0; i < poly.length(); i++) {
            if (' ' != poly.charAt(i)) {
                result += poly.charAt(i);
            }
        }
        return result;
    }

    public static List<Term> getPolynomial(String poly) {
        List<Term> terms = new ArrayList<>();
        poly = removeSpaces(poly) + "+";

        int start = 0;
        for (int i = 0; i < poly.length(); i++) {
            char ch = poly.charAt(i);
            if (ch == '+' || ch == '-') {
                String term = poly.substring(start, i);
                if (start != 0 && poly.charAt(start - 1) == '-') {
                    term = '-' + term;
                }
                terms.add(getTerm(term));

                start = i + 1;
            }
        }
        Collections.sort(terms, Collections.reverseOrder());
        return terms;
    }

    public static String multiply(String poly1, String poly2) {
        List<Term> terms1 = getPolynomial(poly1);
        List<Term> terms2 = getPolynomial(poly2);

        Term[] result = new Term[terms1.get(0).getPower() + terms2.get(0).getPower() + 1];
        for (Term t1 : terms1) {
            for (Term t2 : terms2) {
                int coeff = t1.getCoeff() * t2.getCoeff();
                int power = t1.getPower() + t2.getPower();

                if (result[power] == null) {
                    result[power] = new Term(coeff, power);
                } else {
                    result[power].addCoeff(coeff);
                }
            }
        }

        String strToReturn = "";
        for (int i = result.length - 1; i >= 0; i--) {
            if (result[i] != null) {
                strToReturn += result[i].toString() + " ";
            }
        }
        return strToReturn.trim().substring(2);
    }

    public static void main(String[] args) {
        {
            try {
                String poly1 = "4 x^10 - 2";
                String poly2 = "2x + 3x + 1";
                String expected = "20x^11 + 4x^10 - 10x - 2";
                String actual = multiply(poly1, poly2);
                if (expected.equals(actual.toString())) {
                    System.out.print(",3");
                } else {
                    System.out.print(",0");
                }
            } catch (Throwable e) {
                System.out.print(",0");
            }
        }
        {
            try {
                String poly1 = "4x^2 - 3";
                String poly2 = "3x^3 + 2x - 1";
                String expected = "12x^5 - 1x^3 - 4x^2 - 6x + 3";
                String actual = multiply(poly1, poly2);
                if (expected.equals(actual.toString())) {
                    System.out.print(",3");
                } else {
                    System.out.print(",0");
                }
            } catch (Throwable e) {
                System.out.print(",0");
            }
        }
        {
            try {
                String poly1 = "3x^3+ x - 2";
                String poly2 = "5x^3 - 4 x^2 + 2x + 3x +3";
                String expected = "15x^6 - 12x^5 + 20x^4 - 5x^3 + 13x^2 - 7x - 6";
                String actual = multiply(poly1, poly2);
                // System.out.println(actual);
                if (expected.equals(actual.toString())) {
                    System.out.print(",2");
                } else {
                    System.out.print(",0");
                }
            } catch (Throwable e) {
                System.out.print(",0");
            }
        }
    }
}
