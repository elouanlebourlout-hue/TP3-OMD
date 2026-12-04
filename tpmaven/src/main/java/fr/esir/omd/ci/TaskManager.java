package fr.esir.omd.ci;

import java.util.ArrayList;
import java.util.List;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * Gère la liste des tâches de l'application.
 */
public class TaskManager {

  /** Logger de la classe. */
  private static final Logger logger = LoggerFactory.getLogger(TaskManager.class);

  /** Liste des tâches gérées. */
  private final List<Task> tasks;

  /**
   * Crée un gestionnaire de tâches vide.
   */
  public TaskManager() {
    tasks = new ArrayList<>();
    logger.trace("Creation d'un nouveau TaskManager");
  }

  /**
   * Ajoute une tâche à la liste.
   *
   * @param task la tâche à ajouter
   */
  public void addTask(Task task) {
    tasks.add(task);
    logger.info("Nouvelle tache ajoutee {}", task.getTitle());
  }

  /**
   * Retourne la liste des tâches.
   *
   * @return la liste des tâches
   */
  public List<Task> getTasks() {
    logger.debug("Recuperation de la liste des {} taches", tasks.size());
    return tasks;
  }
}
