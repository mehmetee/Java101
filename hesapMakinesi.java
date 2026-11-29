
import java.util.Scanner;

public class HesapMakinesi {
    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        double sayi1, sayi2;
        int secim;

        System.out.print("Birinci sayıyı giriniz: ");
        sayi1 = input.nextDouble();

        System.out.print("İkinci sayıyı giriniz: ");
        sayi2 = input.nextDouble();

        System.out.println("1 - Toplama");
        System.out.println("2 - Çıkarma");
        System.out.println("3 - Çarpma");
        System.out.println("4 - Bölme");

        System.out.print("İşlem seçiniz: ");
        secim = input.nextInt();

        switch (secim) {

            case 1:
                System.out.println("Sonuç: " + (sayi1 + sayi2));
                break;

            case 2:
                System.out.println("Sonuç: " + (sayi1 - sayi2));
                break;

            case 3:
                System.out.println("Sonuç: " + (sayi1 * sayi2));
                break;

            case 4:
                if (sayi2 != 0) {
                    System.out.println("Sonuç: " + (sayi1 / sayi2));
                } else {
                    System.out.println("Bir sayı sıfıra bölünemez!");
                }
                break;

            default:
                System.out.println("Geçersiz işlem seçtiniz!");
        }

        input.close();
    }
}
