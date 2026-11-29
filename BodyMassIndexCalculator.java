import java.util.Scanner;

public class VucutKitleEndeksiniBulanProgram {
    public  static  void main(String[] args){
        double boy,kg;
        Scanner vucutKitleInput= new Scanner(System.in);

        System.out.print("Lütfen boyunuzu giriniz: ");
        boy= vucutKitleInput.nextDouble();

        System.out.print("Lütfen kilonuzu giriniz: ");
        kg= vucutKitleInput.nextDouble();

        double sonuc= kg/(boy*boy);
        System.out.print("Vücut kitle endeksiniz: "+sonuc);
    }
}
