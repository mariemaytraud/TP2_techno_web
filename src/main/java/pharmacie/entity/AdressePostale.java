package pharmacie.entity;
import jakarta.persistence.Embeddable;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;

@Embeddable

@Getter@Setter @ToString @NoArgsConstructor @AllArgsConstructor
public class AdressePostale {
   @NotBlank(message = "L'adresse est obligatoire")
    private String adresse;

    @NotBlank(message = "La ville est obligatoire")
    private String ville;

    private String region; 
    @NotBlank
    @Size(max = 10) // Code postal rarement plus long que 10 chars
    private String codePostal;

    @NotBlank
    private String pays;
}
