public class day98 {
  static int angka(int n){
    if (n <= 1){
      return n;
    }
    return angka(n - 1)+ angka(n - 2);
  }
  public static void main(String[]args){
  int N = 10;
    for (int i = 0; i < N; i++){
    System.out.print(angka(i)+ " ");
  }
}
}
