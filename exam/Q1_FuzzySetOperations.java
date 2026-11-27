import java.util.Scanner;
import java.util.Arrays;

/** Q1: Union, Intersection and Complement of fuzzy sets */
public class Q1_FuzzySetOperations {
    static double[] union(double[] a, double[] b) {
        double[] r = new double[a.length];
        for (int i = 0; i < a.length; i++) r[i] = Math.max(a[i], b[i]);
        return r;
    }
    static double[] intersection(double[] a, double[] b) {
        double[] r = new double[a.length];
        for (int i = 0; i < a.length; i++) r[i] = Math.min(a[i], b[i]);
        return r;
    }
    static double[] complement(double[] a) {
        double[] r = new double[a.length];
        for (int i = 0; i < a.length; i++) r[i] = 1 - a[i];
        return r;
    }
    static void show(String name, String[] x, double[] m) {
        StringBuilder sb = new StringBuilder(name + " = { ");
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
        int n = readInt("Enter number of elements in universe: ");
        String[] x = new String[n];
        for (int i = 0; i < n; i++) x[i] = "x" + (i + 1);
        double[] A = readVec("A", n);
        double[] B = readVec("B", n);
        System.out.println("\n--- Result ---");
        show("A", x, A);
        show("B", x, B);
        show("A U B ", x, union(A, B));
        show("A n B ", x, intersection(A, B));
        show("A'    ", x, complement(A));
        show("B'    ", x, complement(B));
    }
}
