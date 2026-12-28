package si.prodriver.services;

import si.prodriver.persistence.model.ServisPodatki;
import si.prodriver.persistence.repository.ServisRepozitorij;
import si.prodriver.services.exception.NeveljavenServisException;
import si.prodriver.services.exception.ServisNeObstajaException;
import si.prodriver.services.model.ServisStatusZapis;
import si.prodriver.services.model.ServisZapis;

import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.transaction.Transactional;

import java.time.LocalDate;
import java.util.Comparator;
import java.util.List;
import java.util.UUID;

@ApplicationScoped
public class ServisStoritev {

    private final ServisRepozitorij servisRepozitorij;

    @Inject
    public ServisStoritev(ServisRepozitorij servisRepozitorij) {
        this.servisRepozitorij = servisRepozitorij;
    }


    /**
     * Vrne vse servisne zapise za določen avtomobil.
     */
    public List<ServisZapis> najdiVse(UUID uporabnikId, UUID avtoId) {

        return servisRepozitorij.najdiVse(avtoId)
                .stream()
                .filter(servis -> servis.getUporabnikId().equals(uporabnikId))
                .map(this::pretvoriVZapis)
                .toList();
    }

    /**
     * Ustvari nov servisni zapis.
     */
    @Transactional
    public ServisZapis ustvari(
            UUID uporabnikId,
            UUID avtoId,
            ServisZapis servisZapis) {

        preveriPodatke(servisZapis);

        ServisPodatki podatki = pretvoriVPodatke(servisZapis);

        podatki.setId(UUID.randomUUID());
        podatki.setUporabnikId(uporabnikId);
        podatki.setAvtoId(avtoId);

        servisRepozitorij.shrani(podatki);

        return pretvoriVZapis(podatki);
    }

    /**
     * Vrne posamezen servisni zapis.
     */
    public ServisZapis najdiPoId(
            UUID uporabnikId,
            UUID avtoId,
            UUID servisId) {

        ServisPodatki servis = servisRepozitorij
                .najdiPoId(avtoId, servisId)
                .orElseThrow(() ->
                        new ServisNeObstajaException(
                                "Servisni zapis ne obstaja."
                        ));

        preveriLastnistvo(servis, uporabnikId);

        return pretvoriVZapis(servis);
    }

    /**
     * Posodobi obstoječi servisni zapis.
     */
    @Transactional
    public ServisZapis posodobi(
            UUID uporabnikId,
            UUID avtoId,
            UUID servisId,
            ServisZapis servisZapis) {

        ServisPodatki obstojeciServis = servisRepozitorij
                .najdiPoId(avtoId, servisId)
                .orElseThrow(() ->
                        new ServisNeObstajaException(
                                "Servisni zapis ne obstaja."
                        ));

        preveriLastnistvo(obstojeciServis, uporabnikId);
        preveriPodatke(servisZapis);

        ServisPodatki noviPodatki = pretvoriVPodatke(servisZapis);

        // Ohranimo obstoječi ID in lastništvo.
        noviPodatki.setId(servisId);
        noviPodatki.setUporabnikId(uporabnikId);
        noviPodatki.setAvtoId(avtoId);
        noviPodatki.setVersion(obstojeciServis.getVersion());

        servisRepozitorij.shrani(noviPodatki);

        return pretvoriVZapis(noviPodatki);
    }

    /**
     * Izbriše servisni zapis.
     */
    @Transactional
    public void izbrisi(
            UUID uporabnikId,
            UUID avtoId,
            UUID servisId) {

        ServisPodatki servis = servisRepozitorij
                .najdiPoId(avtoId, servisId)
                .orElseThrow(() ->
                        new ServisNeObstajaException(
                                "Servisni zapis ne obstaja."
                        ));

        preveriLastnistvo(servis, uporabnikId);

        servisRepozitorij.izbrisi(avtoId, servisId);
    }

    /**
     * Izračuna status naslednjega servisa.
     */
    public ServisStatusZapis izracunajStatus(
            UUID uporabnikId,
            UUID avtoId) {

        List<ServisPodatki> servisi = servisRepozitorij.najdiVse(avtoId)
                .stream()
                .filter(servis -> servis.getUporabnikId().equals(uporabnikId))
                .toList();

        if (servisi.isEmpty()) {
            throw new ServisNeObstajaException(
                    "Za avtomobil še ni vpisan noben servis."
            );
        }

        // Začasno uporabimo zadnji servisni zapis.
        ServisPodatki zadnjiServis = servisi.stream()
                .max(Comparator.comparing(ServisPodatki::getOpravljenDne))
                .orElseThrow();

        Long trenutniKm = zadnjiServis.getServisNaKm();
        Long naslednjiServisKm = zadnjiServis.getNaslednjiServisKm();
        LocalDate naslednjiServisDatum = zadnjiServis.getNaslednjiServisDatum();

        ServisStatusZapis status = new ServisStatusZapis();

        status.setTrenutniKm(trenutniKm);
        status.setNaslednjiServisKm(naslednjiServisKm);
        status.setNaslednjiServisDatum(naslednjiServisDatum);

        if (naslednjiServisKm != null) {
            status.setKmDoServisa(naslednjiServisKm - trenutniKm);
            status.setServisPoKilometrih(trenutniKm >= naslednjiServisKm);
        }

        if (naslednjiServisDatum != null) {
            status.setServisPoDatumu(
                    !LocalDate.now().isBefore(naslednjiServisDatum)
            );
        }

        return status;
    }

    /**
     * Preveri pravilnost vhodnih podatkov.
     */
    private void preveriPodatke(ServisZapis servis) {

        if (servis == null) {
            throw new NeveljavenServisException(
                    "Podatki o servisu niso podani."
            );
        }

        if (servis.getServisNaKm() == null || servis.getServisNaKm() < 0) {
            throw new NeveljavenServisException(
                    "Kilometrina servisa mora biti vsaj 0."
            );
        }

        if (servis.getOpravljenDne() == null) {
            throw new NeveljavenServisException(
                    "Datum opravljenega servisa je obvezen."
            );
        }

        if (servis.getVrstaOlja() == null || servis.getVrstaOlja().isBlank()) {
            throw new NeveljavenServisException(
                    "Vrsta olja je obvezna."
            );
        }

        if (servis.getOljeVMotorju() == null
                || servis.getOljeVMenjalniku() == null
                || servis.getZavornaTekocina() == null
                || servis.getFilterOlja() == null
                || servis.getFilterZrakaMotorja() == null
                || servis.getFilterGoriva() == null
                || servis.getFilterZrakaKabine() == null
                || servis.getSvecke() == null
                || servis.getZavoreSpredaj() == null
                || servis.getZavoreZadaj() == null
                || servis.getZobatiJermen() == null
                || servis.getKlinastiJermen() == null
                || servis.getTekocinaZaStekla() == null
                || servis.getHladilnaTekocina() == null) {

            throw new NeveljavenServisException(
                    "Vsa polja o opravljenih servisnih delih morajo biti izpolnjena."
            );
        }

        if (servis.getStrosek() != null
                && servis.getStrosek().signum() < 0) {

            throw new NeveljavenServisException(
                    "Strošek servisa ne sme biti negativen."
            );
        }

        if (servis.getNaslednjiServisKm() != null) {

            if (servis.getNaslednjiServisKm() < 0) {
                throw new NeveljavenServisException(
                        "Kilometrina naslednjega servisa ne sme biti negativna."
                );
            }

            if (servis.getNaslednjiServisKm() < servis.getServisNaKm()) {
                throw new NeveljavenServisException(
                        "Kilometrina naslednjega servisa ne sme biti manjša od trenutne kilometrine servisa."
                );
            }
        }

        if (servis.getNaslednjiServisDatum() != null
                && servis.getNaslednjiServisDatum().isBefore(servis.getOpravljenDne())) {

            throw new NeveljavenServisException(
                    "Datum naslednjega servisa ne sme biti pred datumom opravljenega servisa."
            );
        }
    }

    /**
     * Preveri, ali servisni zapis pripada uporabniku.
     */
    private void preveriLastnistvo(
            ServisPodatki servis,
            UUID uporabnikId) {

        if (!servis.getUporabnikId().equals(uporabnikId)) {
            throw new ServisNeObstajaException(
                    "Servisni zapis ne obstaja."
            );
        }
    }

    /**
     * Pretvori persistence model v interni model services sloja.
     */
    private ServisZapis pretvoriVZapis(ServisPodatki podatki) {

        ServisZapis zapis = new ServisZapis();

        zapis.setId(podatki.getId());
        zapis.setUporabnikId(podatki.getUporabnikId());
        zapis.setAvtoId(podatki.getAvtoId());

        zapis.setServisNaKm(podatki.getServisNaKm());
        zapis.setOpravljenDne(podatki.getOpravljenDne());
        zapis.setVrstaOlja(podatki.getVrstaOlja());

        zapis.setOljeVMotorju(podatki.getOljeVMotorju());
        zapis.setOljeVMenjalniku(podatki.getOljeVMenjalniku());
        zapis.setZavornaTekocina(podatki.getZavornaTekocina());
        zapis.setFilterOlja(podatki.getFilterOlja());
        zapis.setFilterZrakaMotorja(podatki.getFilterZrakaMotorja());
        zapis.setFilterGoriva(podatki.getFilterGoriva());
        zapis.setFilterZrakaKabine(podatki.getFilterZrakaKabine());
        zapis.setSvecke(podatki.getSvecke());
        zapis.setZavoreSpredaj(podatki.getZavoreSpredaj());
        zapis.setZavoreZadaj(podatki.getZavoreZadaj());
        zapis.setZobatiJermen(podatki.getZobatiJermen());
        zapis.setKlinastiJermen(podatki.getKlinastiJermen());
        zapis.setTekocinaZaStekla(podatki.getTekocinaZaStekla());
        zapis.setHladilnaTekocina(podatki.getHladilnaTekocina());

        zapis.setOpomba(podatki.getOpomba());
        zapis.setNaslednjiServisKm(podatki.getNaslednjiServisKm());
        zapis.setNaslednjiServisDatum(podatki.getNaslednjiServisDatum());
        zapis.setServisOpravil(podatki.getServisOpravil());
        zapis.setStrosek(podatki.getStrosek());

        return zapis;
    }

    /**
     * Pretvori interni model services sloja v persistence model.
     */
    private ServisPodatki pretvoriVPodatke(ServisZapis zapis) {

        ServisPodatki podatki = new ServisPodatki();

        podatki.setId(zapis.getId());
        podatki.setUporabnikId(zapis.getUporabnikId());
        podatki.setAvtoId(zapis.getAvtoId());

        podatki.setServisNaKm(zapis.getServisNaKm());
        podatki.setOpravljenDne(zapis.getOpravljenDne());
        podatki.setVrstaOlja(zapis.getVrstaOlja());

        podatki.setOljeVMotorju(zapis.getOljeVMotorju());
        podatki.setOljeVMenjalniku(zapis.getOljeVMenjalniku());
        podatki.setZavornaTekocina(zapis.getZavornaTekocina());
        podatki.setFilterOlja(zapis.getFilterOlja());
        podatki.setFilterZrakaMotorja(zapis.getFilterZrakaMotorja());
        podatki.setFilterGoriva(zapis.getFilterGoriva());
        podatki.setFilterZrakaKabine(zapis.getFilterZrakaKabine());
        podatki.setSvecke(zapis.getSvecke());
        podatki.setZavoreSpredaj(zapis.getZavoreSpredaj());
        podatki.setZavoreZadaj(zapis.getZavoreZadaj());
        podatki.setZobatiJermen(zapis.getZobatiJermen());
        podatki.setKlinastiJermen(zapis.getKlinastiJermen());
        podatki.setTekocinaZaStekla(zapis.getTekocinaZaStekla());
        podatki.setHladilnaTekocina(zapis.getHladilnaTekocina());

        podatki.setOpomba(zapis.getOpomba());
        podatki.setNaslednjiServisKm(zapis.getNaslednjiServisKm());
        podatki.setNaslednjiServisDatum(zapis.getNaslednjiServisDatum());
        podatki.setServisOpravil(zapis.getServisOpravil());
        podatki.setStrosek(zapis.getStrosek());

        return podatki;
    }
}
