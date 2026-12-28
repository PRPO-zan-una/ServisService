package si.prodriver.persistence.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.persistence.Version;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.UUID;


@Entity
@Table(name = "servis")
public class ServisPodatki {

    @Id
    @Column(name = "id", nullable = false)
    private UUID id;

    @Column(name = "uporabnik_id")
    private UUID uporabnikId;

    @Column(name = "avto_id")
    private UUID avtoId;

    @Column(name = "servis_na_km")
    private Long servisNaKm;

    @Column(name = "opravljen_dne")
    private LocalDate opravljenDne;

    @Column(name = "vrsta_olja")
    private String vrstaOlja;

    @Column(name = "olje_v_motorju")
    private Boolean oljeVMotorju;

    @Column(name = "olje_v_menjalniku")
    private Boolean oljeVMenjalniku;

    @Column(name = "zavorna_tekocina")
    private Boolean zavornaTekocina;

    @Column(name = "filter_olja")
    private Boolean filterOlja;

    @Column(name = "filter_zraka_motorja")
    private Boolean filterZrakaMotorja;

    @Column(name = "filter_goriva")
    private Boolean filterGoriva;

    @Column(name = "filter_zraka_kabine")
    private Boolean filterZrakaKabine;

    @Column(name = "svecke")
    private Boolean svecke;

    @Column(name = "zavore_spredaj")
    private Boolean zavoreSpredaj;

    @Column(name = "zavore_zadaj")
    private Boolean zavoreZadaj;

    @Column(name = "zobati_jermen")
    private Boolean zobatiJermen;

    @Column(name = "klinasti_jermen")
    private Boolean klinastiJermen;

    @Column(name = "tekocina_za_stekla")
    private Boolean tekocinaZaStekla;

    @Column(name = "hladilna_tekocina")
    private Boolean hladilnaTekocina;

    @Column(name = "opomba")
    private String opomba;

    @Column(name = "naslednji_servis_km")
    private Long naslednjiServisKm;

    @Column(name = "naslednji_servis_datum")
    private LocalDate naslednjiServisDatum;

    @Column(name = "servis_opravil")
    private String servisOpravil;

    @Column(name = "strosek", precision = 10, scale = 2)
    private BigDecimal strosek;

    @Version
    @Column(name = "version", nullable = false)
    private Long version;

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

    public Long getVersion() { return version;}

    public void setVersion(Long version) {this.version = version;}

}
