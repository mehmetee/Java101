import java.util.Scanner;

public class Main {
    public static  void main(String[] args){
        int mat,fizik,kimya,turkce,muzik,tarih,biyoloji,edebiyat;
        Scanner notInput = new Scanner(System.in);

        System.out.print("Matematik notunu giriniz : ");
        mat=notInput.nextInt();

        System.out.print("Fizik notunu giriniz : ");
        fizik=notInput.nextInt();

        System.out.print("Kimaya notunu giriniz ; ");
        kimya=notInput.nextInt();

        System.out.print("Türkçe notunu girniz : ");
        turkce=notInput.nextInt();

        System.out.print("Müzik notunu giriniz : ");
        muzik=notInput.nextInt();

        System.out.print("Tarih notunu giriniz : ");
        tarih=notInput.nextInt();

        System.out.print("Biyoloji notunu girnizi : ");
        biyoloji=notInput.nextInt();

        System.out.print("Edebiyat notunu giriniz : ");
        edebiyat=notInput.nextInt();

        int notToplam = (mat+fizik+kimya+turkce+muzik+tarih+biyoloji+edebiyat);
        double notOrtalamasi= notToplam/8.0;
        System.out.println("Not ortalamanız :"+notOrtalamasi);
        String Status=notOrtalamasi>60 ? ("Sınıfı "+notOrtalamasi+ " not ortalaması ile geçtiniz"):"Sınıfta kaldınız";
        System.out.print(Status);
    }
}
