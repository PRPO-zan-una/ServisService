package si.prodriver.api;

import si.prodriver.api.model.Servis;
import si.prodriver.api.model.ServisInput;

import jakarta.enterprise.context.ApplicationScoped;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotNull;

import java.util.List;
import java.util.UUID;

/**
 * REST resource implementing the generated Servis API contract.
 * Business logic should be delegated to the servis-services module.
 */
@ApplicationScoped
public class ServisVir implements ServisApi {

    @Override
    public List<Servis> getServisi(UUID uporabnikId, UUID avtoId) {
        // TODO: Delegate to the service layer.
        throw new UnsupportedOperationException("Servis retrieval is not implemented yet");
    }

    @Override
    public Servis createServis(
            UUID uporabnikId,
            UUID avtoId,
            @Valid @NotNull ServisInput servisInput) {
        // TODO: Delegate to the service layer.
        throw new UnsupportedOperationException("Servis creation is not implemented yet");
    }
}
