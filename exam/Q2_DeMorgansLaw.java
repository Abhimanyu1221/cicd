import java.util.Scanner;
import java.util.Arrays;

/** Q2: Verify De Morgan's laws for fuzzy sets
 *  (A U B)' = A' n B'     and     (A n B)' = A' U B'  */
public class Q2_DeMorgansLaw {
    static double[] union(double[] a, double[] b) {
        double[] r = new double[a.length];
        for (int i = 0; i < a.length; i++) r[i] = Math.max(a[i], b[i]);
        return r;
    }
    static double[] inter(double[] a, double[] b) {
        double[] r = new double[a.length];
        for (int i = 0; i < a.length; i++) r[i] = Math.min(a[i], b[i]);
        return r;
    }
    static double[] comp(double[] a) {
        double[] r = new double[a.length];
        for (int i = 0; i < a.length; i++) r[i] = 1 - a[i];
        return r;
    }
    static boolean equal(double[] a, double[] b) {
        for (int i = 0; i < a.length; i++) if (Math.abs(a[i] - b[i]) > 1e-9) return false;
        return true;
    }
    static String f(double[] a) {
        StringBuilder sb = new StringBuilder("[");
        for (int i = 0; i < a.length; i++) sb.append(String.format("%.2f%s", a[i], i < a.length - 1 ? ", " : ""));
        return sb.append("]").toString();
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
        double[] A = readVec("A", n);
        double[] B = readVec("B", n);
        System.out.println("\nA = " + f(A));
        System.out.println("B = " + f(B));

        double[] lhs1 = comp(union(A, B));
        double[] rhs1 = inter(comp(A), comp(B));
        System.out.println("\nLaw 1: (A U B)' = A' n B'");
        System.out.println("LHS (A U B)' = " + f(lhs1));
        System.out.println("RHS A' n B'  = " + f(rhs1));
        System.out.println(equal(lhs1, rhs1) ? "Verified: LHS = RHS" : "Not equal");

        double[] lhs2 = comp(inter(A, B));
        double[] rhs2 = union(comp(A), comp(B));
        System.out.println("\nLaw 2: (A n B)' = A' U B'");
        System.out.println("LHS (A n B)' = " + f(lhs2));
        System.out.println("RHS A' U B'  = " + f(rhs2));
        System.out.println(equal(lhs2, rhs2) ? "Verified: LHS = RHS" : "Not equal");
    }
}
