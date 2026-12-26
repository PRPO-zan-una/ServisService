package si.prodriver.api;

import si.prodriver.services.exception.ServisNeObstajaException;

import jakarta.ws.rs.core.Response;
import jakarta.ws.rs.ext.ExceptionMapper;
import jakarta.ws.rs.ext.Provider;

@Provider
public class ServisNeObstajaMapper
        implements ExceptionMapper<ServisNeObstajaException> {

    @Override
    public Response toResponse(ServisNeObstajaException izjema) {
        NapakaOdgovor napaka = new NapakaOdgovor(
                404,
                "Not Found",
                izjema.getMessage()
        );

        return Response.status(Response.Status.NOT_FOUND)
                .entity(napaka)
                .build();
    }
}