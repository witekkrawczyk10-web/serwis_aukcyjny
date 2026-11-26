package model;
import java.util.Collections;
import java.util.List;
import java.util.Objects;

/**
 * Zbiorczy raport dla administratora.
 */
public class RaportAdministratora {
    private final List<WierszRaportuKategorii> zestawienieWgKategorii;
    private final List<Aukcja> top5Najdrozszych;

    public RaportAdministratora(
            List<WierszRaportuKategorii> zestawienieWgKategorii,
            List<Aukcja> top5Najdrozszych
    ) {
        this.zestawienieWgKategorii = List.copyOf(Objects.requireNonNull(zestawienieWgKategorii, "zestawienieWgKategorii nie może być null"));
        this.top5Najdrozszych = List.copyOf(Objects.requireNonNull(top5Najdrozszych, "top5Najdrozszych nie może być null"));
    }

    public List<WierszRaportuKategorii> pobierzZestawienieWgKategorii() {
        return Collections.unmodifiableList(zestawienieWgKategorii);
    }

    public List<Aukcja> pobierzTop5Najdrozszych() {
        return Collections.unmodifiableList(top5Najdrozszych);
    }
}
