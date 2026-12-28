package si.prodriver.api;

import jakarta.validation.ConstraintViolationException;
import jakarta.ws.rs.core.Response;
import jakarta.ws.rs.ext.ExceptionMapper;
import jakarta.ws.rs.ext.Provider;

import java.util.stream.Collectors;

@Provider
public class ValidacijaMapper
        implements ExceptionMapper<ConstraintViolationException> {

    @Override
    public Response toResponse(ConstraintViolationException izjema) {

        String sporocilo = izjema.getConstraintViolations()
                .stream()
                .map(krsitev -> krsitev.getPropertyPath()
                        + ": " + krsitev.getMessage())
                .collect(Collectors.joining("; "));

        if (sporocilo.isBlank()) {
            sporocilo = "Vhodni podatki niso veljavni.";
        }

        NapakaOdgovor napaka = new NapakaOdgovor(
                400,
                "Bad Request",
                sporocilo
        );

        return Response.status(Response.Status.BAD_REQUEST)
                .entity(napaka)
                .build();
    }
}