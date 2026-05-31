import java.io.*;

public class Driver {
	public static void main(String[] args) {

		Polynomial p = new Polynomial();
		System.out.println("p(3) = " + p.evaluate(3));

		double[] c1 = {6, 0, 0, 5};
		int[] e1 = {3, 2, 1, 0}; // 6x^3 + 5
		Polynomial p1 = new Polynomial(c1, e1);

		double[] c2 = {0, -2, 0, 0, -9};
		int[] e2 = {4, 3, 2, 1, 0};
		Polynomial p2 = new Polynomial(c2, e2);

		System.out.println("p1(2) = " + p1.evaluate(2));
		System.out.println("p2(2) = " + p2.evaluate(2));

		Polynomial sum = p1.add(p2);
		System.out.println("sum(0.1) = " + sum.evaluate(0.1));

		if (sum.hasRoot(1))
			System.out.println("1 is a root of sum");
		else
			System.out.println("1 is not a root of sum");

		Polynomial product = p1.multiply(p2);
		System.out.println("product(1) = " + product.evaluate(1));

		System.out.println("p1 as map: " + p1.toHashMap());

		try {
			p1.saveToFile("poly_test.txt");
			System.out.println("Saved p1 to poly_test.txt");
		} catch (Exception e) {
			System.out.println("Save failed: " + e.getMessage());
		}

		try {
			File f = new File("poly_test.txt");
			Polynomial loaded = new Polynomial(f);
			System.out.println("Loaded polynomial evaluates at x=2: " + loaded.evaluate(2));
		} catch (Exception e) {
			System.out.println("Load failed: " + e.getMessage());
		}

		System.out.println("Does p1 have root 1? " + p1.hasRoot(1));
		System.out.println("Does p1 have root 0? " + p1.hasRoot(0));
	}
}