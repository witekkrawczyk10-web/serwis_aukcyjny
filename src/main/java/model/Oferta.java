package model;
import java.math.BigDecimal;
import java.time.Instant;
import java.util.Objects;

/**
 * Pojedyncza oferta złożóna w licytacji aukcji
 */
public class Oferta {
    private final String id;
    private final String idAukcji;
    private final String loginLicytujacego;
    private final BigDecimal kwota;
    private final Instant znacznikCzasu;

    public Oferta(String id, String idAukcji, String loginLicytujacego, BigDecimal kwota, Instant znacznikCzasu){
        this.id = Objects.requireNonNull(id, "id nie może być puste");
        this.idAukcji = Objects.requireNonNull(idAukcji, "id aukcji nie może być puste");
        this.loginLicytujacego = Objects.requireNonNull(loginLicytujacego, "login licytujacego nie może być pusty");
        this.kwota = Objects.requireNonNull(kwota, "kwota nie może być pusta");
        this.znacznikCzasu = Objects.requireNonNull(znacznikCzasu, "znacznik czasu nie może być pusty");

        if (kwota.compareTo(BigDecimal.ZERO) <= 0) {
            throw new IllegalArgumentException("Kwota oferty musi być większa od zera");
        }
    }
    public String pobierzId() {
        return id;
    }
    public String pobierzIdAukcji() {
        return idAukcji;
    }
    public String pobierzLoginLicytujacego() {
        return loginLicytujacego;
    }
    public BigDecimal pobierzKwota() {
        return kwota;
    }
    public Instant pobierzZnacznikCzasu() {
        return znacznikCzasu;
    }
}
