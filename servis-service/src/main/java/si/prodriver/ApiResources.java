package si.prodriver;

import si.prodriver.model.Servis;
import si.prodriver.model.ServisInput;

import java.util.List;
import java.util.UUID;

import jakarta.validation.Valid;
import jakarta.validation.constraints.NotNull;

public class ApiResources implements ServisApi{

    @Override
    public List<Servis> uporabnikUporabnikIdAvtoAvtoIdServisGet(UUID uporabnikId, UUID avtoId) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'uporabnikUporabnikIdAvtoAvtoIdServisGet'");
    }

    @Override
    public Servis uporabnikUporabnikIdAvtoAvtoIdServisPost(UUID uporabnikId, UUID avtoId,
            @Valid @NotNull ServisInput servisInput) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'uporabnikUporabnikIdAvtoAvtoIdServisPost'");
    }
    
}
