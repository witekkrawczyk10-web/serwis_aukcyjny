package model;
import java.util.Objects;

public class Kategoria {
    private final String id;
    private String nazwa;

    /**
     * Kategoria, do której przypisana jest aukcja
     * @param id
     * @param nazwa
     */
    public Kategoria(String id, String nazwa){
        this.id = Objects.requireNonNull(id, "id nie może być puste");
        ustawNazwe(nazwa);
    }
    public String pobierzId(){
        return id;
    }
    public String pobierzNazwe(){
        return nazwa;
    }
    public void ustawNazwe(String nazwa){
        if (nazwa == null || nazwa.isBlack()) {
            throw new IllegalArgumentException("Nazwa kategorii nie może być pusta");
        }
    }
}
