import java.util.Scanner;

public class UcgeninAlaniniHesaplayanProgram {
    public static void main(String[] args){
        int AKenari,BKenari,CKenari;
        Scanner kenarInput = new Scanner(System.in);

        System.out.print("Üçgene ait A kenarını giriniz: ");
        AKenari= kenarInput.nextInt();

        System.out.print("Üçgene ait B kenarını giriniz: ");
        BKenari= kenarInput.nextInt();

        System.out.print("Üçgene ait C kenarını giriniz: ");
        CKenari = kenarInput.nextInt();

        int U = (AKenari+BKenari+CKenari)/2;
        int AlanKaresi = U*(U-AKenari)*(U-BKenari)*(U-CKenari);
        System.out.print("Üçgenin Alanı karesi : " + AlanKaresi);

    }
}
