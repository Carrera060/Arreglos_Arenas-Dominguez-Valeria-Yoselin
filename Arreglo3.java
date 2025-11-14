import java.util.Scanner;
public class Arreglo3{
	public static void main (String args[]){
	int arreglo[] = new int[5];
	Scanner sc = new Scanner(System.in);
	 for(int i=0;i<5;i++){
	  System.out.println("Introduzca un número entero: ");
	   arreglo[i]= sc.nextInt();
	  System.out.println("El valor del arreglo es: " + arreglo[i]);
	 }
	}
}