package problema1;

public class uno {
    public static void main(String[] args) {
        double suma = 0;
        int numero = 1000;
        for (int i = 1; i < numero; i++) {
            if (i % 3 == 0 || i % 5 == 0) {
                suma += i;
            }
        }
        System.out.println("La suma de los multiplos de 3 y 5 menores de " + numero + " es: " + suma);
    }
}
