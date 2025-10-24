import java.util.Scanner;

public class Ejercicio10 {
    public static void main(String[] args) throws Exception {
        try (Scanner sc = new Scanner(System.in)) {
            int num = 0, i = 0, media = 0, suma = 0;
            System.out.println("Introduzca numeros para hacer la media(Introduzca un negativo para parar) ");
            num = sc.nextInt();
           while (num > 0) { 
               suma += num;
               i++;

               num = sc.nextInt();
           }
            if (i > 0) {
                media = suma / i;
            }
            System.out.println("La media de los numeros es: " + media);
        }
    }
}
