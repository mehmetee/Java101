
import java.util.Scanner;

public class UcakBileti {

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        double mesafe, toplamTutar, indirimliTutar;
        int yas, yolculukTipi;

        System.out.print("Mesafeyi KM cinsinden giriniz: ");
        mesafe = input.nextDouble();

        System.out.print("Yaşınızı giriniz: ");
        yas = input.nextInt();

        System.out.println("Yolculuk tipini seçiniz:");
        System.out.println("1 - Tek Yön");
        System.out.println("2 - Gidiş Dönüş");
        yolculukTipi = input.nextInt();

        if (mesafe <= 0 || yas <= 0 || (yolculukTipi != 1 && yolculukTipi != 2)) {

            System.out.println("Hatalı Veri Girdiniz !");

        } else {

            toplamTutar = mesafe * 0.10;

            if (yolculukTipi == 2) {
                toplamTutar = toplamTutar * 2;
            }

            indirimliTutar = toplamTutar;

            if (yas < 12) {
                indirimliTutar = indirimliTutar * 0.50;
            } else if (yas <= 24) {
                indirimliTutar = indirimliTutar * 0.90;
            } else if (yas > 65) {
                indirimliTutar = indirimliTutar * 0.70;
            }

            if (yolculukTipi == 2) {
                indirimliTutar = indirimliTutar * 0.80;
            }

            System.out.println("Toplam Bilet Fiyatı: " + toplamTutar + " TL");
            System.out.println("İndirimli Bilet Fiyatı: " + indirimliTutar + " TL");
        }

        input.close();
    }
}
