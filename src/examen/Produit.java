package examen; 
import javafx.beans.property.DoubleProperty;
import javafx.beans.property.IntegerProperty;
import javafx.beans.property.SimpleDoubleProperty;
import javafx.beans.property.SimpleIntegerProperty;
import javafx.beans.property.SimpleStringProperty;
import javafx.beans.property.StringProperty;

public class Produit {

    
    private final IntegerProperty id;
    private final StringProperty nom;
    private final DoubleProperty prix;
    private final IntegerProperty quantite;
    private final StringProperty categorie;

    
    public Produit() {
        this.id = new SimpleIntegerProperty(this, "id");
        this.nom = new SimpleStringProperty(this, "nom");
        this.prix = new SimpleDoubleProperty(this, "prix");
        this.quantite = new SimpleIntegerProperty(this, "quantite");
        this.categorie = new SimpleStringProperty(this, "categorie");
    }

    // Id
    public IntegerProperty idProperty() { return id; }
    public int getId() { return id.get(); }
    public void setId(int value) { id.set(value); }

    // nom
    public StringProperty nomProperty() { return nom; }
    public String getNom() { return nom.get(); }
    public void setNom(String value) { nom.set(value); }

    // prix
    public DoubleProperty prixProperty() { return prix; }
    public double getPrix() { return prix.get(); }
    public void setPrix(double value) { prix.set(value); }

    //quantité
    public IntegerProperty quantiteProperty() { return quantite; }
    public int getQuantite() { return quantite.get(); }
    public void setQuantite(int value) { quantite.set(value); }

    //categorie
    public StringProperty categorieProperty() { return categorie; }
    public String getCategorie() { return categorie.get(); }
    public void setCategorie(String value) { categorie.set(value); }

    //toString
    @Override
    public String toString() {
        return "Produit {" + 
               "ID=" + id.get() + 
               ", Nom='" + nom.get() + '\'' + 
               ", Prix=" + prix.get() + 
               ", Quantité=" + quantite.get() + 
               ", Catégorie='" + categorie.get() + '\'' + 
               '}';
    }
}
