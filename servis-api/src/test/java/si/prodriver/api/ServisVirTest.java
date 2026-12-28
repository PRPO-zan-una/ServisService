
package si.prodriver.api;

import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.*;

import java.time.LocalDate;
import java.util.HashMap;
import java.util.Map;
import java.util.UUID;

import org.junit.jupiter.api.Test;

import io.quarkus.test.junit.QuarkusTest;
import io.restassured.http.ContentType;

@QuarkusTest
class ServisVirTest {

    // POMOŽNA METODA ZA PRIPRAVO SERVISNIH PODATKOV
    private Map<String, Object> veljavenServis() {
        Map<String, Object> servis = new HashMap<>();

        servis.put("servisNaKm", 145000);
        servis.put("opravljenDne", LocalDate.now().minusDays(30).toString());
        servis.put("vrstaOlja", "5W-30");

        servis.put("oljeVMotorju", true);
        servis.put("oljeVMenjalniku", false);
        servis.put("zavornaTekocina", false);
        servis.put("filterOlja", true);
        servis.put("filterZrakaMotorja", true);
        servis.put("filterGoriva", false);
        servis.put("filterZrakaKabine", true);
        servis.put("svecke", false);
        servis.put("zavoreSpredaj", false);
        servis.put("zavoreZadaj", false);
        servis.put("zobatiJermen", false);
        servis.put("klinastiJermen", false);
        servis.put("tekocinaZaStekla", true);
        servis.put("hladilnaTekocina", false);

        servis.put("opomba", "Redni servis vozila.");
        servis.put("naslednjiServisKm", 160000);
        servis.put("naslednjiServisDatum",
                LocalDate.now().plusDays(335).toString());
        servis.put("servisOpravil", "Avtoservis Novak");
        servis.put("strosek", 189.90);

        return servis;
    }

    // USTVARJANJE SERVISNIH ZAPISOV

    @Test
    void uspesnoUstvarjanjeServisaVrne201() {
        UUID uporabnikId = UUID.randomUUID();
        UUID avtoId = UUID.randomUUID();

        given()
                .contentType(ContentType.JSON)
                .body(veljavenServis())
        .when()
                .post("/uporabnik/" + uporabnikId + "/avto/" + avtoId + "/servis")
        .then()
                .statusCode(201)
                .body("id", notNullValue())
                .body("servisNaKm", equalTo(145000))
                .body("vrstaOlja", equalTo("5W-30"))
                .body("oljeVMotorju", equalTo(true))
                .body("strosek", equalTo(189.90f));
    }

    @Test
    void ustvarjanjeServisaZNeobveznimiPoljiKotNullVrne201() {
        UUID uporabnikId = UUID.randomUUID();
        UUID avtoId = UUID.randomUUID();

        Map<String, Object> servis = veljavenServis();
        servis.put("opomba", null);
        servis.put("naslednjiServisKm", null);
        servis.put("naslednjiServisDatum", null);
        servis.put("servisOpravil", null);
        servis.put("strosek", null);

        given()
                .contentType(ContentType.JSON)
                .body(servis)
        .when()
                .post("/uporabnik/" + uporabnikId + "/avto/" + avtoId + "/servis")
        .then()
                .statusCode(201)
                .body("id", notNullValue())
                .body("opomba", nullValue())
                .body("naslednjiServisKm", nullValue())
                .body("naslednjiServisDatum", nullValue())
                .body("strosek", nullValue());
    }

    @Test
    void ustvarjanjeServisaZNicelnoKilometrinoVrne201() {
        UUID uporabnikId = UUID.randomUUID();
        UUID avtoId = UUID.randomUUID();

        Map<String, Object> servis = veljavenServis();
        servis.put("servisNaKm", 0);

        given()
                .contentType(ContentType.JSON)
                .body(servis)
        .when()
                .post("/uporabnik/" + uporabnikId + "/avto/" + avtoId + "/servis")
        .then()
                .statusCode(201)
                .body("servisNaKm", equalTo(0));
    }

    @Test
    void negativnaKilometrinaServisaVrne400() {
        UUID uporabnikId = UUID.randomUUID();
        UUID avtoId = UUID.randomUUID();

        Map<String, Object> servis = veljavenServis();
        servis.put("servisNaKm", -1);

        given()
                .contentType(ContentType.JSON)
                .body(servis)
        .when()
                .post("/uporabnik/" + uporabnikId + "/avto/" + avtoId + "/servis")
        .then()
                .statusCode(400);
    }

    @Test
    void manjkajociDatumServisaVrne400() {
        UUID uporabnikId = UUID.randomUUID();
        UUID avtoId = UUID.randomUUID();

        Map<String, Object> servis = veljavenServis();
        servis.remove("opravljenDne");

        given()
                .contentType(ContentType.JSON)
                .body(servis)
        .when()
                .post("/uporabnik/" + uporabnikId + "/avto/" + avtoId + "/servis")
        .then()
                .statusCode(400);
    }

    @Test
    void praznaVrstaOljaVrne400() {
        UUID uporabnikId = UUID.randomUUID();
        UUID avtoId = UUID.randomUUID();

        Map<String, Object> servis = veljavenServis();
        servis.put("vrstaOlja", " ");

        given()
                .contentType(ContentType.JSON)
                .body(servis)
        .when()
                .post("/uporabnik/" + uporabnikId + "/avto/" + avtoId + "/servis")
        .then()
                .statusCode(400);
    }

    @Test
    void manjkajocePodatkiOServisnihDelihVrne400() {
        UUID uporabnikId = UUID.randomUUID();
        UUID avtoId = UUID.randomUUID();

        Map<String, Object> servis = veljavenServis();
        servis.remove("filterOlja");

        given()
                .contentType(ContentType.JSON)
                .body(servis)
        .when()
                .post("/uporabnik/" + uporabnikId + "/avto/" + avtoId + "/servis")
        .then()
                .statusCode(400);
    }

    @Test
    void negativenStrosekServisaVrne400() {
        UUID uporabnikId = UUID.randomUUID();
        UUID avtoId = UUID.randomUUID();

        Map<String, Object> servis = veljavenServis();
        servis.put("strosek", -10.0);

        given()
                .contentType(ContentType.JSON)
                .body(servis)
        .when()
                .post("/uporabnik/" + uporabnikId + "/avto/" + avtoId + "/servis")
        .then()
                .statusCode(400);
    }

    @Test
    void negativnaKilometrinaNaslednjegaServisaVrne400() {
        UUID uporabnikId = UUID.randomUUID();
        UUID avtoId = UUID.randomUUID();

        Map<String, Object> servis = veljavenServis();
        servis.put("naslednjiServisKm", -1);

        given()
                .contentType(ContentType.JSON)
                .body(servis)
        .when()
                .post("/uporabnik/" + uporabnikId + "/avto/" + avtoId + "/servis")
        .then()
                .statusCode(400);
    }

    @Test
    void naslednjiServisZManjsoKilometrinoVrne400() {
        UUID uporabnikId = UUID.randomUUID();
        UUID avtoId = UUID.randomUUID();

        Map<String, Object> servis = veljavenServis();
        servis.put("servisNaKm", 150000);
        servis.put("naslednjiServisKm", 140000);

        given()
                .contentType(ContentType.JSON)
                .body(servis)
        .when()
                .post("/uporabnik/" + uporabnikId + "/avto/" + avtoId + "/servis")
        .then()
                .statusCode(400);
    }

    @Test
    void naslednjiServisZDatumomPredOpravljenimServisomVrne400() {
        UUID uporabnikId = UUID.randomUUID();
        UUID avtoId = UUID.randomUUID();

        Map<String, Object> servis = veljavenServis();
        servis.put("opravljenDne", LocalDate.now().toString());
        servis.put("naslednjiServisDatum",
                LocalDate.now().minusDays(1).toString());

        given()
                .contentType(ContentType.JSON)
                .body(servis)
        .when()
                .post("/uporabnik/" + uporabnikId + "/avto/" + avtoId + "/servis")
        .then()
                .statusCode(400);
    }

    // PRIDOBIVANJE SERVISNIH ZAPISOV

    @Test
    void avtomobilBrezServisovVrnePrazenSeznam() {
        UUID uporabnikId = UUID.randomUUID();
        UUID avtoId = UUID.randomUUID();

        given()
        .when()
                .get("/uporabnik/" + uporabnikId + "/avto/" + avtoId + "/servis")
        .then()
                .statusCode(200)
                .body("$", hasSize(0));
    }

    @Test
    void uspesnoPridobivanjeVsehServisovVrneSeznam() {
        UUID uporabnikId = UUID.randomUUID();
        UUID avtoId = UUID.randomUUID();

        given()
                .contentType(ContentType.JSON)
                .body(veljavenServis())
        .when()
                .post("/uporabnik/" + uporabnikId + "/avto/" + avtoId + "/servis")
        .then()
                .statusCode(201);

        Map<String, Object> drugiServis = veljavenServis();
        drugiServis.put("servisNaKm", 150000);

        given()
                .contentType(ContentType.JSON)
                .body(drugiServis)
        .when()
                .post("/uporabnik/" + uporabnikId + "/avto/" + avtoId + "/servis")
        .then()
                .statusCode(201);

        given()
        .when()
                .get("/uporabnik/" + uporabnikId + "/avto/" + avtoId + "/servis")
        .then()
                .statusCode(200)
                .body("$", hasSize(2));
    }

    @Test
    void servisDrugaegaUporabnikaNiViden() {
        UUID uporabnikId = UUID.randomUUID();
        UUID drugUporabnikId = UUID.randomUUID();
        UUID avtoId = UUID.randomUUID();

        given()
                .contentType(ContentType.JSON)
                .body(veljavenServis())
        .when()
                .post("/uporabnik/" + drugUporabnikId + "/avto/" + avtoId + "/servis")
        .then()
                .statusCode(201);

        given()
        .when()
                .get("/uporabnik/" + uporabnikId + "/avto/" + avtoId + "/servis")
        .then()
                .statusCode(200)
                .body("$", hasSize(0));
    }

    @Test
    void neobstojecServisVrne404() {
        UUID uporabnikId = UUID.randomUUID();
        UUID avtoId = UUID.randomUUID();
        UUID servisId = UUID.randomUUID();

        given()
        .when()
                .get("/uporabnik/" + uporabnikId + "/avto/" + avtoId
                        + "/servis/" + servisId)
        .then()
                .statusCode(404);
    }

    @Test
    void uspesnoPridobivanjePosameznegaServisaVrne200() {
        UUID uporabnikId = UUID.randomUUID();
        UUID avtoId = UUID.randomUUID();

        String servisId =
                given()
                        .contentType(ContentType.JSON)
                        .body(veljavenServis())
                .when()
                        .post("/uporabnik/" + uporabnikId + "/avto/" + avtoId + "/servis")
                .then()
                        .statusCode(201)
                        .extract()
                        .path("id");

        given()
        .when()
                .get("/uporabnik/" + uporabnikId + "/avto/" + avtoId
                        + "/servis/" + servisId)
        .then()
                .statusCode(200)
                .body("id", equalTo(servisId))
                .body("servisNaKm", equalTo(145000))
                .body("vrstaOlja", equalTo("5W-30"));
    }

    @Test
    void pridobivanjeServisaDrugegaUporabnikaVrne404() {
        UUID uporabnikId = UUID.randomUUID();
        UUID drugUporabnikId = UUID.randomUUID();
        UUID avtoId = UUID.randomUUID();

        String servisId =
                given()
                        .contentType(ContentType.JSON)
                        .body(veljavenServis())
                .when()
                        .post("/uporabnik/" + drugUporabnikId + "/avto/" + avtoId + "/servis")
                .then()
                        .statusCode(201)
                        .extract()
                        .path("id");

        given()
        .when()
                .get("/uporabnik/" + uporabnikId + "/avto/" + avtoId
                        + "/servis/" + servisId)
        .then()
                .statusCode(404);
    }

    @Test
    void pridobivanjeServisaZNapacnimAvtomVrne404() {
        UUID uporabnikId = UUID.randomUUID();
        UUID avtoId = UUID.randomUUID();
        UUID drugAvtoId = UUID.randomUUID();

        String servisId =
                given()
                        .contentType(ContentType.JSON)
                        .body(veljavenServis())
                .when()
                        .post("/uporabnik/" + uporabnikId + "/avto/" + avtoId + "/servis")
                .then()
                        .statusCode(201)
                        .extract()
                        .path("id");

        given()
        .when()
                .get("/uporabnik/" + uporabnikId + "/avto/" + drugAvtoId
                        + "/servis/" + servisId)
        .then()
                .statusCode(404);
    }

    // POSODABLJANJE SERVISNIH ZAPISOV

    @Test
    void uspesnoPosodabljanjeServisaVrne200() {
        UUID uporabnikId = UUID.randomUUID();
        UUID avtoId = UUID.randomUUID();

        String servisId =
                given()
                        .contentType(ContentType.JSON)
                        .body(veljavenServis())
                .when()
                        .post("/uporabnik/" + uporabnikId + "/avto/" + avtoId + "/servis")
                .then()
                        .statusCode(201)
                        .extract()
                        .path("id");

        Map<String, Object> noviPodatki = veljavenServis();
        noviPodatki.put("servisNaKm", 150000);
        noviPodatki.put("vrstaOlja", "5W-40");
        noviPodatki.put("strosek", 250.50);

        given()
                .contentType(ContentType.JSON)
                .body(noviPodatki)
        .when()
                .put("/uporabnik/" + uporabnikId + "/avto/" + avtoId
                        + "/servis/" + servisId)
        .then()
                .statusCode(200)
                .body("id", equalTo(servisId))
                .body("servisNaKm", equalTo(150000))
                .body("vrstaOlja", equalTo("5W-40"))
                .body("strosek", equalTo(250.50f));

        given()
        .when()
                .get("/uporabnik/" + uporabnikId + "/avto/" + avtoId
                        + "/servis/" + servisId)
        .then()
                .statusCode(200)
                .body("servisNaKm", equalTo(150000))
                .body("vrstaOlja", equalTo("5W-40"));
    }

    @Test
    void posodabljanjeNeobstojecegaServisaVrne404() {
        UUID uporabnikId = UUID.randomUUID();
        UUID avtoId = UUID.randomUUID();
        UUID servisId = UUID.randomUUID();

        given()
                .contentType(ContentType.JSON)
                .body(veljavenServis())
        .when()
                .put("/uporabnik/" + uporabnikId + "/avto/" + avtoId
                        + "/servis/" + servisId)
        .then()
                .statusCode(404);
    }

    @Test
    void posodabljanjeServisaDrugegaUporabnikaVrne404() {
        UUID uporabnikId = UUID.randomUUID();
        UUID drugUporabnikId = UUID.randomUUID();
        UUID avtoId = UUID.randomUUID();

        String servisId =
                given()
                        .contentType(ContentType.JSON)
                        .body(veljavenServis())
                .when()
                        .post("/uporabnik/" + drugUporabnikId + "/avto/" + avtoId + "/servis")
                .then()
                        .statusCode(201)
                        .extract()
                        .path("id");

        Map<String, Object> noviPodatki = veljavenServis();
        noviPodatki.put("servisNaKm", 155000);

        given()
                .contentType(ContentType.JSON)
                .body(noviPodatki)
        .when()
                .put("/uporabnik/" + uporabnikId + "/avto/" + avtoId
                        + "/servis/" + servisId)
        .then()
                .statusCode(404);
    }

    @Test
    void posodabljanjeServisaZNeveljavnimiPodatkiVrne400() {
        UUID uporabnikId = UUID.randomUUID();
        UUID avtoId = UUID.randomUUID();

        String servisId =
                given()
                        .contentType(ContentType.JSON)
                        .body(veljavenServis())
                .when()
                        .post("/uporabnik/" + uporabnikId + "/avto/" + avtoId + "/servis")
                .then()
                        .statusCode(201)
                        .extract()
                        .path("id");

        Map<String, Object> noviPodatki = veljavenServis();
        noviPodatki.put("strosek", -50.0);

        given()
                .contentType(ContentType.JSON)
                .body(noviPodatki)
        .when()
                .put("/uporabnik/" + uporabnikId + "/avto/" + avtoId
                        + "/servis/" + servisId)
        .then()
                .statusCode(400);
    }

    // BRISANJE SERVISNIH ZAPISOV

    @Test
    void uspesnoBrisanjeServisaVrne204() {
        UUID uporabnikId = UUID.randomUUID();
        UUID avtoId = UUID.randomUUID();

        String servisId =
                given()
                        .contentType(ContentType.JSON)
                        .body(veljavenServis())
                .when()
                        .post("/uporabnik/" + uporabnikId + "/avto/" + avtoId + "/servis")
                .then()
                        .statusCode(201)
                        .extract()
                        .path("id");

        given()
        .when()
                .delete("/uporabnik/" + uporabnikId + "/avto/" + avtoId
                        + "/servis/" + servisId)
        .then()
                .statusCode(204);

        given()
        .when()
                .get("/uporabnik/" + uporabnikId + "/avto/" + avtoId
                        + "/servis/" + servisId)
        .then()
                .statusCode(404);
    }

    @Test
    void brisanjeNeobstojecegaServisaVrne404() {
        UUID uporabnikId = UUID.randomUUID();
        UUID avtoId = UUID.randomUUID();
        UUID servisId = UUID.randomUUID();

        given()
        .when()
                .delete("/uporabnik/" + uporabnikId + "/avto/" + avtoId
                        + "/servis/" + servisId)
        .then()
                .statusCode(404);
    }

    @Test
    void brisanjeServisaDrugegaUporabnikaVrne404() {
        UUID uporabnikId = UUID.randomUUID();
        UUID drugUporabnikId = UUID.randomUUID();
        UUID avtoId = UUID.randomUUID();

        String servisId =
                given()
                        .contentType(ContentType.JSON)
                        .body(veljavenServis())
                .when()
                        .post("/uporabnik/" + drugUporabnikId + "/avto/" + avtoId + "/servis")
                .then()
                        .statusCode(201)
                        .extract()
                        .path("id");

        given()
        .when()
                .delete("/uporabnik/" + uporabnikId + "/avto/" + avtoId
                        + "/servis/" + servisId)
        .then()
                .statusCode(404);

        // Preverimo, da servis še vedno pripada prvotnemu uporabniku.
        given()
        .when()
                .get("/uporabnik/" + drugUporabnikId + "/avto/" + avtoId
                        + "/servis/" + servisId)
        .then()
                .statusCode(200);
    }

    // PRIDOBIVANJE STATUSA SERVISA

    @Test
    void avtomobilBrezServisovPriPridobivanjuStatusaVrne404() {
        UUID uporabnikId = UUID.randomUUID();
        UUID avtoId = UUID.randomUUID();

        given()
        .when()
                .get("/uporabnik/" + uporabnikId + "/avto/" + avtoId
                        + "/servis/status")
        .then()
                .statusCode(404);
    }

    @Test
    void servisKiJeZePotrebenVrnePravilenStatus() {
        UUID uporabnikId = UUID.randomUUID();
        UUID avtoId = UUID.randomUUID();

        Map<String, Object> servis = veljavenServis();
        servis.put("servisNaKm", 150000);
        servis.put("naslednjiServisKm", 150000);
        servis.put("naslednjiServisDatum",
                LocalDate.now().minusDays(1).toString());

        given()
                .contentType(ContentType.JSON)
                .body(servis)
        .when()
                .post("/uporabnik/" + uporabnikId + "/avto/" + avtoId + "/servis")
        .then()
                .statusCode(201);

        given()
        .when()
                .get("/uporabnik/" + uporabnikId + "/avto/" + avtoId
                        + "/servis/status")
        .then()
                .statusCode(200)
                .body("trenutniKm", equalTo(150000))
                .body("naslednjiServisKm", equalTo(150000))
                .body("kmDoServisa", equalTo(0))
                .body("servisPoKilometrih", equalTo(true))
                .body("servisPoDatumu", equalTo(true));
    }

    @Test
    void servisKiSeNiPotrebenVrnePravilenStatus() {
        UUID uporabnikId = UUID.randomUUID();
        UUID avtoId = UUID.randomUUID();

        Map<String, Object> servis = veljavenServis();
        servis.put("servisNaKm", 145000);
        servis.put("naslednjiServisKm", 160000);
        servis.put("naslednjiServisDatum",
                LocalDate.now().plusDays(100).toString());

        given()
                .contentType(ContentType.JSON)
                .body(servis)
        .when()
                .post("/uporabnik/" + uporabnikId + "/avto/" + avtoId + "/servis")
        .then()
                .statusCode(201);

        given()
        .when()
                .get("/uporabnik/" + uporabnikId + "/avto/" + avtoId
                        + "/servis/status")
        .then()
                .statusCode(200)
                .body("trenutniKm", equalTo(145000))
                .body("naslednjiServisKm", equalTo(160000))
                .body("kmDoServisa", equalTo(15000))
                .body("servisPoKilometrih", equalTo(false))
                .body("servisPoDatumu", equalTo(false));
    }
}
