package com.alphorm.controllers;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.time.Instant;
import java.time.LocalDate;
import java.time.ZoneId;
import java.time.format.DateTimeFormatter;
import java.util.Iterator;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Component;

import com.alphorm.models.Event;
import com.alphorm.services.IEventService;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.ButtonType;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.scene.control.TextArea;
import javafx.scene.control.TextField;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.TilePane;
import javafx.scene.layout.VBox;
import javafx.stage.FileChooser;

@Component
public class EventController {
	
	@FXML private TilePane grilleEvenements;  //déclaration de la grille d'évènement
	private final ObservableList<Event> listeEvenements = FXCollections.observableArrayList();
	
	@FXML
	private TextField titreField;
	@FXML
	private TextArea contenuArea;
	@Autowired
	IEventService eventService;
	@FXML
	ImageView imagePreview;
	@FXML
	private ComboBox<String> categorieBox;
	@FXML
	private void initialize(){
		categorieBox.getItems().addAll(
				"Conférence",
				"Atelier",
				"Webinaire",
				"Formation",
				"Finance"
				);
		listeEvenements.setAll(eventService.listEvents()); // appel OpenFeign
		for (Event evt : listeEvenements) {
			VBox carte = creerCarteEvenement(evt);
			grilleEvenements.getChildren().add(carte);		
		}
	}
	// Méthode qui crée une "carte" graphique pour 
	  //afficher un événement
	private VBox creerCarteEvenement(Event evt) {
		
		// Création d'un conteneur vertical (VBox) 
	  	//avec un espacement de 6px entre les enfants
		  VBox carte = new VBox(6);
		  carte.setPrefWidth(280);  // Largeur fixe de la carte : 280px
		  
		  // Style CSS appliqué à la carte 
		  //(fond blanc, bord arrondi, ombre portée, etc.)
		  carte.setStyle("""
		  		-fx-background-color: white;
		  		-fx-border-color: #dee2e6;
		  		-fx-border-radius: 8;
		  		-fx-background-radius: 8;
		  		-fx-padding: 0;
		  		-fx-effect: dropshadow(gaussian, rgba(0,0,0,0.05), 4, 0, 0, 2);		  		
		  		""");
		  
		  // Si l'événement possède une image
		  if(evt.getImage() != null) {
			  
			 // Conversion du tableau de bytes en 
		  	 //objet Image
			  Image img = new Image(new ByteArrayInputStream(evt.getImage()));
			  
			// Création d'une ImageView pour afficher l'image
			  ImageView miniature = new ImageView(img);
			  
			// Dimensions de l'image (280x160)
			  miniature.setFitWidth(280);
			  miniature.setFitHeight(160);
			  
			// Ne pas conserver le ratio original (l'image est forcée à la taille donnée)
			  miniature.setPreserveRatio(false);
			// Rendu plus lisse
			  miniature.setSmooth(true);
			  
			// Style de fond gris clair
			  miniature.setStyle("-fx-background-color: #f0f0f0;");
			// Ajout de l'image à la carte
			  carte.getChildren().add(miniature);
		  }
		  
		  // Conteneur pour le contenu textuel (titre, date, catégorie, etc.)
		  VBox contenuBox = new VBox(4); // espacement de 4px
		  contenuBox.setStyle("-fx-padding: 12 16 12 16;"); // marges internes
		  
		  // Label pour le titre d'évènement
		  Label lblTitre = new Label(evt.getTitre());
		  lblTitre.setStyle("-fx-font-size: 16px, -fx-font-weight: bold; -fx-text-fill: #0d6efd;");
		  
		  //Convertion de la date (java.utile.Date -> LocalDate)
		  LocalDate date = Instant.ofEpochMilli(evt.getPublieLe().getTime())
				  .atZone(ZoneId.systemDefault())
				  .toLocalDate();
		  
		  // Label pour afficher la date formatée
		  Label lblDate = new Label("📅 " + date.format(DateTimeFormatter.ofPattern("dd/MM/yyyy")));
		  lblDate.setStyle("-fx-font-size: 13px; -fx-text-fill: #198754;");
		  
		// Label pour la catégorie de l'événement
	      Label lblCategorie = new Label("📁 " + evt.getCategorie());
	      lblCategorie.setStyle("-fx-font-size: 13px; -fx-text-fill: #fd7e14;");
	      
	   // Label pour le contenu/description de l'événement
	      Label lblContenu = new Label(evt.getContenu());
	      lblContenu.setWrapText(true); // permet de couper le texte sur plusieurs lignes
	      lblContenu.setStyle("""
	          -fx-font-size: 13px;
	          -fx-text-fill: #212529;
	          -fx-background-color: #f8f9fa;
	          -fx-padding: 6;
	          -fx-border-radius: 4;
	          -fx-background-radius: 4;
	      """);
	      
	   // Nombre de vues de l'événement
	      long vues = 0;
	      if(evt.getVues()!=null) {
	    	  vues=evt.getVues().size();
	      }
	      Label lblVues = new Label("👁️ " + vues + " vues");
	      lblVues.setStyle("-fx-font-size: 12px; -fx-text-fill: #6c757d;");
	      
	   // Bouton pour supprimer l'événement
	      Button btnSupprimer = new Button("🗑 Supprimer");
	      btnSupprimer.setStyle("""
	          -fx-background-color: #dc3545;
	          -fx-text-fill: white;
	          -fx-font-size: 12px;
	          -fx-background-radius: 4;
	          -fx-padding: 4 8 4 8;
	      """);
	      btnSupprimer.setOnAction(e->{
	     	 eventService.supprimer(evt.getIdEvent());
	     	 grilleEvenements.getChildren().remove(carte);
	     	 listeEvenements.remove(evt);
	       });
		  
	    // Ajout de tous les labels et du bouton dans le contenuBox
	      contenuBox.getChildren().addAll(lblTitre, lblDate, lblCategorie, lblContenu, lblVues, btnSupprimer);
	      
	   // Ajout du contenuBox dans la carte principale
	      carte.getChildren().add(contenuBox);
	      
	   // Associer l'ID de l'événement à la carte (utile pour retrouver l'événement plus tard)
	      carte.setUserData(evt.getIdEvent());
	      
	   // Afficher une donnée
		  carte.setOnMouseClicked(e -> {
	          titreField.setText(evt.getTitre());   // Afficher le titre de l'article dans le champ de saisie 
	          contenuArea.setText(evt.getContenu()); // Afficher le contenu dans le champ de saisie contenuArea
	          categorieBox.setValue(evt.getCategorie());  // Afficher la categorie dans le combo
	          imagePreview.setImage(evt.getImage() != null ? new Image(new ByteArrayInputStream(evt.getImage())) : null);// Afficher l'image
	          selected=evt;
	          eventSelectedIndex=grilleEvenements.getChildren().indexOf(carte);
		  });
	      
		// Retourner la carte complète
		return carte;
	}
	private Event selected=null;
	private int eventSelectedIndex=-1;
	@FXML
	public void enregistrer(ActionEvent actionEvent) {
		Event e=new Event();
		
		e.setTitre(titreField.getText());
		e.setContenu(contenuArea.getText());
		e.setCategorie(categorieBox.getValue());
		byte[] image = null;
		if(imageFile !=null) {
			try {
				FileInputStream fis= new FileInputStream(imageFile);
				ByteArrayOutputStream bos = new ByteArrayOutputStream();
				byte[] buffer = new byte[1024];
				int read;
				while((read = fis.read(buffer)) != -1) {
					bos.write(buffer, 0, read);
				}
				image =bos.toByteArray();
			} catch (Exception ex) {
				Alert alert = new Alert(Alert.AlertType.ERROR, "Erreur lors du chargement de l'image.", ButtonType.OK);
				alert.showAndWait();
				return;
			}
		}
		e.setImage(image);
		
		if(selected == null) {
			ResponseEntity<Event> resultat = eventService.enregistrer(e);
			System.out.println("TITRE ENREGISTRER" + resultat.getBody().getTitre());
			System.out.println("ID ENREGISTRER" + resultat.getBody().getIdEvent());
			// Suite de l'enregistrement d'un évènement
			listeEvenements.add(resultat.getBody());
			VBox carte = creerCarteEvenement(resultat.getBody());
			grilleEvenements.getChildren().add(carte); 
		}
		else {
			e.setIdEvent(selected.getIdEvent());
        	if(imageFile==null) {
        		e.setImage(selected.getImage());
        	}
        	ResponseEntity<Event> resultat= eventService.modifierEvent(e);
        	VBox nouveau=creerCarteEvenement(resultat.getBody());
        	grilleEvenements.getChildren().set(eventSelectedIndex, nouveau);
        	listeEvenements.set(eventSelectedIndex, selected);
        	System.out.println("Element modifié avec succès");	
		}
		
		titreField.clear();
		contenuArea.clear();
		categorieBox.getSelectionModel().clearSelection();
		imagePreview.setImage(null);
		imageFile = null;
	}
	
	File imageFile;
	@FXML
	private void choisirImage(ActionEvent actionEvent) {
		FileChooser chooser = new FileChooser();
		chooser.setTitle("Selectionner une image");
		chooser.getExtensionFilters().add(new FileChooser.ExtensionFilter("Images", "*.png", "*.jpg", "*.jpeg"));
		imageFile = chooser.showOpenDialog(null);
		if(imageFile != null) {
			imagePreview.setImage(new Image(imageFile.toURI().toString()));
		}
		
	}

}
