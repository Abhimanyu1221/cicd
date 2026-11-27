import java.util.Scanner;
/** Q4: IF A THEN B  (fuzzy implication relation R on X x Y)
 *  Mamdani (min)  : R(x,y) = min(A(x), B(y))
 *  Zadeh          : R(x,y) = max( min(A(x), B(y)), 1 - A(x) )
 *  Also gives the inference B' = A' o R  for a given observed fact A'. */
public class Q4_IfAThenB {
    static double[][] mamdani(double[] a, double[] b) {
        double[][] r = new double[a.length][b.length];
        for (int i = 0; i < a.length; i++)
            for (int j = 0; j < b.length; j++) r[i][j] = Math.min(a[i], b[j]);
        return r;
    }
    static double[][] zadeh(double[] a, double[] b) {
        double[][] r = new double[a.length][b.length];
        for (int i = 0; i < a.length; i++)
            for (int j = 0; j < b.length; j++)
                r[i][j] = Math.max(Math.min(a[i], b[j]), 1 - a[i]);
        return r;
    }
    // max-min composition of a vector with relation
    static double[] infer(double[] a1, double[][] r) {
        double[] out = new double[r[0].length];
        for (int j = 0; j < out.length; j++) {
            double mx = 0;
            for (int i = 0; i < a1.length; i++) mx = Math.max(mx, Math.min(a1[i], r[i][j]));
            out[j] = mx;
        }
        return out;
    }
    static void print(double[][] m) {
        for (double[] row : m) { for (double v : row) System.out.printf("%6.2f", v); System.out.println(); }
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
        int n = readInt("Enter number of elements in B (universe Y): ");
        double[] A = readVec("A", m);
        double[] B = readVec("B", n);
        double[] A1 = readVec("A' (observed fact on X, for inference)", m);

        System.out.println("\nIF A THEN B  -- Mamdani (min) relation:");
        double[][] r1 = mamdani(A, B);
        print(r1);
        System.out.println("\nIF A THEN B  -- Zadeh relation:");
        double[][] r2 = zadeh(A, B);
        print(r2);

        System.out.println("\nGiven A' (fact), B' = A' o R");
        System.out.print("Mamdani B' = ");
        for (double v : infer(A1, r1)) System.out.printf("%6.2f", v);
        System.out.print("\nZadeh   B' = ");
        for (double v : infer(A1, r2)) System.out.printf("%6.2f", v);
        System.out.println();
    }
}
