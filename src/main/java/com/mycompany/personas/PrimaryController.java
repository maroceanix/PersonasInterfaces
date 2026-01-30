package com.mycompany.personas;

import java.io.IOException;
import java.net.URL;
import java.util.ResourceBundle;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.input.MouseEvent;
import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;

public class PrimaryController implements Initializable{
@FXML
private Button modificar, eliminar, agregarPer;
@FXML
private TextField nombreText, apellidosText, edadText;
@FXML
private TableView tabla;
@FXML
private TableColumn nombre, apellidos, edad;
@FXML
private ObservableList<Persona> personas;

@Override
public void initialize(URL url, ResourceBundle resourceBundle){
     personas = FXCollections.observableArrayList();
    //LO DE ABAJO TIENE QUE COINCIDIR CON COMO SEA EL MODELO DE LA PERSONA EN ESTE CASO
        nombre.setCellValueFactory(new PropertyValueFactory("nombre"));
        apellidos.setCellValueFactory(new PropertyValueFactory("apellidos"));
        edad.setCellValueFactory(new PropertyValueFactory("edad"));
}


@FXML
public void agregacion(ActionEvent actionevent){    
    String nombrePer= nombreText.getText();
    String apellidosPer= apellidosText.getText();
    int edadPer= Integer.parseInt(edadText.getText());
    
    Persona p1= new Persona(nombrePer, apellidosPer, edadPer);
    if(!personas.contains(p1)){
        personas.add(p1);
        tabla.setItems(personas);
        
        guardarEnArchivo();
        
        Alert alerta=new Alert (Alert.AlertType.INFORMATION);
        alerta.setHeaderText(null);
        alerta.setTitle("Info");
        alerta.setContentText("Persona añadida correctamente");
        alerta.showAndWait();
        
        nombreText.setText("");
        apellidosText.setText("");
        edadText.setText("");
    }
    
    
}
   public void seleccionar(MouseEvent mouseEvent) {
    // Obtengo la persona seleccionada en el TableView tblPersonas
    Persona p =(Persona) tabla.getSelectionModel().getSelectedItem();
    // Si no es nula actualizo los campos
    if (p != null) {
    nombreText.setText(p.getNombre());
    apellidosText.setText(p.getApellidos());
    edadText.setText(p.getEdad() + "");
    }
}
   @FXML
   private void modificar(ActionEvent event) {
    // Obtengo la persona seleccionada en el TableView tblPersonas
    Persona p = (Persona) tabla.getSelectionModel().getSelectedItem();
    // Si la persona es nula, lanzo error
    if (p == null) {
    Alert alert = new Alert(Alert.AlertType.ERROR);
    alert.setHeaderText(null);
    alert.setTitle("Error");
    
    alert.setContentText("Debes seleccionar una persona");
    alert.showAndWait();
    } else {
        try {
        // Obtengo los datos del formulario
        String nombre = nombreText.getText();
        String apellidos = apellidosText.getText();
        int edad = Integer.parseInt(edadText.getText());
        // Creo una persona
        Persona aux = new Persona(nombre, apellidos, edad);
        // Compruebo si la persona esta en el lista
        if (!personas.contains(aux)) {
            // Modifico el objeto
            p.setNombre(aux.getNombre());
            p.setApellidos(aux.getApellidos());
            p.setEdad(aux.getEdad());
            // Refresco la tabla
            tabla.refresh();
            Alert alert = new Alert(Alert.AlertType.INFORMATION);
            alert.setHeaderText(null);
            alert.setTitle("Info");
            alert.setContentText("Persona modificada");
            alert.showAndWait();
    } else {
        Alert alert = new Alert(Alert.AlertType.ERROR);
        alert.setHeaderText(null);
        alert.setTitle("Error");
        alert.setContentText("La persona existe");
        alert.showAndWait();
        }
    } catch (NumberFormatException e) {
        Alert alert = new Alert(Alert.AlertType.ERROR);
        alert.setHeaderText(null);
        alert.setTitle("Error");
        alert.setContentText("Formato incorrecto");
        alert.showAndWait();
        }
    }
}
   
   @FXML
    private void eliminar(ActionEvent event) {
    // Obtengo la persona seleccionada
    Persona p = (Persona) tabla.getSelectionModel().getSelectedItem();
    // Si la persona es nula, lanzo error
    if (p == null) {
    Alert alert = new Alert(Alert.AlertType.ERROR);
    alert.setHeaderText(null);
    alert.setTitle("Error");
    alert.setContentText("Debes seleccionar una persona");
    alert.showAndWait();
    } else {
    // La elimino de la lista
    personas.remove(p);
    // Refresco la lista
    tabla.refresh();
    Alert alert = new Alert(Alert.AlertType.INFORMATION);
    alert.setHeaderText(null);
    alert.setTitle("Info");
    alert.setContentText("Persona eliminada");
    alert.showAndWait();
        }
        }
    private void guardarEnArchivo() {
    try (BufferedWriter writer = new BufferedWriter(new FileWriter("personas.txt"))) {
        for (Persona p : personas) {
            // Guardamos los datos separados por comas o el formato que sea
            writer.write(p.getNombre() + "," + p.getApellidos() + "," + p.getEdad());
            writer.newLine();
        }
    } catch (IOException e) {
        Alert alert = new Alert(Alert.AlertType.ERROR);
        alert.setTitle("Error de archivo");
        alert.setContentText("No se pudo guardar la información: " + e.getMessage());
        alert.showAndWait();
        }
    }
}
