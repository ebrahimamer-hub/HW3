package il.ac.tau.cs.software1.polynomial;

/*
 * A polynomial with real coefficients: p(x) = a0 + a1*x + a2*x^2 + ... + an*x^n
 */
public class Polynomial {

private double[] coefficients;
	/*
	 * Creates the zero polynomial: p(x) = 0 for every x.
	 */
	public Polynomial() {
this.coefficients = new double[1];
this.coefficients[0] = 0.0;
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
for (int i = coefficients.length - 1; i >= 0; i--) {
			if (coefficients[i] != 0.0) {
				return i;
			}
		}
		return 0;
	}

	/*
	 * Returns the coefficient of x^n in this polynomial
	 * (which is 0 if n is larger than the degree).
	 *
	 * @pre: n >= 0
	 */
	public double getCoefficient(int n) {
		if (n >= coefficients.length) {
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
		if (n >= coefficients.length) {
			double[] newCoefficients = new double[n + 1];
			for (int i = 0 ; i< coefficients.length; i++) {
				newCoefficients[i] = coefficients[i];
			}
		this.coefficients = newCoefficients;
		}
		coefficients[n] = c;
	}

	/*
	 * Adds the given polynomial to this polynomial, and returns the sum as a new polynomial.
	 *
	 * @post: this polynomial and the given polynomial are not changed
	 */
	public Polynomial adds(Polynomial polynomial) {
		int maxD=Math.max(this.getDegree(), polynomial.getDegree());
		double [] res = new double[maxD + 1];
		for (int i = 0; i<= maxD; i++) {
			res[i] = this.getCoefficient(i) + polynomial.getCoefficient(i);
		}
		return new Polynomial(res);
	}

	/*
	 * Multiplies this polynomial by the number a, and returns the result as a new polynomial.
	 *
	 * @post: this polynomial is not changed
	 */
	public Polynomial multiply(double a) {
		double[] res2 = new double[this.coefficients.length];
		for(int i=0; i< this.coefficients.length; i++){
			res2[i] = this.coefficients[i] * a;
		}
 		return new Polynomial(res2);	
	}

	/*
	 * Returns the value of this polynomial for the given x.
	 */
	public double computePolynomial(double x) {
		double sum=0.0;
		for (int i =0; i<this.coefficients.length; i++){
			sum += this.coefficients[i] * Math.pow(x, i);
		}
		return sum;
	}

	/*
	 * Returns the first derivative of this polynomial, as a new polynomial.
	 * The first derivative of a0 + a1*x + a2*x^2 + ... + an*x^n
	 * is a1 + 2*a2*x + ... + n*an*x^(n-1).
	 *
	 * @post: this polynomial is not changed
	 */
	public Polynomial getFirstDerivation() {
		if (getDegree() == 0){
			return new Polynomial();
		}
 		double[] res3 = new double[getDegree()];
		for (int i=1; i<=getDegree(); i++){
			res3[i-1] = this.coefficients[i] * i;
		}
		return new Polynomial(res3);
	}

	/*
	 * Returns true if and only if x is an extremum point (a local minimum or a local maximum)
	 * of this polynomial, according to this test: the value of the first derivative at x
	 * is 0, and the value of the second derivative at x is not 0.
	 */
	public boolean isExtrema(double x) {
		Polynomial first = this.getFirstDerivation();
		Polynomial second = first.getFirstDerivation();
		double firstValue = first.computePolynomial(x);
		double secondValue = second.computePolynomial(x);
		return firstValue == 0.0 && secondValue != 0.0;
	}
}
