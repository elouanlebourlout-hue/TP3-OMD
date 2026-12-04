package fr.esir.omd.ci;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.stage.Stage;

/**
 * Application JavaFX de gestion de tâches.
 *
 * <p>Charge la vue {@code TaskView.fxml} et l'affiche dans la fenêtre
 * principale.</p>
 */
public class App extends Application {

  /**
   * Point d'entrée utilisé par {@code mvn javafx:run}.
   *
   * @param args les arguments de la ligne de commande
   */
  public static void main(String[] args) {
    launch(args);
  }

  /**
   * Construit et affiche la fenêtre principale.
   *
   * @param primaryStage la fenêtre principale fournie par JavaFX
   * @throws Exception si le chargement du fichier FXML échoue
   */
  @Override
  public void start(Stage primaryStage) throws Exception {
    FXMLLoader loader = new FXMLLoader(getClass().getResource("/fr/esir/omd/ci/TaskView.fxml"));
    primaryStage.setTitle("Liste de Tâches");
    primaryStage.setScene(new Scene(loader.load()));
    primaryStage.show();
  }
}
