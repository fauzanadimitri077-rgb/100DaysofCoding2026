
public class day99 {

    static boolean prima(int n, int i) {
        if (i == n) return true;
        if (n % i == 0) return false;

        return prima(n, i + 1);
    }

    static void tampil(int n, int i) {
        if (i > n) return;

        if (prima(i, 2)) {
            System.out.print(i + " ");
        }

        tampil(n, i + 1);
    }

    public static void main(String[] args) {
        tampil(20, 2);
    }
}
