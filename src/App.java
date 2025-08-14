import java.util.Scanner;

public class App {
    public static void main(String[] args) throws Exception {
        System.out.println("Programa para realizar calculos de la Ecuacion lineal");

        // declarar objetos para leer datos por consola
        Scanner lector = new Scanner(System.in);

        // leer los datos de entrada
        System.out.println("Coordenadas del primer punto: ");
        System.out.print("x1 ? ");
        double x1 = lector.nextDouble();
        System.out.print("y2 ? ");
        double y1 = lector.nextDouble();
        
        System.out.println("Coordenadas del segundo punto: ");
        System.out.print("x2 ? ");
        double x2 = lector.nextDouble();
        System.out.print("y2 ? ");
        double y2 = lector.nextDouble();

        // calcular la distancia entre los puntos
        double distancia = Math.sqrt(Math.pow((y2 - y1), 2) + Math.pow((x2 - x1), 2));
        
        // salidad
        System.out.println("La distancia entre los puntos (" + x1 + ", " + y1 + ") y (" + x2 + ", " + y2 + ") es: " + distancia);

             
       
        
    }
}
