
import java.util.Scanner;

public class ejercicio {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        double[] temperatura = new double[7];
        int sumatotal = 0;
        double acumuladormaximo = 0;
        double acumuladormenor = 0;
        for (int i = 0; i < temperatura.length; i++) {
            System.out.println("Ingrese la temperatura de los dias" + (i + 1) + ":");
            temperatura[i] = sc.nextDouble();

            sumatotal += temperatura[i];

            if (temperatura[i] >= 30) {
                acumuladormaximo++;
            }
            if (temperatura[i] <= 27) {
                acumuladormenor++;
            }
        }
        System.out.println("El dia mas caluroso fue:" + acumuladormaximo);
        System.out.println("El dia mas caluroso fue:" + acumuladormenor);

        double promedio = sumatotal / 7;
        System.out.println("El promedio de la temperatura es:" + promedio);

    }
}
