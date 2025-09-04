import java.util.Random;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

//Ejercicio 1: Genera 100 numeros entre 1 a 200 de manera aleatoria
        Random ale=new Random ();
        int n3, i, j=0;
        for (i=1; i<=100; i++){
            n3=ale.nextInt((200-1)+1)+1;
            System.out.println(n3);
            j=n3+j;
        }
        System.out.println("La suma de esos 100 números es:"+j);
// Generar 100 numero aleatorios entre 1-200 y cuanto es la suma de los pares e impares
        Random al=new Random ();
        int n1, m, pares=0, impares=0;
        for (m=1; m<=100; m++){
            n3=al.nextInt((200-1)+1)+1;
            System.out.println(n3);
            if (n3%2==0){
                pares=n3+pares;

            }else if (n3%21!=0){
                impares=n3+impares;
            }
        }
        System.out.println("La suma de los pares es:" + pares);
        System.out.println("La suma de los impares es:" + impares);
    }
}