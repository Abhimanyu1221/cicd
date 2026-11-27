import java.util.Scanner;
/** Q7: Alpha-cut of fuzzy sets and fuzzy relations
 *  Weak alpha-cut   : A_alpha  = { x | mu(x) >= alpha }
 *  Strong alpha-cut : A_alpha+ = { x | mu(x) >  alpha } */
public class Q7_AlphaCut {
    // fuzzy set -> crisp set (list of elements)
    static String cutSet(String[] x, double[] mu, double alpha, boolean strong) {
        StringBuilder sb = new StringBuilder("{ ");
        for (int i = 0; i < x.length; i++)
            if (strong ? mu[i] > alpha : mu[i] >= alpha) sb.append(x[i]).append(" ");
        return sb.append("}").toString();
    }
    // fuzzy relation -> crisp relation (0/1 matrix)
    static int[][] cutRelation(double[][] r, double alpha, boolean strong) {
        int[][] c = new int[r.length][r[0].length];
        for (int i = 0; i < r.length; i++)
            for (int j = 0; j < r[0].length; j++)
                c[i][j] = (strong ? r[i][j] > alpha : r[i][j] >= alpha) ? 1 : 0;
        return c;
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
        int n = readInt("Enter number of elements in fuzzy set: ");
        String[] x = new String[n];
        for (int i = 0; i < n; i++) x[i] = "x" + (i + 1);
        double[] A = readVec("A", n);
        int r = readInt("Enter rows of fuzzy relation: ");
        int c = readInt("Enter columns of fuzzy relation: ");
        double[][] R = readMat("R", r, c);
        System.out.print("Enter alpha (0 to 1): ");
        double alpha = sc.nextDouble();

        System.out.println("\nalpha = " + alpha);
        System.out.println("\n--- Fuzzy Set ---");
        System.out.println("Weak   alpha-cut : " + cutSet(x, A, alpha, false));
        System.out.println("Strong alpha-cut : " + cutSet(x, A, alpha, true));

        System.out.println("\n--- Fuzzy Relation ---");
        for (int pass = 0; pass < 2; pass++) {
            boolean strong = pass == 1;
            System.out.println((strong ? "Strong" : "Weak") + " alpha-cut of R:");
            for (int[] row : cutRelation(R, alpha, strong)) {
                for (int v : row) System.out.print(v + "  ");
                System.out.println();
            }
        }
    }
}
