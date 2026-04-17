package Classes;

import java.util.ArrayList;
import java.util.List;
    
public class Usuari {
private String nom;
private List<Libre> llibresPrestats;
public Usuari(String nom) {
this.nom = nom;
this.llibresPrestats = new ArrayList<>();
}
public String getNom() { return nom; }
public List<Libre> getLlibresPrestats() { return llibresPrestats; }
public void afegirLlibre(Libre llibre) { llibresPrestats.add(llibre); }
public void retornarLlibre(Libre llibre) { llibresPrestats.remove(llibre); }
}
