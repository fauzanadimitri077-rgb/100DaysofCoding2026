public class day97 {
  static void angka(int a){
    if (a == 0){
      return;
    }
    System.out.println(a);
    angka(a - 1);
  }
  public static void main(String[]args){
  angka(5);
}
}
