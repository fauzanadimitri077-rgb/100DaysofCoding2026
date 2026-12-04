import java.util.Scanner;

public class CetakNama {

    static void cetak(String nama) {
        System.out.println("Halo, " + nama);
    }

    public static void main(String[] args) {
        Scanner fel = new Scanner(System.in);

        System.out.print("Masukkan nama: ");
        String nama = fel.nextLine();

        cetak(nama);
    }
}
