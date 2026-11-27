import java.util.Scanner;
/** Q5: IF A THEN B ELSE C
 *  A on X; B, C on Y.
 *  R = (A x B) U (A' x C)   ->  R(x,y) = max( min(A(x),B(y)), min(1-A(x),C(y)) ) */
public class Q5_IfAThenBElseC {
    static double[][] cart(double[] a, double[] b) {
        double[][] r = new double[a.length][b.length];
        for (int i = 0; i < a.length; i++)
            for (int j = 0; j < b.length; j++) r[i][j] = Math.min(a[i], b[j]);
        return r;
    }
    static double[] comp(double[] a) {
        double[] r = new double[a.length];
        for (int i = 0; i < a.length; i++) r[i] = 1 - a[i];
        return r;
    }
    static double[][] union(double[][] p, double[][] q) {
        double[][] r = new double[p.length][p[0].length];
        for (int i = 0; i < p.length; i++)
            for (int j = 0; j < p[0].length; j++) r[i][j] = Math.max(p[i][j], q[i][j]);
        return r;
    }
    static void print(String t, double[][] m) {
        System.out.println(t);
        for (double[] row : m) { for (double v : row) System.out.printf("%6.2f", v); System.out.println(); }
        System.out.println();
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
        int m = readInt("Enter number of elements in A (universe X): ");
        int n = readInt("Enter number of elements in B and C (universe Y): ");
        double[] A = readVec("A", m);
        double[] B = readVec("B", n);
        double[] C = readVec("C", n);
        double[][] AxB  = cart(A, B);
        double[][] AcxC = cart(comp(A), C);
        print("\nA x B  (THEN part):", AxB);
        print("A' x C (ELSE part):", AcxC);
        print("R = (A x B) U (A' x C):", union(AxB, AcxC));
    }
}
