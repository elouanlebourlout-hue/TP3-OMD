package fr.esir.omd.ci;

/**
 * Point d'entrée du jar exécutable.
 *
 * <p>Lorsque la classe principale d'un jar hérite de
 * {@link javafx.application.Application}, Java refuse de la lancer depuis le
 * classpath (« JavaFX runtime components are missing »). Cette classe, qui
 * n'hérite pas de {@code Application}, contourne ce problème en déléguant à
 * {@link App#main(String[])}.</p>
 */
public final class Launcher {

  /** Classe utilitaire : pas d'instance. */
  private Launcher() {
  }

  /**
   * Lance l'application JavaFX.
   *
   * @param args les arguments de la ligne de commande
   */
  public static void main(String[] args) {
    App.main(args);
  }
}
