package si.prodriver.persistence.model;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.UUID;

/**
 * Podatkovni model servisnega zapisa.
 * Neodvisen je od API modelov.
 */
public class ServisPodatki {

    private UUID id;
    private UUID uporabnikId;
    private UUID avtoId;

    private Long servisNaKm;
    private LocalDate opravljenDne;
    private String vrstaOlja;

    private Boolean oljeVMotorju;
    private Boolean oljeVMenjalniku;
    private Boolean zavornaTekocina;
    private Boolean filterOlja;
    private Boolean filterZrakaMotorja;
    private Boolean filterGoriva;
    private Boolean filterZrakaKabine;
    private Boolean svecke;
    private Boolean zavoreSpredaj;
    private Boolean zavoreZadaj;
    private Boolean zobatiJermen;
    private Boolean klinastiJermen;
    private Boolean tekocinaZaStekla;
    private Boolean hladilnaTekocina;

    private String opomba;

    private Long naslednjiServisKm;
    private LocalDate naslednjiServisDatum;

    private String servisOpravil;
    private BigDecimal strosek;

    public ServisPodatki() {
    }

    // Getters and setters

    public UUID getId() { return id; }
    public void setId(UUID id) { this.id = id; }

    public UUID getUporabnikId() { return uporabnikId; }
    public void setUporabnikId(UUID uporabnikId) { this.uporabnikId = uporabnikId; }

    public UUID getAvtoId() { return avtoId; }
    public void setAvtoId(UUID avtoId) { this.avtoId = avtoId; }

    public Long getServisNaKm() { return servisNaKm; }
    public void setServisNaKm(Long servisNaKm) { this.servisNaKm = servisNaKm; }

    public LocalDate getOpravljenDne() { return opravljenDne; }
    public void setOpravljenDne(LocalDate opravljenDne) { this.opravljenDne = opravljenDne; }

    public String getVrstaOlja() { return vrstaOlja; }
    public void setVrstaOlja(String vrstaOlja) { this.vrstaOlja = vrstaOlja; }

    public Boolean getOljeVMotorju() { return oljeVMotorju; }
    public void setOljeVMotorju(Boolean oljeVMotorju) { this.oljeVMotorju = oljeVMotorju; }

    public Boolean getOljeVMenjalniku() { return oljeVMenjalniku; }
    public void setOljeVMenjalniku(Boolean oljeVMenjalniku) { this.oljeVMenjalniku = oljeVMenjalniku; }

    public Boolean getZavornaTekocina() { return zavornaTekocina; }
    public void setZavornaTekocina(Boolean zavornaTekocina) { this.zavornaTekocina = zavornaTekocina; }

    public Boolean getFilterOlja() { return filterOlja; }
    public void setFilterOlja(Boolean filterOlja) { this.filterOlja = filterOlja; }

    public Boolean getFilterZrakaMotorja() { return filterZrakaMotorja; }
    public void setFilterZrakaMotorja(Boolean filterZrakaMotorja) { this.filterZrakaMotorja = filterZrakaMotorja; }

    public Boolean getFilterGoriva() { return filterGoriva; }
    public void setFilterGoriva(Boolean filterGoriva) { this.filterGoriva = filterGoriva; }

    public Boolean getFilterZrakaKabine() { return filterZrakaKabine; }
    public void setFilterZrakaKabine(Boolean filterZrakaKabine) { this.filterZrakaKabine = filterZrakaKabine; }

    public Boolean getSvecke() { return svecke; }
    public void setSvecke(Boolean svecke) { this.svecke = svecke; }

    public Boolean getZavoreSpredaj() { return zavoreSpredaj; }
    public void setZavoreSpredaj(Boolean zavoreSpredaj) { this.zavoreSpredaj = zavoreSpredaj; }

    public Boolean getZavoreZadaj() { return zavoreZadaj; }
    public void setZavoreZadaj(Boolean zavoreZadaj) { this.zavoreZadaj = zavoreZadaj; }

    public Boolean getZobatiJermen() { return zobatiJermen; }
    public void setZobatiJermen(Boolean zobatiJermen) { this.zobatiJermen = zobatiJermen; }

    public Boolean getKlinastiJermen() { return klinastiJermen; }
    public void setKlinastiJermen(Boolean klinastiJermen) { this.klinastiJermen = klinastiJermen; }

    public Boolean getTekocinaZaStekla() { return tekocinaZaStekla; }
    public void setTekocinaZaStekla(Boolean tekocinaZaStekla) { this.tekocinaZaStekla = tekocinaZaStekla; }

    public Boolean getHladilnaTekocina() { return hladilnaTekocina; }
    public void setHladilnaTekocina(Boolean hladilnaTekocina) { this.hladilnaTekocina = hladilnaTekocina; }

    public String getOpomba() { return opomba; }
    public void setOpomba(String opomba) { this.opomba = opomba; }

    public Long getNaslednjiServisKm() { return naslednjiServisKm; }
    public void setNaslednjiServisKm(Long naslednjiServisKm) { this.naslednjiServisKm = naslednjiServisKm; }

    public LocalDate getNaslednjiServisDatum() { return naslednjiServisDatum; }
    public void setNaslednjiServisDatum(LocalDate naslednjiServisDatum) { this.naslednjiServisDatum = naslednjiServisDatum; }

    public String getServisOpravil() { return servisOpravil; }
    public void setServisOpravil(String servisOpravil) { this.servisOpravil = servisOpravil; }

    public BigDecimal getStrosek() { return strosek; }
    public void setStrosek(BigDecimal strosek) { this.strosek = strosek; }
}
