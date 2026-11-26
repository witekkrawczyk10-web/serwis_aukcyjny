package model;
import java.math.BigDecimal;
import java.util.Collections;
import java.util.List;
import java.util.Objects;

/**
 * Podsumowanie zakończonych aukcji dla pojedynczej kategorii.
 */
public class WierszRaportuKategorii {
    private final String nazwaKategorii;
    private final long liczbaZakonczonych;
    private final BigDecimal lacznaWartosc;

    public WierszRaportuKategorii(String nazwaKategorii, long liczbaZakonczonych, BigDecimal lacznaWartosc){
        this.nazwaKategorii = Objects.requireNonNull(nazwaKategorii, "nazwa kategorii nie może być pusta");
        this.liczbaZakonczonych = liczbaZakonczonych;
        this.lacznaWartosc = Objects.requireNonNull(lacznaWartosc, "łaczna wartosc nie może być pusta");
    }

    public String pobierzNazweKategorii() {
        return nazwaKategorii;
    }
    public long pobierzLiczbeZakonczonych() {
        return liczbaZakonczonych;
    }
    public BigDecimal pobierzLacznaWartosc() {
        return lacznaWartosc;
    }
}
