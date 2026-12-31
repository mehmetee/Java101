import java.util.Scanner;

public class KombinasyonHesaplama {
    public  static  void main(String[] args){
        Scanner scanner = new Scanner(System.in);

        System.out.print("n değerini giriniz: ");
        int n = scanner.nextInt();

        System.out.print("r değerini giriniz: ");
        int r = scanner.nextInt();

        if (n < 0 || r < 0 || r > n) {
            System.out.println("Geçersiz değer girdiniz!");
        } else {

            long faktoriyelN = 1;
            long faktoriyelR = 1;
            long faktoriyelNR = 1;

            for (int i = 1; i <= n; i++) {
                faktoriyelN *= i;
            }

            for (int i = 1; i <= r; i++) {
                faktoriyelR *= i;
            }

            for (int i = 1; i <= n - r; i++) {
                faktoriyelNR *= i;
            }

            long kombinasyon = faktoriyelN /
                    (faktoriyelR * faktoriyelNR);

            System.out.println("Kombinasyon: " + kombinasyon);
        }

        scanner.close();
    }
}
