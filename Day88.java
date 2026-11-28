public class ContohVoid {
public static void sapaPengguna(String nama) {
if (nama.isEmpty()) {
System.out.println("Nama tidak boleh kosong!");
return;
}
System.out.println("Halo, saya " + nama + "dari kelas C.");
}
public static void main(String[] args) {
sapaPengguna("fauzan");
}
}
