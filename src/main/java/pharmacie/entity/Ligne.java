package pharmacie.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.validation.constraints.Min;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;

@Entity 
@Getter @Setter @NoArgsConstructor @ToString 
public class Ligne {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @Min(value = 1, message = "La quantité doit être au moins égale à 1"    )
    private int quantite;

    @ManyToOne(optional = false)
    @JoinColumn( name = "commande_id" )
    @ToString.Exclude
    private Commande commande;

    @ManyToOne(optional = false)
    @JoinColumn( name = "medicament_id" )
    private Medicament produit; // Le diagramme nomme l'opération getProduit()


    public Ligne(Commande commande, Medicament produit, int quantite) {
        this.commande = commande;
        this.produit = produit;
        this.quantite = quantite;
    }

    // Opérations
    public Medicament getProduit() {
        return this.produit;
    }

    public Commande getCommande() {
        return this.commande;
    }
    
    public int getQuantite() { return quantite; }
    public void setQuantite(int quantite) { this.quantite = quantite; }
    
    // Setters pour les relations..
}
