package Classes;

import java.util.ArrayList;
import java.util.List;
public class Biblioteca {
private List<Libre> llibres;
public Biblioteca() {
this.llibres = new ArrayList<>();
}
public void afegirLlibre(Libre llibre) { llibres.add(llibre); }
public Libre buscarLlibre(String titol) {
for (Libre llibre : llibres) {
if (llibre.getTitol().equalsIgnoreCase(titol)) {
return llibre;
}
}
return null;
}
public List<Libre> getLlibres() { return llibres; }
//llistar llibros 
public void llistarLlibres() {
    // si  jo tiene ningun llubro sale vacio 
    if (llibres.isEmpty()) {
        System.out.println("No hi ha llibres");
    } else
        //si hay sale una llista con lo que hay 
        {
        for (Libre l : llibres) {
            System.out.println(l);
        }
    }
}
}