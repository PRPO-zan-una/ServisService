package si.prodriver.services.model;

import java.time.LocalDate;

public class ServisStatusZapis {

    private Long trenutniKm;
    private Long naslednjiServisKm;
    private LocalDate naslednjiServisDatum;
    private Long kmDoServisa;
    private Boolean servisPoKilometrih;
    private Boolean servisPoDatumu;

    public Long getTrenutniKm() { return trenutniKm; }
    public void setTrenutniKm(Long trenutniKm) { this.trenutniKm = trenutniKm; }

    public Long getNaslednjiServisKm() { return naslednjiServisKm; }
    public void setNaslednjiServisKm(Long naslednjiServisKm) { this.naslednjiServisKm = naslednjiServisKm; }

    public LocalDate getNaslednjiServisDatum() { return naslednjiServisDatum; }
    public void setNaslednjiServisDatum(LocalDate naslednjiServisDatum) { this.naslednjiServisDatum = naslednjiServisDatum; }

    public Long getKmDoServisa() { return kmDoServisa; }
    public void setKmDoServisa(Long kmDoServisa) { this.kmDoServisa = kmDoServisa; }

    public Boolean getServisPoKilometrih() { return servisPoKilometrih; }
    public void setServisPoKilometrih(Boolean servisPoKilometrih) { this.servisPoKilometrih = servisPoKilometrih; }

    public Boolean getServisPoDatumu() { return servisPoDatumu; }
    public void setServisPoDatumu(Boolean servisPoDatumu) { this.servisPoDatumu = servisPoDatumu; }
}
