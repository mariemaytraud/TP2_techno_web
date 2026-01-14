package pharmacie.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Embedded;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import jakarta.validation.constraints.NotBlank;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.NonNull;
import lombok.RequiredArgsConstructor;
import lombok.Setter;
import lombok.ToString;
import java.util.ArrayList;
import java.util.List;

@Entity 
@Getter@Setter@NoArgsConstructor @RequiredArgsConstructor @ToString
public class Dispensaire {
    @Id
    @NonNull
    @Column(length = 50)
    private String code;
    
    @NonNull
    @NotBlank
    private String nom;

    private String contact;
    private String fonction;
    private String telephone;
    private String fax;

    @Embedded
    private AdressePostale adresse;

    @OneToMany(mappedBy = "dispensaire")
    @ToString.Exclude
    private List<Commande> commandes = new ArrayList<>();

  
}
