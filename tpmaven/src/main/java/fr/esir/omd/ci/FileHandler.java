package fr.esir.omd.ci;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.itextpdf.text.Document;
import com.itextpdf.text.DocumentException;
import com.itextpdf.text.Paragraph;
import com.itextpdf.text.pdf.PdfWriter;
import java.io.FileOutputStream;
import java.io.FileWriter;
import java.io.IOException;
import java.util.List;
import org.apache.commons.csv.CSVFormat;
import org.apache.commons.csv.CSVPrinter;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * Exporte une liste de tâches dans différents formats de fichier
 * (JSON, CSV et PDF).
 */
public class FileHandler {

  /** Logger de la classe. */
  private static final Logger logger = LoggerFactory.getLogger(FileHandler.class);

  /**
   * Enregistre les tâches dans un fichier JSON.
   *
   * @param tasks les tâches à enregistrer
   * @param filePath le chemin du fichier de destination
   * @throws IOException si l'écriture du fichier échoue
   */
  public void saveAsJson(List<Task> tasks, String filePath) throws IOException {
    Gson gson = new GsonBuilder().setPrettyPrinting().create();
    try (FileWriter writer = new FileWriter(filePath)) {
      gson.toJson(tasks, writer);
    }
    logger.info("{} tache(s) enregistree(s) en JSON dans {}", tasks.size(), filePath);
  }

  /**
   * Enregistre les tâches dans un fichier CSV.
   *
   * @param tasks les tâches à enregistrer
   * @param filePath le chemin du fichier de destination
   * @throws IOException si l'écriture du fichier échoue
   */
  public void saveAsCsv(List<Task> tasks, String filePath) throws IOException {
    CSVFormat format = CSVFormat.DEFAULT.builder()
        .setHeader("Title", "Description", "Completed")
        .build();
    try (CSVPrinter printer = new CSVPrinter(new FileWriter(filePath), format)) {
      for (Task task : tasks) {
        printer.printRecord(task.getTitle(), task.getDescription(), task.isCompleted());
      }
    }
    logger.info("{} tache(s) enregistree(s) en CSV dans {}", tasks.size(), filePath);
  }

  /**
   * Génère un document PDF contenant les tâches.
   *
   * @param tasks les tâches à inclure dans le PDF
   * @param filePath le chemin du fichier PDF à générer
   * @throws DocumentException si la création du document PDF échoue
   * @throws IOException si l'écriture du fichier échoue
   */
  public void generatePdf(List<Task> tasks, String filePath)
      throws DocumentException, IOException {
    Document document = new Document();
    // Le PdfWriter ferme lui-même le flux de sortie lors de document.close()
    PdfWriter.getInstance(document, new FileOutputStream(filePath));
    document.open();
    try {
      for (Task task : tasks) {
        document.add(new Paragraph("Title: " + task.getTitle()));
        document.add(new Paragraph("Description: " + task.getDescription()));
        document.add(new Paragraph("Completed: " + task.isCompleted()));
        document.add(new Paragraph("\n"));
      }
    } finally {
      document.close();
    }
    logger.info("PDF de {} tache(s) genere dans {}", tasks.size(), filePath);
  }
}
