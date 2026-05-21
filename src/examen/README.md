# 📦 JavaFX Stock Manager

Une application de bureau (Desktop App) développée en JavaFX permettant la gestion complète de l'inventaire d'un magasin (CRUD). 

## 🛠️ Fonctionnalités
* **Create :** Ajout de nouveaux produits (Nom, Prix, Quantité, Catégorie).
* **Read :** Affichage dynamique de l'inventaire dans un TableView.
* **Update :** Modification instantanée des informations d'un produit sélectionné.
* **Delete :** Suppression sécurisée d'un produit.
* **Double-Clic :** Sélection rapide d'une ligne pour auto-remplir les champs de saisie.

## 💻 Technologies Utilisées
* **Frontend :** JavaFX (Scene Builder, FXML, CSS)
* **Backend :** Java (JDK)
* **Base de données :** MySQL (Pilote JDBC `mysql-connector-j`)
* **Architecture :** MVC (Model-View-Controller)

## 🚀 Comment lancer le projet
1. Cloner ce dépôt sur votre machine locale.
2. Importer le fichier `stock_app.sql` dans votre serveur MySQL (ex: XAMPP).
3. Ouvrir le projet dans NetBeans ou IntelliJ.
4. S'assurer que la bibliothèque `mysql-connector-j` est bien ajoutée au Build Path.
5. Lancer la classe principale.