import java.util.Scanner;

public class test {
    public static void main(String[] args){

        //definiendo variables
        int num1;
        int num2;
        int suma;

        //scaner para poder ingresar datos por teclado
        Scanner scan = new Scanner(System.in);

        System.out.println("ingresa dos numeros para sumarlos");

        //asignar valores ingreados por teclado a cada variabla
        num1 = scan.nextInt();
        num2 = scan.nextInt();

        //creamos variable SUMA y guardamos en ella el resultado
        suma = num1 + num2;

        //mostramos la salida por consola
        System.out.println("La suma es: " + suma);
    }

}
