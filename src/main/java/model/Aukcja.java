package model;
import java.math.BigDecimal;
import java.time.Instant;
import java.util.Objects;

/**
 * Aukcja przechowująca stan, cenę, opis, obecną nawyższą ofertę, zwycięzcę, oraz czas zakończenia.
 */
public class Aukcja {
    private final String id;
    private final String tytul;
    private final String opis;
    private final Kategoria kategoria;
    private final String loginSprzedawcy;
    private final BigDecimal cenaWywolawcza;
    private BigDecimal aktualnaCena;
    private String najwyzszaOfertaAutor;
    private String zwyciezca;
    private final Instant czasZakonczenia;
    private StatusAukcji status;

    public Aukcja(String id, String tytul,String opis, Kategoria kategoria, String loginSprzedawcy, BigDecimal cenaWywolawcza, Instant czasZakonczenia){
        this.id = Objects.requireNonNull(id, "id nie może być puste");
        this.tytul = Objects.requireNonNull(tytul, "tytul nie może być pusty");
        this.opis = opis == null ? "" : opis;
        this.kategoria = Objects.requireNonNull(kategoria, "kategoria nie może być pusta");
        this.loginSprzedawcy = Objects.requireNonNull(loginSprzedawcy, "login sprzedawcy nie może być pusty");
        this.cenaWywolawcza = Objects.requireNonNull(cenaWywolawcza, "cena wywolawcza nie może być pusta");
        this.czasZakonczenia = Objects.requireNonNull(czasZakonczenia, "czas zakonczenia nie może być pusty");

        if (cenaWywolawcza.compareTo(BigDecimal.ZERO) <= 0) {
            throw new IllegalArgumentException("Cena wywoławcza musi być większa od zera");
        }

        this.aktualnaCena = cenaWywolawcza;
        this.status = StatusAukcji.AKTYWNA;
    }

    public String pobierzId() {
        return id;
    }
    public String pobierzTytul() {
        return tytul;
    }
    public String pobierzOpis() {
        return opis;
    }
    public Kategoria pobierzKategorie() {
        return kategoria;
    }
    public String pobierzLoginSprzedawcy() {
        return loginSprzedawcy;
    }
    public BigDecimal pobierzCenaWywolawcza() {
        return cenaWywolawcza;
    }
    public BigDecimal pobierzAktualnaCene() {
        return aktualnaCena;
    }
    public String pobierzNajwyzszaOfertaAutor() {
        return najwyzszaOfertaAutor;
    }
    public String pobierzZwyciezce() {
        return zwyciezca;
    }
    public Instant pobierzCzasZakonczenia() {
        return czasZakonczenia;
    }
    public StatusAukcji pobierzStatus() {
        return status;
    }
    public boolean czyAktywna(Instant teraz) {
        Objects.requireNonNull(teraz, "teraz nie może być null");
        return status == StatusAukcji.AKTYWNA && teraz.isBefore(czasZakonczenia);
    }
    public void przyjmijOferte(String licytujacy, BigDecimal kwota, Instant teraz) {
        Objects.requireNonNull(licytujacy, "licytujacy nie może być null");
        Objects.requireNonNull(kwota, "kwota nie może być null");
        Objects.requireNonNull(teraz, "teraz nie może być null");

        if (!czyAktywna(teraz)) {
            throw new IllegalStateException("Aukcja nie jest aktywna");
        }
        if (licytujacy.equals(loginSprzedawcy)) {
            throw new IllegalArgumentException("Nie można licytować własnej aukcji");
        }
        if (kwota.compareTo(aktualnaCena) <= 0) {
            throw new IllegalArgumentException("Oferta musi być wyższa od aktualnej ceny");
        }

        this.aktualnaCena = kwota;
        this.najwyzszaOfertaAutor = licytujacy;
    }
    public void zamknijAukcje() {
        if (status == StatusAukcji.AKTYWNA) {
            this.status = StatusAukcji.ZAKONCZONA;
            this.zwyciezca = najwyzszaOfertaAutor;
        }
    }
    public void anulujAukcje() {
        if (status == StatusAukcji.AKTYWNA) {
            this.status = StatusAukcji.ANULOWANA;
        }
    }
}

