package fr.esir.omd.ci;

import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.TextArea;
import javafx.scene.control.TextField;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * Contrôleur JavaFX de la vue {@code TaskView.fxml}.
 *
 * <p>Il récupère le titre et la description saisis par l'utilisateur, crée
 * la tâche correspondante et l'exporte dans le format choisi.</p>
 */
public class TaskController {

  /** Logger de la classe. */
  private static final Logger logger = LoggerFactory.getLogger(TaskController.class);

  /** Champ de saisie du titre. */
  @FXML
  private TextField titleField;

  /** Zone de saisie de la description. */
  @FXML
  private TextArea descriptionField;

  /** Bouton d'export JSON. */
  @FXML
  private Button saveJsonButton;

  /** Bouton d'export CSV. */
  @FXML
  private Button saveCsvButton;

  /** Bouton de génération du PDF. */
  @FXML
  private Button savePdfButton;

  /** Gestionnaire des tâches. */
  private final TaskManager manager;

  /** Gestionnaire d'export des fichiers. */
  private final FileHandler fileHandler;

  /**
   * Crée le contrôleur et ses dépendances.
   */
  public TaskController() {
    manager = new TaskManager();
    fileHandler = new FileHandler();
  }

  /**
   * Initialise les actions des boutons. Méthode appelée automatiquement par
   * JavaFX après le chargement du fichier FXML.
   */
  @FXML
  public void initialize() {
    saveJsonButton.setOnAction(e -> saveTask("json"));
    saveCsvButton.setOnAction(e -> saveTask("csv"));
    savePdfButton.setOnAction(e -> saveTask("pdf"));
  }

  /**
   * Crée une tâche à partir des champs saisis et l'enregistre au format demandé.
   *
   * @param format le format d'export : {@code json}, {@code csv} ou {@code pdf}
   */
  private void saveTask(String format) {
    String title = titleField.getText();
    String description = descriptionField.getText();

    if (title.isEmpty() || description.isEmpty()) {
      logger.warn("Les champs Titre et Description doivent etre remplis.");
      return;
    }

    Task task = new Task(title, description, false);
    manager.addTask(task);

    try {
      switch (format) {
        case "json":
          fileHandler.saveAsJson(manager.getTasks(), "tasks.json");
          break;
        case "csv":
          fileHandler.saveAsCsv(manager.getTasks(), "tasks.csv");
          break;
        case "pdf":
          fileHandler.generatePdf(manager.getTasks(), "tasks.pdf");
          break;
        default:
          logger.error("Format non supporte : {}", format);
      }
    } catch (Exception e) {
      logger.error("Erreur lors de l'enregistrement au format {}", format, e);
    }
  }
}
