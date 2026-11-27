import java.util.Scanner;
/** Q6: Max-Min and Max-Product composition of fuzzy relations
 *  R on X x Y,  S on Y x Z,  T = R o S on X x Z
 *  Max-Min     : T(x,z) = max_y min( R(x,y), S(y,z) )
 *  Max-Product : T(x,z) = max_y ( R(x,y) * S(y,z) ) */
public class Q6_Composition {
    static double[][] maxMin(double[][] r, double[][] s) {
        int n = r.length, m = s.length, p = s[0].length;
        double[][] t = new double[n][p];
        for (int i = 0; i < n; i++)
            for (int k = 0; k < p; k++) {
                double mx = 0;
                for (int j = 0; j < m; j++) mx = Math.max(mx, Math.min(r[i][j], s[j][k]));
                t[i][k] = mx;
            }
        return t;
    }
    static double[][] maxProduct(double[][] r, double[][] s) {
        int n = r.length, m = s.length, p = s[0].length;
        double[][] t = new double[n][p];
        for (int i = 0; i < n; i++)
            for (int k = 0; k < p; k++) {
                double mx = 0;
                for (int j = 0; j < m; j++) mx = Math.max(mx, r[i][j] * s[j][k]);
                t[i][k] = mx;
            }
        return t;
    }
    static void print(String t, double[][] m) {
        System.out.println(t);
        for (double[] row : m) { for (double v : row) System.out.printf("%7.2f", v); System.out.println(); }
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
        int rr = readInt("Rows of R (|X|): ");
        int rc = readInt("Columns of R = Rows of S (|Y|): ");
        int sc2 = readInt("Columns of S (|Z|): ");
        double[][] R = readMat("R", rr, rc);
        double[][] S = readMat("S", rc, sc2);
        print("\nR:", R);
        print("S:", S);
        print("Max-Min Composition (R o S):", maxMin(R, S));
        print("Max-Product Composition (R o S):", maxProduct(R, S));
    }
}
