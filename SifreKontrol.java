
import java.util.Scanner;

public class SifreKontrol {
    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        String kullaniciAdi = "admin";
        String sifre = "12345";

        System.out.print("Kullanıcı adınızı giriniz: ");
        String girilenKullaniciAdi = input.nextLine();

        System.out.print("Şifrenizi giriniz: ");
        String girilenSifre = input.nextLine();

        if (kullaniciAdi.equals(girilenKullaniciAdi) &&
            sifre.equals(girilenSifre)) {

            System.out.println("Giriş başarılı!");

        } else {

            System.out.println("Şifreniz yanlış!");
            System.out.print("Şifrenizi sıfırlamak ister misiniz? (E/H): ");

            String cevap = input.nextLine();

            if (cevap.equalsIgnoreCase("E")) {

                System.out.print("Yeni şifrenizi giriniz: ");
                String yeniSifre = input.nextLine();

                if (yeniSifre.equals(sifre)) {
                    System.out.println("Şifre oluşturulamadı, lütfen başka şifre giriniz.");
                } else {
                    System.out.println("Şifre oluşturuldu");
                }

            } else {
                System.out.println("Şifre sıfırlama işlemi iptal edildi.");
            }
        }

        input.close();
    }
}
