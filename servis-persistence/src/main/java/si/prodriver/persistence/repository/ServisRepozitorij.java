package si.prodriver.persistence.repository;

import si.prodriver.persistence.model.ServisPodatki;

import jakarta.enterprise.context.ApplicationScoped;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;

@ApplicationScoped
public class ServisRepozitorij {

    // Ključ je ID avtomobila, vrednost pa seznam njegovih servisov.
    private final ConcurrentHashMap<UUID, List<ServisPodatki>> servisi =
            new ConcurrentHashMap<>();

    public List<ServisPodatki> najdiVse(UUID avtoId) {
        List<ServisPodatki> seznam = servisi.get(avtoId);

        if (seznam == null) {
            return new ArrayList<>();
        }

        synchronized (seznam) {
            return new ArrayList<>(seznam);
        }
    }

    public Optional<ServisPodatki> najdiPoId(UUID avtoId, UUID servisId) {
        List<ServisPodatki> seznam = servisi.get(avtoId);

        if (seznam == null) {
            return Optional.empty();
        }

        synchronized (seznam) {
            return seznam.stream()
                    .filter(servis -> servis.getId().equals(servisId))
                    .findFirst();
        }
    }

    public void shrani(ServisPodatki servis) {
        List<ServisPodatki> seznam = servisi.computeIfAbsent(
                servis.getAvtoId(),
                kljuc -> new ArrayList<>()
        );

        synchronized (seznam) {
            seznam.removeIf(
                    obstojeci -> obstojeci.getId().equals(servis.getId())
            );

            seznam.add(servis);
        }
    }

    public boolean izbrisi(UUID avtoId, UUID servisId) {
        List<ServisPodatki> seznam = servisi.get(avtoId);

        if (seznam == null) {
            return false;
        }

        synchronized (seznam) {
            return seznam.removeIf(
                    servis -> servis.getId().equals(servisId)
            );
        }
    }
}
