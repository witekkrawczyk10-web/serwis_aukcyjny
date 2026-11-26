package model;
import java.util.Objects;

/**
 * Reprezentuje konto użytkownika/administratora
 */
public class Uzytkownik {
    private final String id;
    private final String login;
    private String hasloHash;
    private final Rola rola;
    private boolean zablokowany;

    public Uzytkownik(String id, String login, String hasloHash, Rola rola, boolean zablokowany) {
        this.id = Objects.requireNonNull(id, "Id nie może być puste");
        this.login = Objects.requireNonNull(login, "login nie może być pusty");
        this.hasloHash = Objects.requireNonNull(hasloHash, "hasło nie może być puste");
        this.rola = Objects.requireNonNull(rola, "rola nie może być pusta");
        this.zablokowany = zablokowany;
    }

    public String pobierzId() {
        return id;
    }
    public String pobierzLogin() {
        return login;
    }
    public String pobierzHasloHash() {
        return hasloHash;
    }
    public void ustawHasloHash() {
        this.hasloHash = Objects.requireNonNull(hasloHash, "Hash nie może być puste");
    }
    public Rola pobierzRole() {
        return rola;
    }
    public boolean czyZablokowany() {
        return zablokowany;
    }
    public void ustawZablokowany(boolean zablokowany) {
        this.zablokowany = zablokowany;
    }
    public boolean zweryfikujHaslo(String podanyHash) {
        return hasloHash.equals(podanyHash);
    }
}

