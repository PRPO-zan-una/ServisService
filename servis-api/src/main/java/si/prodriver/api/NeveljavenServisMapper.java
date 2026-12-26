package si.prodriver.api;

import si.prodriver.services.exception.NeveljavenServisException;

import jakarta.ws.rs.core.Response;
import jakarta.ws.rs.ext.ExceptionMapper;
import jakarta.ws.rs.ext.Provider;

@Provider
public class NeveljavenServisMapper
        implements ExceptionMapper<NeveljavenServisException> {

    @Override
    public Response toResponse(NeveljavenServisException izjema) {
        NapakaOdgovor napaka = new NapakaOdgovor(
                400,
                "Bad Request",
                izjema.getMessage()
        );

        return Response.status(Response.Status.BAD_REQUEST)
                .entity(napaka)
                .build();
    }
}