import java.util.Scanner;
/** Q8: Linguistic terms, hedges and composite terms
 *  Base term (e.g. TALL) is a fuzzy set. Hedges modify it:
 *   very            : mu^2          extremely        : mu^3
 *   more or less    : sqrt(mu)      slightly         : mu^(1/3)... (here sqrt(mu) - mu^2 style kept simple: mu^0.333)
 *   not             : 1 - mu        intensify        : 2mu^2 (mu<=0.5) else 1-2(1-mu)^2
 *  Composite terms combine hedges e.g.  "very very TALL", "NOT very TALL",
 *  "TALL and NOT (very TALL)" etc. */
public class Q8_LinguisticHedges {
    static double[] very(double[] a)       { return pow(a, 2); }
    static double[] extremely(double[] a)  { return pow(a, 3); }
    static double[] moreOrLess(double[] a) { return pow(a, 0.5); }
    static double[] slightly(double[] a)   { return pow(a, 1.0 / 3); }
    static double[] not(double[] a) {
        double[] r = new double[a.length];
        for (int i = 0; i < a.length; i++) r[i] = 1 - a[i];
        return r;
    }
    static double[] intensify(double[] a) {
        double[] r = new double[a.length];
        for (int i = 0; i < a.length; i++)
            r[i] = a[i] <= 0.5 ? 2 * a[i] * a[i] : 1 - 2 * (1 - a[i]) * (1 - a[i]);
        return r;
    }
    static double[] and(double[] a, double[] b) {
        double[] r = new double[a.length];
        for (int i = 0; i < a.length; i++) r[i] = Math.min(a[i], b[i]);
        return r;
    }
    static double[] or(double[] a, double[] b) {
        double[] r = new double[a.length];
        for (int i = 0; i < a.length; i++) r[i] = Math.max(a[i], b[i]);
        return r;
    }
    static double[] pow(double[] a, double p) {
        double[] r = new double[a.length];
        for (int i = 0; i < a.length; i++) r[i] = Math.pow(a[i], p);
        return r;
    }
    static void show(String name, String[] x, double[] m) {
        StringBuilder sb = new StringBuilder(String.format("%-26s= { ", name));
        for (int i = 0; i < x.length; i++)
            sb.append(String.format("%.2f/%s%s", m[i], x[i], i < x.length - 1 ? " + " : ""));
        System.out.println(sb.append(" }"));
    }
    static Scanner sc = new Scanner(System.in);
    static double[] readVec(String name, int n) {
        System.out.println("Enter " + n + " membership values for " + name + " (0 to 1):");
        double[] v = new double[n];
        for (int i = 0; i < n; i++) {
            v[i] = sc.nextDouble();
            if (v[i] < 0 || v[i] > 1) { System.out.println("Value must be in [0,1]. Re-enter."); i--; }
        }
        return v;
    }
    static double[][] readMat(String name, int r, int c) {
        System.out.println("Enter matrix " + name + " (" + r + " x " + c + "), row by row:");
        double[][] m = new double[r][c];
        for (int i = 0; i < r; i++)
            for (int j = 0; j < c; j++) {
                m[i][j] = sc.nextDouble();
                if (m[i][j] < 0 || m[i][j] > 1) { System.out.println("Value must be in [0,1]. Re-enter."); j--; }
            }
        return m;
    }
    static int readInt(String msg) { System.out.print(msg); return sc.nextInt(); }
    public static void main(String[] args) {
        System.out.print("Enter linguistic term name (e.g. TALL): ");
        String term = sc.next();
        int n = readInt("Enter number of elements in universe: ");
        String[] x = new String[n];
        System.out.println("Enter " + n + " element names (e.g. heights 140 150 ...):");
        for (int i = 0; i < n; i++) x[i] = sc.next();
        double[] T = readVec(term, n);

        System.out.println("\n--- Linguistic term ---");
        show(term, x, T);
        System.out.println("\n--- Hedges ---");
        show("very " + term, x, very(T));
        show("extremely " + term, x, extremely(T));
        show("more or less " + term, x, moreOrLess(T));
        show("slightly " + term, x, slightly(T));
        show("not " + term, x, not(T));
        show("intensify " + term, x, intensify(T));

        System.out.println("\n--- Composite terms ---");
        show("very very " + term, x, very(very(T)));
        show("not very " + term, x, not(very(T)));
        show(term + " and not very " + term, x, and(T, not(very(T))));
        show("very " + term + " or more/less " + term, x, or(very(T), moreOrLess(T)));
        System.out.println("\n(AND = min, OR = max, NOT = 1 - mu)");
    }
}
