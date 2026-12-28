package si.prodriver.persistence.repository;

import si.prodriver.persistence.model.ServisPodatki;

import io.quarkus.hibernate.orm.panache.PanacheRepositoryBase;
import jakarta.enterprise.context.ApplicationScoped;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@ApplicationScoped
public class ServisRepozitorij
        implements PanacheRepositoryBase<ServisPodatki, UUID> {

    public List<ServisPodatki> najdiVse(UUID avtoId) {
        return find("avtoId", avtoId).list();
    }


    public Optional<ServisPodatki> najdiPoId(UUID avtoId, UUID servisId) {
        return find("avtoId = ?1 and id = ?2", avtoId, servisId)
                .firstResultOptional();
    }

    public void shrani(ServisPodatki servis) {
        getEntityManager().merge(servis);
    }

    public boolean izbrisi(UUID avtoId, UUID servisId) {
        long izbrisanih = delete(
                "avtoId = ?1 and id = ?2",
                avtoId,
                servisId
        );

        return izbrisanih > 0;
    }
}