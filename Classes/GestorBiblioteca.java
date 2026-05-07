package Classes;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class GestorBiblioteca {
    private List<Prestec> prestecs;
    //comptador total de llibres prestats
    private int totalPrestecs;

    private int novelLa;
    private int historia;
    private int ciencia;
    private int infantil;
    private int altres;

//iniciarlos
    public GestorBiblioteca() {
        this.prestecs = new ArrayList<>();
        
        this.totalPrestecs = 0;

        this.novelLa = 0;
        this.historia = 0;
        this.ciencia = 0;
        this.infantil = 0;
        this.altres = 0;
    }


public void prestarLlibre(Usuari usuari, Libre llibre) {
    //Comprova si el llibre està disponible
        if (!llibre.esPrestat()) {
    //llibre passa a estar ocupat
            llibre.prestar();
            //guarda si lo tiene 
            Prestec prestec = new Prestec(usuari, llibre, LocalDate.now());
            prestecs.add(prestec);
            //añadir el llibre a l'usuario
            usuari.afegirLlibre(llibre);

            totalPrestecs++;

            // cojemos las categorias
            String cat = llibre.getCategoria();

            if (cat.equalsIgnoreCase("Novel·la")) {
                novelLa++;
            } else if (cat.equalsIgnoreCase("Història")) {
                historia++;
            } else if (cat.equalsIgnoreCase("Ciència")) {
                ciencia++;
            } else if (cat.equalsIgnoreCase("Infantil")) {
                infantil++;
            }else {
                altres++;
            }

            System.out.println(usuari.getNom() +
                    " ha agafat el llibre: " + llibre.getTitol());

        } else {
            System.out.println("Aquest llibre ja està prestat.");
        }
    }

 public void mostrarEstadistiques() {
        System.out.println("Total préstecs: " + totalPrestecs);
        System.out.println("Novel·la: " + novelLa);
        System.out.println("Història: " + historia);
        System.out.println("Ciència: " + ciencia);
        System.out.println("Infantil: " + infantil);
        System.out.println("Altres: " + altres);
    }
}