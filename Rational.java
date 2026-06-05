public class Rational {
    private int n;
    private int d;

    public Rational(int n, int d) {
        if (d == 0) {
            throw new IllegalArgumentException("can't have a denominator of zero");
        }
        this.n = n;
        this.d = d;
    }

    public int getNumerator() {
        return n;
    }

    public int getDenominator() {
        return d;
    }

    public Rational add(Rational other) {
        int newNumerator = this.n * other.d + other.n * this.d;
        int newDenominator = this.d * other.d;
        return new Rational(newNumerator, newDenominator);
    }

    public Rational mult(Rational other) {
        int newNumerator = this.n * other.n;
        int newDenominator = this.d * other.d;
        return new Rational(newNumerator, newDenominator);
    }

    @Override
    public String toString() {
        return n + "/" + d;
    }
}