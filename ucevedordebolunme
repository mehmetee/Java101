import java.util.Scanner;

public class UceVeDordeBolunme {
    public static void main(String[] args){
        Scanner scanner = new Scanner(System.in);
        System.out.print("Bir sayı giriniz:");
        int sayi= scanner.nextInt();
        int toplam=0;
        int adet= 0 ;
        for(int i=0; i<= sayi;i++){
            if(i%3==0&&i%4==0){
                toplam+=i;
                adet++;
            }
        }
        if (adet > 0) {
            double ortalama = (double) toplam / adet;
            System.out.println("Ortalama: " + ortalama);
        } else {
            System.out.println("Uygun sayı bulunamadı.");
        }

        scanner.close();
    }
}
