public class Term implements Comparable<Term>  {
    private int coeff;
    private int power;

    
    public Term(int coeff, int power) {
        this.coeff = coeff;
        this.power = power;
    }


    public int getCoeff() {
        return coeff;
    }

    public void addCoeff(int amt) {
        coeff += amt;
    }

    public int getPower() {
        return power;
    }

    @Override
    public int compareTo(Term o) {
        int cmp = power - o.power;
        if (cmp != 0) {
            return cmp;
        }
        // TODO Auto-generated method stub
        return coeff - o.coeff;
    }


    @Override
    public String toString() {
        if (coeff == 0) {
            return "";
        }
        String result = "";
        if (coeff < 0) {
            result += " - ";
        } else if (coeff > 0) {
            result += " + ";
        }

        result += Math.abs(coeff);

        if (power == 0) {
            return result;
        }

        if (power == 1) {
            return result + "x";
        }
        return result + "x^" + power;
    }

    public static void main(String[] args) {
        System.out.println(new Term(0, 2));
    }
}
