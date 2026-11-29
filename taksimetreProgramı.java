import java.util.Scanner;

public class TaksimetreProgramı {
    public static void main(String[] args){
        double gidilenYol,kmBasinaTutar=2.20,taksimetreAcilis=10,minTutar=20;
        Scanner kmInput=new Scanner(System.in);

        System.out.print("Gidilen mesafeyi giriniz : ");
        gidilenYol=kmInput.nextDouble();

        double toplamTutar=(gidilenYol*kmBasinaTutar)+taksimetreAcilis;
        System.out.print("Toplam tutar : "+ (toplamTutar> 20 ? toplamTutar : minTutar));
    }
}
