
import java.util.Scanner;

public class DordunKatlariniBulanProgram {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        int sayi;
        int toplam = 0;

        while (true) {

            System.out.print("Bir sayı giriniz: ");
            sayi = scanner.nextInt();

            if (sayi % 2 != 0) {
                break;
            }

            if (sayi % 4 == 0) {
                toplam += sayi;
            }
        }

        System.out.println("Toplam: " + toplam);

        scanner.close();
    }
}
