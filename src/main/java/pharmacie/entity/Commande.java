package pharmacie.entity;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.ArrayList;

import jakarta.persistence.Embedded;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToMany;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;


@Entity
@Getter @Setter @NoArgsConstructor @ToString

public class Commande{

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer numero; 

    private LocalDate saisieLe;


    private LocalDate envoyeeLe;


   
    // Relation: * Commandes -> 1 Dispensaire
    @ManyToOne
    private Dispensaire dispensaire;

    // Relation: +adresseLivraison (Association simple)
    @Embedded
    private AdressePostale adresseLivraison;

    // Relation: Composition 
    // "Composition : si on détruit la commande, on doit détruire ses lignes"
   
    @OneToMany(mappedBy = "commande", cascade = CascadeType.ALL, orphanRemoval = true)
    ToString.Exclude
    private List<Ligne> lignes = new ArrayList<>();
    
    public void ajouterLigne(Medicament medicament, int quantite) {
        Ligne ligne = new Ligne(this, medicament, quantite);
        this.lignes.add(ligne);
    }
}
