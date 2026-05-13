public class Term {
    private  final double coefficient;
    private  final int exponent;

    //Term constructor - gets coefficient and exponent and build polynom expression
    public Term(double coefficient, int exponent) {
        this.coefficient = coefficient;
        this.exponent = exponent;
    }

    //return coefficient of expression
    public double getCoefficient() {
        return coefficient;
    }

    //return exponent of expression
    public int getExponent() {
        return exponent;
    }

    //returns true or false if 2  expressions are equal
    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        Term other = (Term) obj;
        return (exponent == other.exponent && Math.abs(coefficient - other.coefficient) < 1e-9);
    }

    @Override//ToString of 1  expression of a polynom
    public String toString() {
        if (exponent == 0) {
            return String.format("%.1f", coefficient);
        }
        if (exponent == 1) {
            return String.format("%.1fx", coefficient);
        }
        return String.format("%.1fx^%d", coefficient, exponent);
    }
}

