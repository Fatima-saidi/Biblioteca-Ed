package Classes;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
public class GestorBiblioteca {
private List<Prestec> prestecs;
public GestorBiblioteca() {
this.prestecs = new ArrayList<>();
}
public void prestarLlibre(Usuari usuari, Libre llibre) {
    // cambiar cosas
    // si es null da error
      if (llibre == null) {
        System.out.println("Llibre puede ser null");
        return;
    }
        // si esta presatt le sale que esta presatt
         if (llibre.esPrestat()) {
        System.out.println("El llibre ja està prestat");
        return;
    }
        if (!llibre.esPrestat()) {
        llibre.prestar();
        Prestec prestec = new Prestec(usuari, llibre, LocalDate.now());
        prestecs.add(prestec);
        usuari.afegirLlibre(llibre);
        System.out.println(usuari.getNom() + " ha agafat el llibre: " + llibre.getTitol());
        } else {
        System.out.println("Aquest llibre ja està prestat.");
        }
}
}
