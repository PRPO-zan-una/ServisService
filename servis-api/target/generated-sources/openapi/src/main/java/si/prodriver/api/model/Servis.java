package si.prodriver.api.model;

import java.time.LocalDate;
import java.util.UUID;
import jakarta.validation.constraints.*;
import jakarta.validation.Valid;

import java.util.Objects;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;
import com.fasterxml.jackson.annotation.JsonTypeName;



@JsonTypeName("Servis")
@jakarta.annotation.Generated(value = "org.openapitools.codegen.languages.JavaJAXRSSpecServerCodegen", date = "2026-12-20T13:36:33.846972900+01:00[Europe/Budapest]", comments = "Generator version: 7.26.0")
public class Servis   {
  private LocalDate datum;
  public enum TipEnum {

    MENJAVA_OLJA(String.valueOf("menjava_olja")), PNEVMATIKE(String.valueOf("pnevmatike")), ZAVORE(String.valueOf("zavore")), TEHNICNI_PREGLED(String.valueOf("tehnicni_pregled")), DRUGO(String.valueOf("drugo"));


    private String value;

    TipEnum (String v) {
        value = v;
    }

    public String value() {
        return value;
    }

    @Override
    @JsonValue
    public String toString() {
        return String.valueOf(value);
    }

    /**
     * Convert a String into String, as specified in the
     * <a href="https://download.oracle.com/otndocs/jcp/jaxrs-2_0-fr-eval-spec/index.html">See JAX RS 2.0 Specification, section 3.2, p. 12</a>
     */
    public static TipEnum fromString(String s) {
        for (TipEnum b : TipEnum.values()) {
            // using Objects.toString() to be safe if value type non-object type
            // because types like 'int' etc. will be auto-boxed
            if (java.util.Objects.toString(b.value).equals(s)) {
                return b;
            }
        }
        throw new IllegalArgumentException("Unexpected string value '" + s + "'");
    }

    @JsonCreator
    public static TipEnum fromValue(String value) {
        for (TipEnum b : TipEnum.values()) {
            if (b.value.equals(value)) {
                return b;
            }
        }
        throw new IllegalArgumentException("Unexpected value '" + value + "'");
    }
}

  private TipEnum tip;
  private Long kilometri;
  private Double strosek;
  private String opis;
  private UUID id;

  public Servis() {
  }

  /**
   **/
  public Servis datum(LocalDate datum) {
    this.datum = datum;
    return this;
  }

  
  @JsonProperty(required = true, value = "datum")
  @NotNull public LocalDate getDatum() {
    return datum;
  }

  @JsonProperty(required = true, value = "datum")
  public void setDatum(LocalDate datum) {
    this.datum = datum;
  }

  /**
   **/
  public Servis tip(TipEnum tip) {
    this.tip = tip;
    return this;
  }

  
  @JsonProperty(required = true, value = "tip")
  @NotNull public TipEnum getTip() {
    return tip;
  }

  @JsonProperty(required = true, value = "tip")
  public void setTip(TipEnum tip) {
    this.tip = tip;
  }

  /**
   **/
  public Servis kilometri(Long kilometri) {
    this.kilometri = kilometri;
    return this;
  }

  
  @JsonProperty("kilometri")
  public Long getKilometri() {
    return kilometri;
  }

  @JsonProperty("kilometri")
  public void setKilometri(Long kilometri) {
    this.kilometri = kilometri;
  }

  /**
   * Strošek v EUR
   **/
  public Servis strosek(Double strosek) {
    this.strosek = strosek;
    return this;
  }

  
  @JsonProperty("strosek")
  public Double getStrosek() {
    return strosek;
  }

  @JsonProperty("strosek")
  public void setStrosek(Double strosek) {
    this.strosek = strosek;
  }

  /**
   **/
  public Servis opis(String opis) {
    this.opis = opis;
    return this;
  }

  
  @JsonProperty("opis")
  public String getOpis() {
    return opis;
  }

  @JsonProperty("opis")
  public void setOpis(String opis) {
    this.opis = opis;
  }

  /**
   **/
  public Servis id(UUID id) {
    this.id = id;
    return this;
  }

  
  @JsonProperty(required = true, value = "id")
  @NotNull public UUID getId() {
    return id;
  }

  @JsonProperty(required = true, value = "id")
  public void setId(UUID id) {
    this.id = id;
  }


  @Override
  public boolean equals(Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    Servis servis = (Servis) o;
    return Objects.equals(this.datum, servis.datum) &&
        Objects.equals(this.tip, servis.tip) &&
        Objects.equals(this.kilometri, servis.kilometri) &&
        Objects.equals(this.strosek, servis.strosek) &&
        Objects.equals(this.opis, servis.opis) &&
        Objects.equals(this.id, servis.id);
  }

  @Override
  public int hashCode() {
    return Objects.hash(datum, tip, kilometri, strosek, opis, id);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class Servis {\n");
    
    sb.append("    datum: ").append(toIndentedString(datum)).append("\n");
    sb.append("    tip: ").append(toIndentedString(tip)).append("\n");
    sb.append("    kilometri: ").append(toIndentedString(kilometri)).append("\n");
    sb.append("    strosek: ").append(toIndentedString(strosek)).append("\n");
    sb.append("    opis: ").append(toIndentedString(opis)).append("\n");
    sb.append("    id: ").append(toIndentedString(id)).append("\n");
    sb.append("}");
    return sb.toString();
  }

  /**
   * Convert the given object to string with each line indented by 4 spaces
   * (except the first line).
   */
  private String toIndentedString(Object o) {
    return o == null ? "null" : o.toString().replace("\n", "\n    ");
  }


}
