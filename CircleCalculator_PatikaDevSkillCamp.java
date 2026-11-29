import java.util.Scanner;

public class DaireDilimininAlaniniBulanProgram {
    public static void main(String[] args){
        int rYariCapi, xOlcusu;
        double piSayisi=3.14;
        Scanner input= new Scanner(System.in);

        System.out.print("Dairenin yarı çapını girniz: ");
        rYariCapi=input.nextInt();

        System.out.print("Dairenin merkez açısını girniz: ");
        xOlcusu=input.nextInt();

        double sonuc= (piSayisi*(rYariCapi*rYariCapi)*xOlcusu)/360;
        System.out.print("Daire diliminin alanı: "+sonuc);
    }
}
