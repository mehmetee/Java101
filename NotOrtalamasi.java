
import java.util.Scanner;

public class NotOrtalamasi {
    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        int matematik, fizik, turkce, kimya, muzik;
        int toplam = 0;
        int dersSayisi = 0;

        System.out.print("Matematik notunuz: ");
        matematik = input.nextInt();

        System.out.print("Fizik notunuz: ");
        fizik = input.nextInt();

        System.out.print("Türkçe notunuz: ");
        turkce = input.nextInt();

        System.out.print("Kimya notunuz: ");
        kimya = input.nextInt();

        System.out.print("Müzik notunuz: ");
        muzik = input.nextInt();

        if (matematik >= 0 && matematik <= 100) {
            toplam += matematik;
            dersSayisi++;
        }

        if (fizik >= 0 && fizik <= 100) {
            toplam += fizik;
            dersSayisi++;
        }

        if (turkce >= 0 && turkce <= 100) {
            toplam += turkce;
            dersSayisi++;
        }

        if (kimya >= 0 && kimya <= 100) {
            toplam += kimya;
            dersSayisi++;
        }

        if (muzik >= 0 && muzik <= 100) {
            toplam += muzik;
            dersSayisi++;
        }

        if (dersSayisi > 0) {

            double ortalama = (double) toplam / dersSayisi;

            System.out.println("Not ortalamanız: " + ortalama);

            if (ortalama >= 55) {
                System.out.println("Sınıfı geçtiniz!");
            } else {
                System.out.println("Sınıfta kaldınız!");
            }

        } else {
            System.out.println("Geçerli bir not girilmedi!");
        }

        input.close();
    }
}
