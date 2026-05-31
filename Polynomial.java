import java.util.*;
import java.io.*;

public class Polynomial {
	double[] coefficients;
	int[] exponents;

	public Polynomial() {
		this.coefficients = new double[]{0.0};
		this.exponents = new int[]{0};
	}

	public Polynomial(double[] coefficients, int[] exponents) {
		this.coefficients = coefficients;
		this.exponents = exponents;
	}

	public Polynomial(File file) throws IOException {
		BufferedReader br = new BufferedReader(new FileReader(file));
		String line = br.readLine();
		br.close();

		line = line.replaceAll("-", "+-");
		String[] terms = line.split("\\+");

		List<Double> coeffList = new ArrayList<>();
		List<Integer> expList = new ArrayList<>();

		for (String t : terms) {
			if (t == null || t.isEmpty()) continue;

			String[] pieces = t.split("x");

			double coef;
			int exp;

			if (pieces.length == 1) {
				coef = Double.parseDouble(pieces[0]);
				exp = 0;
			} else {
				coef = Double.parseDouble(pieces[0]);
				exp = Integer.parseInt(pieces[1]);
			}

			coeffList.add(coef);
			expList.add(exp);
		}

		this.coefficients = new double[coeffList.size()];
		this.exponents = new int[expList.size()];

		for (int i = 0; i < coeffList.size(); i++) {
			this.coefficients[i] = coeffList.get(i);
			this.exponents[i] = expList.get(i);
		}
	}

	public void saveToFile(String file_name) {
		StringBuilder sb = new StringBuilder();

		for (int i = 0; i < coefficients.length; i++) {
			double c = coefficients[i];
			int e = exponents[i];

			if (Math.abs(c) < 1e-12) continue;

			String term = (e == 0) ? String.valueOf(c) : c + "x" + e;

			if (sb.length() == 0) {
				sb.append(term);
			} else {
				sb.append(c >= 0 ? "+" + term : term);
			}
		}

		if (sb.length() == 0) sb.append("0");

		try (FileWriter fw = new FileWriter(file_name)) {
			fw.write(sb.toString());
		} catch (IOException e) {
			throw new RuntimeException(e);
		}
	}

	public HashMap<Integer, Double> toHashMap() {
		HashMap<Integer, Double> map = new HashMap<>();

		for (int i = 0; i < coefficients.length; i++) {
			double c = coefficients[i];
			int e = exponents[i];

			if (Math.abs(c) < 1e-12) continue;

			map.put(e, map.getOrDefault(e, 0.0) + c);
		}

		return map;
	}

	public static Polynomial fromHashMap(HashMap<Integer, Double> map) {
		List<Integer> keys = new ArrayList<>(map.keySet());
		Collections.sort(keys);

		List<Double> coeffs = new ArrayList<>();
		List<Integer> exps = new ArrayList<>();

		for (int k : keys) {
			double c = map.get(k);
			if (Math.abs(c) < 1e-12) continue;

			coeffs.add(c);
			exps.add(k);
		}

		if (coeffs.isEmpty()) return new Polynomial();

		double[] cArr = new double[coeffs.size()];
		int[] eArr = new int[exps.size()];

		for (int i = 0; i < coeffs.size(); i++) {
			cArr[i] = coeffs.get(i);
			eArr[i] = exps.get(i);
		}

		return new Polynomial(cArr, eArr);
	}

	public Polynomial add(Polynomial poly) {
		HashMap<Integer, Double> m1 = this.toHashMap();
		HashMap<Integer, Double> m2 = poly.toHashMap();

		for (int k : m2.keySet()) {
			m1.put(k, m1.getOrDefault(k, 0.0) + m2.get(k));
		}

		return fromHashMap(m1);
	}

	public Polynomial multiply(Polynomial poly) {
		HashMap<Integer, Double> m1 = this.toHashMap();
		HashMap<Integer, Double> m2 = poly.toHashMap();

		HashMap<Integer, Double> result = new HashMap<>();

		for (int k1 : m1.keySet()) {
			for (int k2 : m2.keySet()) {
				int k = k1 + k2;
				double v = m1.get(k1) * m2.get(k2);
				result.put(k, result.getOrDefault(k, 0.0) + v);
			}
		}

		return fromHashMap(result);
	}

	public double evaluate(double x) {
		double sum = 0.0;

		for (int i = 0; i < coefficients.length; i++) {
			sum += coefficients[i] * Math.pow(x, exponents[i]);
		}

		return sum;
	}

	public boolean hasRoot(double x) {
		return Math.abs(evaluate(x)) < 1e-9;
	}
}