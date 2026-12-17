package il.ac.tau.cs.software1.polynomial;

/*
 * A polynomial with real coefficients: p(x) = a0 + a1*x + a2*x^2 + ... + an*x^n
 */
public class Polynomial {

	// TODO (Question 1): add the field(s) that represent the polynomial. Use arrays only.
	private double[] coefficients;

	/*
	 * Creates the zero polynomial: p(x) = 0 for every x.
	 */
	public Polynomial() {
		this(new double[]{0.0});
	}

	/*
	 * Creates a new polynomial with the given coefficients:
	 * coefficients[i] is the coefficient of x^i.
	 *
	 * @pre: coefficients != null && coefficients.length >= 1
	 * @post: later changes to the given array do not change this polynomial
	 */
	public Polynomial(double[] coefficients) {
		this.coefficients = coefficients.clone();
	}

	/*
	 * Returns the degree of this polynomial: the largest exponent whose coefficient is not 0.
	 * The degree of the zero polynomial is 0.
	 */
	public int getDegree() {
		int degree = this.coefficients.length -1;
		while (degree > 0 && coefficients[degree] == 0){
			degree--;
		}
		return degree;
	}

	/*
	 * Returns the coefficient of x^n in this polynomial
	 * (which is 0 if n is larger than the degree).
	 *
	 * @pre: n >= 0
	 */
	public double getCoefficient(int n) {
		if (n > this.getDegree()) {
			return 0.0;
		}
		return coefficients[n];
	}

	/*
	 * Sets the coefficient of x^n in this polynomial to c.
	 * n may be larger than the degree: until now that coefficient was 0, and now it is c.
	 *
	 * @pre: n >= 0
	 */
	public void setCoefficient(int n, double c) {
		if (n > this.coefficients.length -1) {
			if (c == 0.0) {
				return;
			}
			double[] tmp = new double[n + 1];
			for (int i = 0; i <= this.getDegree(); i++) {
				tmp[i] = coefficients[i];
			}
			this.coefficients = tmp;
		}
		this.coefficients[n] = c;
	}

	/*
	 * Adds the given polynomial to this polynomial, and returns the sum as a new polynomial.
	 *
	 * @post: this polynomial and the given polynomial are not changed
	 */
	public Polynomial adds(Polynomial polynomial) {
		int resultLen = Math.max(polynomial.getDegree(), this.getDegree());
		double[] result = new double[resultLen +1];
		for (int i = 0; i <= resultLen; i++) {
			result[i] = this.getCoefficient(i) + polynomial.getCoefficient(i);
		}
		return (new Polynomial(result));
	}

	/*
	 * Multiplies this polynomial by the number a, and returns the result as a new polynomial.
	 *
	 * @post: this polynomial is not changed
	 */
	public Polynomial multiply(double a) {
		Polynomial polResult = new Polynomial(this.coefficients);
		int deg = this.getDegree();
		for (int i = 0; i <= deg; i++) {
			polResult.coefficients[i] = polResult.coefficients[i] * a;
		}
		return polResult;
	}

	/*
	 * Returns the value of this polynomial for the given x.
	 */
	public double computePolynomial(double x) {
		int deg = this.getDegree();
		double result = 0.0;
		for (int i = 0; i <= deg; i ++) {
			result += (this.getCoefficient(i) * Math.pow(x, i));
		}
		return result;
	}

	/*
	 * Returns the first derivative of this polynomial, as a new polynomial.
	 * The first derivative of a0 + a1*x + a2*x^2 + ... + an*x^n
	 * is a1 + 2*a2*x + ... + n*an*x^(n-1).
	 *
	 * @post: this polynomial is not changed
	 */
	public Polynomial getFirstDerivation() {
		int deg = this.getDegree();
		if (deg == 0) {
			return new Polynomial();
		}
		double[] coefficients = new double[this.getDegree()];
		for (int i = 0; i < deg; i ++){
			coefficients[i] = this.getCoefficient(i+1)*(i+1);
		}
		return new Polynomial(coefficients);
	}

	/*
	 * Returns true if and only if x is an extremum point (a local minimum or a local maximum)
	 * of this polynomial, according to this test: the value of the first derivative at x
	 * is 0, and the value of the second derivative at x is not 0.
	 */
	public boolean isExtrema(double x) {
		Polynomial first_derivative = this.getFirstDerivation();
		if (first_derivative.computePolynomial(x) != 0.0) {
			return false;
		}
		Polynomial second_derivative = first_derivative.getFirstDerivation();
		if (second_derivative.computePolynomial(x) == 0) {
			return false;
		}
		return true;
	}
}
