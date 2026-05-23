
public class Polynomial {
	double[] coefficients;
	
	public Polynomial() {
		this.coefficients = new double[1];
		this.coefficients[0] = 0.0;
	}
	
	public Polynomial(double[] coefficients) {
		this.coefficients = coefficients;
	}
	
	public Polynomial add (Polynomial poly) {
		int p1 = this.coefficients.length;
		int p2 = poly.coefficients.length;
		
		int max_poly = Math.max(p1, p2);
		double[] new_coeff = new double[max_poly];
		for (int i = 0; i< max_poly; i++) {
			if (i < p1) 
				new_coeff[i] += this.coefficients[i];
			if (i < p2)
				new_coeff[i] += poly.coefficients[i];
		}
		return new Polynomial(new_coeff);
	}
	
	public double evaluate (double x) {
		double eval = 0.0;
		for (int i = 0; i < this.coefficients.length; i++) 
			eval += this.coefficients[i] * Math.pow(x, i);
		return eval;
	}
	
	public boolean hasRoot(double x) {
		double eval = this.evaluate(x);
		return eval == 0;
	}
}
