import java.util.Scanner;
/** Q3: Cartesian product of fuzzy sets  R(x,y) = min(A(x), B(y)) */
public class Q3_CartesianProduct {
    static double[][] cartesian(double[] a, double[] b) {
        double[][] r = new double[a.length][b.length];
        for (int i = 0; i < a.length; i++)
            for (int j = 0; j < b.length; j++)
                r[i][j] = Math.min(a[i], b[j]);
        return r;
    }
    static void print(double[][] m) {
        for (double[] row : m) {
            for (double v : row) System.out.printf("%6.2f", v);
            System.out.println();
        }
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
        int m = readInt("Enter number of elements in A (set on X): ");
        int n = readInt("Enter number of elements in B (set on Y): ");
        double[] A = readVec("A", m);
        double[] B = readVec("B", n);
        System.out.println("\nA x B  (rows = X, columns = Y):");
        print(cartesian(A, B));
    }
}
