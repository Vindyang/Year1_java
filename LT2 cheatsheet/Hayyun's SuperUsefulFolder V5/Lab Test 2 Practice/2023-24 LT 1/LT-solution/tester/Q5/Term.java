class Term implements Comparable<Term> {
    private int coeff;
    private int power;

    public Term(int coeff, int power) {
        this.coeff = coeff;
        this.power = power;
    }

    public int getCoeff() {
        return coeff;
    }

    public int getPower() {
        return power;
    }

    public void addCoeff(int value) {
        coeff += value;
    }

    public int compareTo(Term another) {
        int cmp = power - another.power;
        if (cmp != 0) {
            return cmp;
        }
        return coeff - another.coeff;
    }

    public String toString() {
        if (coeff == 0) {
            return "";
        }

        String result = "";
        if (coeff < 0) {
            result += "- " + -coeff;
        } else {
            result += "+ " + coeff;
        }

        if (power == 1) {
            result += "x";
        } else if (power > 1) {
            result += "x^" + power;
        }
        return result;
    }

}