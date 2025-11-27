
public class Main {
    public static void main(String[] args) {
        long num = 982000 ;
        long resultado= 0;
       for (long i = 1; i <=982000; i++) {
           if (i % 2 != 0) {
               resultado += i * i;
           }

       }
        System.out.println("La suma de los impares hasta " + num + " es: " + resultado);
       }
    }
