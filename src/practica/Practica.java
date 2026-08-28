
package practica;

import java.util.ArrayList;

import java.util.Scanner;

public class Practica {


    public static void main(String[] args) 
    {

               
        ArrayList<Float> listaNumeros = new ArrayList<>();
        

        Scanner datoUsuario = new Scanner(System.in);
        
        String sigue = "y";
        
        while(sigue.equals("y"))
        {
            System.out.println("Que numero deseas calcular? ");

            float numero = datoUsuario.nextFloat();
            datoUsuario.nextLine();
            
            listaNumeros.add(numero);

            System.out.println("Deseas calcular otro numero?y/n ");

            sigue = datoUsuario.next();           
        }
    

        float promedio = Operaciones.promedio(listaNumeros);

        System.out.println("Promedio: " + promedio);
        
        float numMaximo = Operaciones.maximo(listaNumeros);

        System.out.println("Maximo: " + numMaximo);
        
        float numMinimo = Operaciones.minimo(listaNumeros);

        System.out.println("Minimo: " + numMinimo);
    }
}
