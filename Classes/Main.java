package Classes;

import java.util.Scanner;

public class Main{
    
    public  static void opciones(){
        Scanner teclat = new Scanner(System.in);
        // el usuario le sale opciones que poner 
        System.out.println("Selecciona una opcion de aquestas");
        System.out.println("\t 1. Llistar llibres");
        System.out.println("\t  2. Prestar llibre");
        System.out.println("\t  3. Buscar llibre");
        System.out.println("\t 4. Afegir llibre");
        System.out.println("\t 0. Sortir");
        int num=teclat.nextInt();
        

        switch (num) {
            case 1:
                for (Libre l : llibres) {
                System.out.println(l);
                }   
            break;

            case 2:
                for (Libre l : llibres) {
                System.out.println(l);
                }   
            break;

            case 3:
                for (Libre l : llibres) {
                System.out.println(l);
                }   
            break;
        
            default:
                System.out.println("No has seliccionat ningun opcio");
                break;
        }
    }
public static void main(String[] args) {
  

Biblioteca biblioteca = new Biblioteca();
Libre llibre1 = new Libre("1984", "George Orwell");
Libre llibre2 = new Libre("El petit príncep", "Antoine de Saint-Exupéry");
biblioteca.afegirLlibre(llibre1);
biblioteca.afegirLlibre(llibre2);
Usuari usuari = new Usuari("Carla");
GestorBiblioteca gestor = new GestorBiblioteca();
gestor.prestarLlibre(usuari, llibre1);
opciones();
}
}
