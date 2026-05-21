package examen; 

import java.net.URL;
import java.sql.*;
import java.util.ResourceBundle;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.*;

public class FXMLDocumentController implements Initializable {


    @FXML private TextField txt_name;
    @FXML private TextField txt_prix;
    @FXML private TextField txt_quantité;
    @FXML private TextField txt_categorie;
    
    @FXML private TableView<Produit> tab_gest_stock;
    @FXML private TableColumn<Produit, Integer> id_column;
    @FXML private TableColumn<Produit, String> id_nom;
    @FXML private TableColumn<Produit, Double> id_prix;
    @FXML private TableColumn<Produit, Integer> id_quantité;
    @FXML private TableColumn<Produit, String> id_categorie;

    // Liste observable pour stocker les produits
    private ObservableList<Produit> produitList = FXCollections.observableArrayList();

    // --- 2. CONNEXION À LA BASE DE DONNÉES ---
    public static Connection Connect() {
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            // Connexion à la base "stock_app"
            return DriverManager.getConnection("jdbc:mysql://localhost:3306/stock_app", "root", "");
        } catch (Exception ex) { 
            System.err.println("ERREUR BDD : " + ex.getMessage());
            return null; 
        }
    }

    
    @Override
    public void initialize(URL url, ResourceBundle rb) {
        
       
        id_column.setCellValueFactory(f -> f.getValue().idProperty().asObject());
        id_nom.setCellValueFactory(f -> f.getValue().nomProperty());
        id_prix.setCellValueFactory(f -> f.getValue().prixProperty().asObject());
        id_quantité.setCellValueFactory(f -> f.getValue().quantiteProperty().asObject());
        id_categorie.setCellValueFactory(f -> f.getValue().categorieProperty());


        TableRefresh();

        // C. Gestion de la sélection d'une ligne pour remplir les TextFields
        tab_gest_stock.setOnMouseClicked(event -> {
            Produit selected = tab_gest_stock.getSelectionModel().getSelectedItem();
            if (selected != null) {
                txt_name.setText(selected.getNom());
                // Utilisation OBLIGATOIRE de String.valueOf() pour les nombres
                txt_prix.setText(String.valueOf(selected.getPrix()));
                txt_quantité.setText(String.valueOf(selected.getQuantite()));
                txt_categorie.setText(selected.getCategorie());
            }
        });
    }

    
    public void TableRefresh() {
        produitList.clear(); 
        try {
            Connection con = Connect();
            if (con == null) return;
            
            // Requête SELECT
            ResultSet rs = con.prepareStatement("SELECT * FROM produit").executeQuery();
            
            while (rs.next()) {
                Produit p = new Produit();
                p.setId(rs.getInt("id"));
                p.setNom(rs.getString("nom"));
                p.setPrix(rs.getDouble("prix"));
                p.setQuantite(rs.getInt("quantite"));
                p.setCategorie(rs.getString("categorie"));
                
                produitList.add(p);
            }
            // Affichage dans le TableView
            tab_gest_stock.setItems(produitList);
            
        } catch (Exception ex) { 
            System.err.println("Erreur TableRefresh : " + ex.getMessage()); 
        }
    }

    // --- 5. MÉTHODE AJOUTER ---
    @FXML
    void Add(ActionEvent event) {
        Connection con = Connect();
        if (con == null) return;
        try {
            // L'ID est AUTO_INCREMENT, on ne l'insère pas
            PreparedStatement pst = con.prepareStatement("INSERT INTO produit (nom, prix, quantite, categorie) VALUES (?,?,?,?)");
            pst.setString(1, txt_name.getText());
            // Conversion des String en Double et Integer pour la BDD
            pst.setDouble(2, Double.parseDouble(txt_prix.getText()));
            pst.setInt(3, Integer.parseInt(txt_quantité.getText()));
            pst.setString(4, txt_categorie.getText());
            
            pst.executeUpdate(); // Exécution

            TableRefresh(); // Rafraîchissement automatique
            ViderChamps();  // Nettoyage de l'interface
            
        } catch (Exception ex) { 
            System.err.println("Erreur Add : " + ex.getMessage()); 
        }
    }

    // --- 6. MÉTHODE MODIFIER ---
    @FXML
    void Update(ActionEvent event) {
        Produit selected = tab_gest_stock.getSelectionModel().getSelectedItem();
        if (selected == null) return; // Si rien n'est sélectionné, on annule
        
        try {
            Connection con = Connect();
            PreparedStatement pst = con.prepareStatement("UPDATE produit SET nom=?, prix=?, quantite=?, categorie=? WHERE id=?");
            
            pst.setString(1, txt_name.getText());
            pst.setDouble(2, Double.parseDouble(txt_prix.getText()));
            pst.setInt(3, Integer.parseInt(txt_quantité.getText()));
            pst.setString(4, txt_categorie.getText());
            
            // On récupère l'ID du produit sélectionné pour la clause WHERE
            pst.setInt(5, selected.getId()); 
            
            pst.executeUpdate(); // Exécution
            
            TableRefresh(); // Rafraîchissement automatique
            ViderChamps();
            
        } catch (Exception ex) { 
            System.err.println("Erreur Update : " + ex.getMessage()); 
        }
    }

    // --- 7. MÉTHODE SUPPRIMER ---
    @FXML
    void Delete(ActionEvent event) {
        Produit selected = tab_gest_stock.getSelectionModel().getSelectedItem();
        if (selected == null) return;
        
        try {
            Connection con = Connect();
            PreparedStatement pst = con.prepareStatement("DELETE FROM produit WHERE id=?");
            
            // On supprime en se basant sur l'ID
            pst.setInt(1, selected.getId());
            pst.executeUpdate();
            
            TableRefresh(); // Rafraîchissement automatique
            ViderChamps();
            
        } catch (Exception ex) { 
            System.err.println("Erreur Delete : " + ex.getMessage()); 
        }
    }

    // Méthode bonus très utile pour réinitialiser les champs de texte
    private void ViderChamps() {
        txt_name.clear();
        txt_prix.clear();
        txt_quantité.clear();
        txt_categorie.clear();
    }
}