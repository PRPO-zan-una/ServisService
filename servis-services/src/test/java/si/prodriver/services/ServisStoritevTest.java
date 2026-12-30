package si.prodriver.services;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.ArgumentCaptor;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import si.prodriver.persistence.model.ServisPodatki;
import si.prodriver.persistence.repository.ServisRepozitorij;
import si.prodriver.services.exception.NeveljavenServisException;
import si.prodriver.services.exception.ServisNeObstajaException;
import si.prodriver.services.model.ServisStatusZapis;
import si.prodriver.services.model.ServisZapis;


@ExtendWith(MockitoExtension.class)
class ServisStoritevTest {

    @Mock
    ServisRepozitorij servisRepozitorij;

    @InjectMocks
    ServisStoritev servisStoritev;

    private UUID uporabnikId;
    private UUID avtoId;

    @BeforeEach
    void nastaviPodatke() {
        uporabnikId = UUID.randomUUID();
        avtoId = UUID.randomUUID();
    }

    @Test
    void ustvariShraniServisInDodeliIdTerLastnistvo() {
        ServisZapis vhod = veljavenServisZapis();

        ServisZapis rezultat = servisStoritev.ustvari(uporabnikId, avtoId, vhod);

        ArgumentCaptor<ServisPodatki> captor =
                ArgumentCaptor.forClass(ServisPodatki.class);
        verify(servisRepozitorij).shrani(captor.capture());

        ServisPodatki shranjeni = captor.getValue();
        assertNotNull(shranjeni.getId());
        assertEquals(uporabnikId, shranjeni.getUporabnikId());
        assertEquals(avtoId, shranjeni.getAvtoId());
        assertEquals(85_000L, shranjeni.getServisNaKm());
        assertEquals(new BigDecimal("250.50"), shranjeni.getStrosek());

        assertEquals(shranjeni.getId(), rezultat.getId());
        assertEquals(uporabnikId, rezultat.getUporabnikId());
        assertEquals(avtoId, rezultat.getAvtoId());
        assertEquals(85_000L, rezultat.getServisNaKm());
        assertEquals("5W-30", rezultat.getVrstaOlja());
    }

    @Test
    void ustvariZavrneNullServis() {
        assertThrows(NeveljavenServisException.class,
                () -> servisStoritev.ustvari(uporabnikId, avtoId, null));

        verifyNoInteractions(servisRepozitorij);
    }

    @Test
    void ustvariZavrneManjkajocoAliNegativnoKilometrino() {
        ServisZapis brezKm = veljavenServisZapis();
        brezKm.setServisNaKm(null);

        ServisZapis negativenKm = veljavenServisZapis();
        negativenKm.setServisNaKm(-1L);

        assertAll(
                () -> assertThrows(NeveljavenServisException.class,
                        () -> servisStoritev.ustvari(uporabnikId, avtoId, brezKm)),
                () -> assertThrows(NeveljavenServisException.class,
                        () -> servisStoritev.ustvari(uporabnikId, avtoId, negativenKm))
        );

        verifyNoInteractions(servisRepozitorij);
    }

    @Test
    void ustvariZavrneManjkajocDatumServisa() {
        ServisZapis zapis = veljavenServisZapis();
        zapis.setOpravljenDne(null);

        assertThrows(NeveljavenServisException.class,
                () -> servisStoritev.ustvari(uporabnikId, avtoId, zapis));

        verifyNoInteractions(servisRepozitorij);
    }

    @Test
    void ustvariZavrneManjkajocoAliPraznoVrstoOlja() {
        ServisZapis brezOlja = veljavenServisZapis();
        brezOlja.setVrstaOlja(null);

        ServisZapis praznoOlje = veljavenServisZapis();
        praznoOlje.setVrstaOlja("  ");

        assertAll(
                () -> assertThrows(NeveljavenServisException.class,
                        () -> servisStoritev.ustvari(uporabnikId, avtoId, brezOlja)),
                () -> assertThrows(NeveljavenServisException.class,
                        () -> servisStoritev.ustvari(uporabnikId, avtoId, praznoOlje))
        );

        verifyNoInteractions(servisRepozitorij);
    }

    @Test
    void ustvariZavrneCeKaterokoliServisnoPoljeNiIzpolnjeno() {
        ServisZapis zapis = veljavenServisZapis();
        zapis.setFilterOlja(null);

        assertThrows(NeveljavenServisException.class,
                () -> servisStoritev.ustvari(uporabnikId, avtoId, zapis));

        verifyNoInteractions(servisRepozitorij);
    }

    @Test
    void ustvariZavrneNegativenStrosek() {
        ServisZapis zapis = veljavenServisZapis();
        zapis.setStrosek(new BigDecimal("-0.01"));

        assertThrows(NeveljavenServisException.class,
                () -> servisStoritev.ustvari(uporabnikId, avtoId, zapis));

        verifyNoInteractions(servisRepozitorij);
    }

    @Test
    void ustvariZavrneNaslednjoKilometrinoManjsoOdTrenutne() {
        ServisZapis zapis = veljavenServisZapis();
        zapis.setNaslednjiServisKm(84_999L);

        assertThrows(NeveljavenServisException.class,
                () -> servisStoritev.ustvari(uporabnikId, avtoId, zapis));

        verifyNoInteractions(servisRepozitorij);
    }

    @Test
    void ustvariZavrneNaslednjiDatumPredOpravljenimServisom() {
        ServisZapis zapis = veljavenServisZapis();
        zapis.setNaslednjiServisDatum(LocalDate.of(2025, 12, 31));

        assertThrows(NeveljavenServisException.class,
                () -> servisStoritev.ustvari(uporabnikId, avtoId, zapis));

        verifyNoInteractions(servisRepozitorij);
    }

    @Test
    void najdiVseVrneSamoZapiseIzbranegaUporabnika() {
        ServisPodatki moj = entiteta(UUID.randomUUID(), uporabnikId, avtoId,
                80_000L, LocalDate.of(2026, 1, 10), 90_000L,
                LocalDate.of(2027, 1, 10), 0L);
        ServisPodatki tuj = entiteta(UUID.randomUUID(), UUID.randomUUID(), avtoId,
                70_000L, LocalDate.of(2026, 1, 9), 80_000L,
                LocalDate.of(2027, 1, 9), 0L);

        when(servisRepozitorij.najdiVse(avtoId)).thenReturn(List.of(moj, tuj));

        List<ServisZapis> rezultat = servisStoritev.najdiVse(uporabnikId, avtoId);

        assertEquals(1, rezultat.size());
        assertEquals(moj.getId(), rezultat.get(0).getId());
        assertEquals(uporabnikId, rezultat.get(0).getUporabnikId());
    }

    @Test
    void najdiPoIdVrneObstojeciServis() {
        UUID servisId = UUID.randomUUID();
        ServisPodatki servis = entiteta(servisId, uporabnikId, avtoId,
                85_000L, LocalDate.of(2026, 1, 10), 100_000L,
                LocalDate.of(2027, 1, 10), 1L);
        when(servisRepozitorij.najdiPoId(avtoId, servisId))
                .thenReturn(Optional.of(servis));

        ServisZapis rezultat =
                servisStoritev.najdiPoId(uporabnikId, avtoId, servisId);

        assertEquals(servisId, rezultat.getId());
        assertEquals(85_000L, rezultat.getServisNaKm());
        assertEquals("5W-30", rezultat.getVrstaOlja());
    }

    @Test
    void najdiPoIdVrzeIzjemoCeServisNeObstaja() {
        UUID servisId = UUID.randomUUID();
        when(servisRepozitorij.najdiPoId(avtoId, servisId))
                .thenReturn(Optional.empty());

        assertThrows(ServisNeObstajaException.class,
                () -> servisStoritev.najdiPoId(uporabnikId, avtoId, servisId));
    }

    @Test
    void najdiPoIdVrzeIzjemoCeServisPripadaDrugemuUporabniku() {
        UUID servisId = UUID.randomUUID();
        ServisPodatki servis = entiteta(servisId, UUID.randomUUID(), avtoId,
                85_000L, LocalDate.of(2026, 1, 10), 100_000L,
                LocalDate.of(2027, 1, 10), 1L);
        when(servisRepozitorij.najdiPoId(avtoId, servisId))
                .thenReturn(Optional.of(servis));

        assertThrows(ServisNeObstajaException.class,
                () -> servisStoritev.najdiPoId(uporabnikId, avtoId, servisId));
    }

    @Test
    void posodobiShraniSpremenjenePodatkeInOhraniIdLastnistvoTerVersion() {
        UUID servisId = UUID.randomUUID();
        ServisPodatki obstojeci = entiteta(servisId, uporabnikId, avtoId,
                80_000L, LocalDate.of(2025, 1, 10), 90_000L,
                LocalDate.of(2026, 1, 10), 7L);
        when(servisRepozitorij.najdiPoId(avtoId, servisId))
                .thenReturn(Optional.of(obstojeci));

        ServisZapis vhod = veljavenServisZapis();
        vhod.setServisNaKm(95_000L);
        vhod.setStrosek(new BigDecimal("300.00"));

        ServisZapis rezultat =
                servisStoritev.posodobi(uporabnikId, avtoId, servisId, vhod);

        ArgumentCaptor<ServisPodatki> captor =
                ArgumentCaptor.forClass(ServisPodatki.class);
        verify(servisRepozitorij).shrani(captor.capture());

        ServisPodatki shranjeni = captor.getValue();
        assertEquals(servisId, shranjeni.getId());
        assertEquals(uporabnikId, shranjeni.getUporabnikId());
        assertEquals(avtoId, shranjeni.getAvtoId());
        assertEquals(7L, shranjeni.getVersion());
        assertEquals(95_000L, shranjeni.getServisNaKm());
        assertEquals(new BigDecimal("300.00"), shranjeni.getStrosek());
        assertEquals(servisId, rezultat.getId());
    }

    @Test
    void posodobiVrzeIzjemoCeServisNeObstaja() {
        UUID servisId = UUID.randomUUID();
        when(servisRepozitorij.najdiPoId(avtoId, servisId))
                .thenReturn(Optional.empty());

        assertThrows(ServisNeObstajaException.class,
                () -> servisStoritev.posodobi(
                        uporabnikId, avtoId, servisId, veljavenServisZapis()));

        verify(servisRepozitorij, never()).shrani(any());
    }

    @Test
    void posodobiZavrneServisDrugegaUporabnika() {
        UUID servisId = UUID.randomUUID();
        ServisPodatki tujServis = entiteta(servisId, UUID.randomUUID(), avtoId,
                80_000L, LocalDate.of(2025, 1, 10), 90_000L,
                LocalDate.of(2026, 1, 10), 1L);
        when(servisRepozitorij.najdiPoId(avtoId, servisId))
                .thenReturn(Optional.of(tujServis));

        assertThrows(ServisNeObstajaException.class,
                () -> servisStoritev.posodobi(
                        uporabnikId, avtoId, servisId, veljavenServisZapis()));

        verify(servisRepozitorij, never()).shrani(any());
    }

    @Test
    void izbrisiOdstraniServisCePripadaUporabniku() {
        UUID servisId = UUID.randomUUID();
        ServisPodatki servis = entiteta(servisId, uporabnikId, avtoId,
                80_000L, LocalDate.of(2025, 1, 10), 90_000L,
                LocalDate.of(2026, 1, 10), 1L);
        when(servisRepozitorij.najdiPoId(avtoId, servisId))
                .thenReturn(Optional.of(servis));

        servisStoritev.izbrisi(uporabnikId, avtoId, servisId);

        verify(servisRepozitorij).izbrisi(avtoId, servisId);
    }

    @Test
    void izbrisiNeDovoliBrisanjaServisaDrugegaUporabnika() {
        UUID servisId = UUID.randomUUID();
        ServisPodatki servis = entiteta(servisId, UUID.randomUUID(), avtoId,
                80_000L, LocalDate.of(2025, 1, 10), 90_000L,
                LocalDate.of(2026, 1, 10), 1L);
        when(servisRepozitorij.najdiPoId(avtoId, servisId))
                .thenReturn(Optional.of(servis));

        assertThrows(ServisNeObstajaException.class,
                () -> servisStoritev.izbrisi(uporabnikId, avtoId, servisId));

        verify(servisRepozitorij, never()).izbrisi(any(), any());
    }

    @Test
    void izracunajStatusUporabiNajnovejsiServisInIzracunaKilometre() {
        LocalDate danes = LocalDate.now();
        ServisPodatki starejsi = entiteta(UUID.randomUUID(), uporabnikId, avtoId,
                70_000L, danes.minusMonths(2), 80_000L,
                danes.plusMonths(2), 1L);
        ServisPodatki novejsi = entiteta(UUID.randomUUID(), uporabnikId, avtoId,
                90_000L, danes.minusDays(2), 100_000L,
                danes.plusDays(10), 2L);
        when(servisRepozitorij.najdiVse(avtoId))
                .thenReturn(List.of(starejsi, novejsi));

        ServisStatusZapis rezultat =
                servisStoritev.izracunajStatus(uporabnikId, avtoId);

        assertEquals(90_000L, rezultat.getTrenutniKm());
        assertEquals(100_000L, rezultat.getNaslednjiServisKm());
        assertEquals(10_000L, rezultat.getKmDoServisa());
        assertEquals(false, rezultat.getServisPoKilometrih());
        assertEquals(false, rezultat.getServisPoDatumu());
        assertEquals(danes.plusDays(10), rezultat.getNaslednjiServisDatum());
    }

    @Test
    void izracunajStatusOznaciServisPoKilometrihKoJeMejaDosezena() {
        LocalDate danes = LocalDate.now();
        ServisPodatki servis = entiteta(UUID.randomUUID(), uporabnikId, avtoId,
                100_000L, danes.minusDays(1), 100_000L,
                danes.plusDays(1), 1L);
        when(servisRepozitorij.najdiVse(avtoId)).thenReturn(List.of(servis));

        ServisStatusZapis rezultat =
                servisStoritev.izracunajStatus(uporabnikId, avtoId);

        assertEquals(0L, rezultat.getKmDoServisa());
        assertEquals(true, rezultat.getServisPoKilometrih());
    }

    @Test
    void izracunajStatusOznaciServisPoDatumuKoJeDatumDosezen() {
        LocalDate danes = LocalDate.now();
        ServisPodatki servis = entiteta(UUID.randomUUID(), uporabnikId, avtoId,
                100_000L, danes.minusDays(30), null,
                danes, 1L);
        when(servisRepozitorij.najdiVse(avtoId)).thenReturn(List.of(servis));

        ServisStatusZapis rezultat =
                servisStoritev.izracunajStatus(uporabnikId, avtoId);

        assertEquals(true, rezultat.getServisPoDatumu());
        assertNull(rezultat.getKmDoServisa());
        assertNull(rezultat.getServisPoKilometrih());
    }

    @Test
    void izracunajStatusVrzeIzjemoCeNiServisnihZapisovZaUporabnika() {
        ServisPodatki servisDrugegaUporabnika = entiteta(
                UUID.randomUUID(), UUID.randomUUID(), avtoId,
                50_000L, LocalDate.now(), 60_000L,
                LocalDate.now().plusMonths(6), 1L);
        when(servisRepozitorij.najdiVse(avtoId))
                .thenReturn(List.of(servisDrugegaUporabnika));

        assertThrows(ServisNeObstajaException.class,
                () -> servisStoritev.izracunajStatus(uporabnikId, avtoId));
    }

    private ServisZapis veljavenServisZapis() {
        ServisZapis zapis = new ServisZapis();
        zapis.setServisNaKm(85_000L);
        zapis.setOpravljenDne(LocalDate.of(2026, 1, 10));
        zapis.setVrstaOlja("5W-30");

        zapis.setOljeVMotorju(true);
        zapis.setOljeVMenjalniku(false);
        zapis.setZavornaTekocina(true);
        zapis.setFilterOlja(true);
        zapis.setFilterZrakaMotorja(true);
        zapis.setFilterGoriva(false);
        zapis.setFilterZrakaKabine(true);
        zapis.setSvecke(false);
        zapis.setZavoreSpredaj(true);
        zapis.setZavoreZadaj(true);
        zapis.setZobatiJermen(false);
        zapis.setKlinastiJermen(false);
        zapis.setTekocinaZaStekla(true);
        zapis.setHladilnaTekocina(true);

        zapis.setOpomba("Redni servis");
        zapis.setNaslednjiServisKm(100_000L);
        zapis.setNaslednjiServisDatum(LocalDate.of(2027, 1, 10));
        zapis.setServisOpravil("Testni mehanik");
        zapis.setStrosek(new BigDecimal("250.50"));
        return zapis;
    }

    private ServisPodatki entiteta(
            UUID id,
            UUID lastnikId,
            UUID voziloId,
            Long servisNaKm,
            LocalDate opravljenDne,
            Long naslednjiServisKm,
            LocalDate naslednjiServisDatum,
            Long version) {

        ServisPodatki servis = new ServisPodatki();
        servis.setId(id);
        servis.setUporabnikId(lastnikId);
        servis.setAvtoId(voziloId);
        servis.setServisNaKm(servisNaKm);
        servis.setOpravljenDne(opravljenDne);
        servis.setVrstaOlja("5W-30");

        servis.setOljeVMotorju(true);
        servis.setOljeVMenjalniku(false);
        servis.setZavornaTekocina(true);
        servis.setFilterOlja(true);
        servis.setFilterZrakaMotorja(true);
        servis.setFilterGoriva(false);
        servis.setFilterZrakaKabine(true);
        servis.setSvecke(false);
        servis.setZavoreSpredaj(true);
        servis.setZavoreZadaj(true);
        servis.setZobatiJermen(false);
        servis.setKlinastiJermen(false);
        servis.setTekocinaZaStekla(true);
        servis.setHladilnaTekocina(true);

        servis.setOpomba("Testni zapis");
        servis.setNaslednjiServisKm(naslednjiServisKm);
        servis.setNaslednjiServisDatum(naslednjiServisDatum);
        servis.setServisOpravil("Testni mehanik");
        servis.setStrosek(new BigDecimal("250.50"));
        servis.setVersion(version);
        return servis;
    }
}
