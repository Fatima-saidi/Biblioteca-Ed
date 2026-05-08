package Classes;

import java.time.LocalDate;

public class Prestec {
    private Usuari usuari;
    private Libre llibre;
    private LocalDate dataPrestec;
    private LocalDate dataRetorn;

    public Prestec(Usuari usuari, Libre llibre, LocalDate dataPrestec) {
        this.usuari = usuari;
        this.llibre = llibre;
        this.dataPrestec = dataPrestec;
        this.dataRetorn = dataPrestec.plusWeeks(2);
    }

    public Usuari getUsuari() { return usuari; }
    public Libre getLlibre() { return llibre; }
    public LocalDate getDataRetorn() { return dataRetorn; }
}
