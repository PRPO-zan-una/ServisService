
package si.prodriver.api;

import si.prodriver.api.model.Servis;
import si.prodriver.api.model.ServisInput;
import si.prodriver.api.model.ServisStatus;

import si.prodriver.services.ServisStoritev;
import si.prodriver.services.model.ServisZapis;
import si.prodriver.services.model.ServisStatusZapis;

import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotNull;

import java.util.List;
import java.util.UUID;

@ApplicationScoped
public class ServisVir implements ServisApi {

    private final ServisStoritev servisStoritev;

    @Inject
    public ServisVir(ServisStoritev servisStoritev) {
        this.servisStoritev = servisStoritev;
    }

    /**
     * Vrne vse servisne zapise za določen avtomobil.
     */
    @Override
    public List<Servis> getServisi(UUID uporabnikId, UUID avtoId) {

        return servisStoritev.najdiVse(uporabnikId, avtoId)
                .stream()
                .map(this::pretvoriVServis)
                .toList();
    }

    /**
     * Ustvari nov servisni zapis.
     */
    @Override
    public Servis createServis(
            UUID uporabnikId,
            UUID avtoId,
            @Valid @NotNull ServisInput servisInput) {

        ServisZapis zapis = pretvoriVZapis(servisInput);

        ServisZapis ustvarjenServis =
                servisStoritev.ustvari(uporabnikId, avtoId, zapis);

        return pretvoriVServis(ustvarjenServis);
    }

    /**
     * Izbriše servisni zapis.
     */
    @Override
    public void deleteServis(
            UUID uporabnikId,
            UUID avtoId,
            UUID servisId) {

        servisStoritev.izbrisi(uporabnikId, avtoId, servisId);
    }

    /**
     * Vrne posamezen servisni zapis.
     */
    @Override
    public Servis getServisById(
            UUID uporabnikId,
            UUID avtoId,
            UUID servisId) {

        ServisZapis zapis =
                servisStoritev.najdiPoId(uporabnikId, avtoId, servisId);

        return pretvoriVServis(zapis);
    }

    /**
     * Vrne status naslednjega servisa.
     */
    @Override
    public ServisStatus getServisStatus(
            UUID uporabnikId,
            UUID avtoId) {

        ServisStatusZapis zapis =
                servisStoritev.izracunajStatus(uporabnikId, avtoId);

        ServisStatus status = new ServisStatus();

        status.setTrenutniKm(zapis.getTrenutniKm());
        status.setNaslednjiServisKm(zapis.getNaslednjiServisKm());
        status.setNaslednjiServisDatum(zapis.getNaslednjiServisDatum());
        status.setKmDoServisa(zapis.getKmDoServisa());
        status.setServisPoKilometrih(zapis.getServisPoKilometrih());
        status.setServisPoDatumu(zapis.getServisPoDatumu());

        return status;
    }

    /**
     * Posodobi obstoječi servisni zapis.
     */
    @Override
    public Servis updateServis(
            UUID uporabnikId,
            UUID avtoId,
            UUID servisId,
            @Valid @NotNull ServisInput servisInput) {

        ServisZapis zapis = pretvoriVZapis(servisInput);

        ServisZapis posodobljenServis =
                servisStoritev.posodobi(
                        uporabnikId,
                        avtoId,
                        servisId,
                        zapis
                );

        return pretvoriVServis(posodobljenServis);
    }

    /**
     * Pretvori API vhodni model v interni model poslovne logike.
     */
    private ServisZapis pretvoriVZapis(ServisInput vhod) {

        ServisZapis zapis = new ServisZapis();

        zapis.setServisNaKm(vhod.getServisNaKm());
        zapis.setOpravljenDne(vhod.getOpravljenDne());
        zapis.setVrstaOlja(vhod.getVrstaOlja());

        zapis.setOljeVMotorju(vhod.getOljeVMotorju());
        zapis.setOljeVMenjalniku(vhod.getOljeVMenjalniku());
        zapis.setZavornaTekocina(vhod.getZavornaTekocina());
        zapis.setFilterOlja(vhod.getFilterOlja());
        zapis.setFilterZrakaMotorja(vhod.getFilterZrakaMotorja());
        zapis.setFilterGoriva(vhod.getFilterGoriva());
        zapis.setFilterZrakaKabine(vhod.getFilterZrakaKabine());
        zapis.setSvecke(vhod.getSvecke());
        zapis.setZavoreSpredaj(vhod.getZavoreSpredaj());
        zapis.setZavoreZadaj(vhod.getZavoreZadaj());
        zapis.setZobatiJermen(vhod.getZobatiJermen());
        zapis.setKlinastiJermen(vhod.getKlinastiJermen());
        zapis.setTekocinaZaStekla(vhod.getTekocinaZaStekla());
        zapis.setHladilnaTekocina(vhod.getHladilnaTekocina());

        zapis.setOpomba(vhod.getOpomba());
        zapis.setNaslednjiServisKm(vhod.getNaslednjiServisKm());
        zapis.setNaslednjiServisDatum(vhod.getNaslednjiServisDatum());
        zapis.setServisOpravil(vhod.getServisOpravil());
        zapis.setStrosek(vhod.getStrosek());

        return zapis;
    }

    /**
     * Pretvori interni model poslovne logike v API odgovor.
     */
    private Servis pretvoriVServis(ServisZapis zapis) {

        Servis servis = new Servis();

        servis.setId(zapis.getId());

        servis.setServisNaKm(zapis.getServisNaKm());
        servis.setOpravljenDne(zapis.getOpravljenDne());
        servis.setVrstaOlja(zapis.getVrstaOlja());

        servis.setOljeVMotorju(zapis.getOljeVMotorju());
        servis.setOljeVMenjalniku(zapis.getOljeVMenjalniku());
        servis.setZavornaTekocina(zapis.getZavornaTekocina());
        servis.setFilterOlja(zapis.getFilterOlja());
        servis.setFilterZrakaMotorja(zapis.getFilterZrakaMotorja());
        servis.setFilterGoriva(zapis.getFilterGoriva());
        servis.setFilterZrakaKabine(zapis.getFilterZrakaKabine());
        servis.setSvecke(zapis.getSvecke());
        servis.setZavoreSpredaj(zapis.getZavoreSpredaj());
        servis.setZavoreZadaj(zapis.getZavoreZadaj());
        servis.setZobatiJermen(zapis.getZobatiJermen());
        servis.setKlinastiJermen(zapis.getKlinastiJermen());
        servis.setTekocinaZaStekla(zapis.getTekocinaZaStekla());
        servis.setHladilnaTekocina(zapis.getHladilnaTekocina());

        servis.setOpomba(zapis.getOpomba());
        servis.setNaslednjiServisKm(zapis.getNaslednjiServisKm());
        servis.setNaslednjiServisDatum(zapis.getNaslednjiServisDatum());
        servis.setServisOpravil(zapis.getServisOpravil());
        servis.setStrosek(zapis.getStrosek());

        return servis;
    }
}
