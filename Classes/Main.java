package Classes;

public class Main{
    public static void main(String[] args) {
        Biblioteca biblioteca = new Biblioteca();
        Libre llibre1 = new Libre("1984", "George Orwell");
        Libre llibre2 = new Libre("El petit príncep", "Antoine de Saint-Exupéry");

        biblioteca.afegirLlibre(llibre1);
        biblioteca.afegirLlibre(llibre2);

        Usuari usuari = new Usuari("Carla");
        GestorBiblioteca gestor = new GestorBiblioteca();

        gestor.prestarLlibre(usuari, llibre1);
    }
}
