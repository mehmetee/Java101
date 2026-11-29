import java.util.Scanner;

public class Kdvhesaplayanprogram {
    public static void main(String[] args){
        double kdv,tutar;
        kdv=18;
        System.out.print("Kdv hesabı için bir tutar giriniz : ");
        Scanner tutarInput= new Scanner(System.in);
        tutar=tutarInput.nextDouble();
        double kdvTutari=(tutar*kdv)/100;
        System.out.println("KDV tutarı = "+ kdvTutari);
        System.out.println("KDV\'siz fiyat = "+tutar);
        System.out.println("KDV dahil tutar = "+(kdvTutari+tutar));
    }

}
