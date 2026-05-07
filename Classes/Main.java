package Classes;
public class Main {
    public static void main(String[] args) {

        Biblioteca biblioteca = new Biblioteca();
        //categorias para el llibro
        String[] categoriesDisponibles = {
            "Novel·la",
            "Història",
            "Ciència",
            "Infantil",
            "Altres"
        };

        // 
        Libre llibre1 = new Libre("1984", "George Orwell", categoriesDisponibles[0]);
        Libre llibre2 = new Libre("El petit príncep", "Saint-Exupéry", categoriesDisponibles[3]);

        biblioteca.afegirLlibre(llibre1);
        biblioteca.afegirLlibre(llibre2);

        Usuari usuari = new Usuari("Carla");
        GestorBiblioteca gestor = new GestorBiblioteca();

        gestor.prestarLlibre(usuari, llibre1);
    }
}