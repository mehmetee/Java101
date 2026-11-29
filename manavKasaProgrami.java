import java.util.Scanner;

public class ManavKasaprogrami {
    public static void main(String[] args){
        double armut, armutPrice= 2.14,elma, elmaPrice= 3.67,domates, domatesPrice= 1.11,muz, muzPrice= 0.95,patlican, patlicanPrice= 5;

        Scanner inputKg= new Scanner(System.in);

        System.out.print("Armut Kaç Kilo ? :");
        armut=inputKg.nextDouble();

        System.out.print("Elma Kaç Kilo ? :");
        elma=inputKg.nextDouble();

        System.out.print("Domates Kaç Kilo ? :");
        domates=inputKg.nextDouble();

        System.out.print("Muz Kaç Kilo ? :");
        muz=inputKg.nextDouble();

        System.out.print("Patlıcan Kaç Kilo ? :");
        patlican=inputKg.nextDouble();

        double armutTotalPrice=(armut*armutPrice);
        double elmaTotalPrice=(elma*elmaPrice);
        double domatesTotalPrice=(domatesPrice*domates);
        double muzTotalPrice=(muz*muzPrice);
        double patlicanTotalPrice=(patlican*patlicanPrice);

        double totalPrice= (armutTotalPrice+elmaTotalPrice+domatesTotalPrice+muzTotalPrice+patlicanTotalPrice);
        System.out.printf("Toplam tutar:  %.2f TL%n ",totalPrice);
    }
}
