package si.prodriver.api;

import si.prodriver.api.model.Servis;
import si.prodriver.api.model.ServisInput;
import java.util.UUID;

import jakarta.ws.rs.*;
import jakarta.ws.rs.core.Response;
import org.jboss.resteasy.reactive.ResponseStatus;



import java.io.InputStream;
import java.util.Map;
import java.util.List;
import jakarta.validation.constraints.*;
import jakarta.validation.Valid;


@Path("/uporabnik/{uporabnikId}/avto/{avtoId}/servis")
@jakarta.annotation.Generated(value = "org.openapitools.codegen.languages.JavaJAXRSSpecServerCodegen", date = "2026-12-20T13:36:33.846972900+01:00[Europe/Budapest]", comments = "Generator version: 7.26.0")
public interface ServisApi {

    @POST
    @Consumes({ "application/json" })
    @Produces({ "application/json" })
    @ResponseStatus(201)
    Servis createServis(@PathParam("uporabnikId") UUID uporabnikId
,@PathParam("avtoId") UUID avtoId
,@Valid @NotNull ServisInput servisInput
);


    @GET
    @Produces({ "application/json" })
    @ResponseStatus(200)
    List<Servis> getServisi(@PathParam("uporabnikId") UUID uporabnikId
,@PathParam("avtoId") UUID avtoId
);

}
