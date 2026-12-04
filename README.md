# TP3-OMD — Industrialisation du développement logiciel

Projet Maven JavaFX de gestion de tâches (export JSON, CSV et PDF), réalisé dans le cadre du TP OMD (Git, Maven, rapports qualité, SonarQube, Jenkins et CI).

## Commandes principales

Toutes les commandes Maven sont à lancer depuis le dossier `tpmaven/` :

- **Lancer l'interface graphique (JavaFX)** :
  ```bash
  mvn clean javafx:run
  ```
- **Compiler, exécuter les tests (Surefire + JaCoCo), générer le JAR exécutable et les archives ZIP (`src` / `bin`)** :
  ```bash
  mvn clean install
  ```
- **Lancer le JAR exécutable généré** :
  ```bash
  java -jar target/tpmaven-1.0-SNAPSHOT.jar
  ```
- **Générer le site Maven et les rapports (Javadoc, Checkstyle Google, JXR, JaCoCo, PMD/CPD, Changelog)** :
  ```bash
  mvn clean verify site
  ```
  Le site généré se trouve dans `tpmaven/target/site/index.html`.

## Intégration continue

- **GitHub Actions** : [.github/workflows/ci.yml](.github/workflows/ci.yml) exécute `mvn clean verify` et `mvn site` à chaque push/PR ainsi que tous les jours à 1h (`cron: '0 1 * * *'`), puis archive le site, le JAR exécutable, les archives ZIP et le `CHANGELOG.md`.
- **Jenkins** : job Maven configuré sur `tpmaven/pom.xml` (`clean install`) avec build périodique à 1h (`0 1 * * *`) et archivage des artefacts (`.jar`, `-src.zip`, `-bin.zip`).

## Réponses aux questions du sujet

- **Option `-u` (`--set-upstream`) de `git push`** : associe la branche locale à la branche distante correspondante, ce qui permet ensuite d'utiliser simplement `git push` et `git pull` sans préciser `origin <branche>`.
- **Norme Checkstyle par défaut vs Google** : par défaut, `maven-checkstyle-plugin` utilise les conventions Sun (`sun_checks.xml`). Pour imposer la norme Google, on configure `<configLocation>google_checks.xml</configLocation>` dans le plugin.
- **Valeur ajoutée de JXR** : `maven-jxr-plugin` génère une version HTML navigable et numérotée du code source. Couplé à Checkstyle et PMD, il permet de cliquer directement sur un numéro de ligne dans un rapport pour consulter la ligne concernée dans le code.
- **PMD Report vs CPD Report** :
  - **PMD Report** détecte les mauvaises pratiques et patterns d'erreur dans le code (code mort, variables/paramètres inutilisés, complexité excessive, etc.).
  - **CPD Report** (*Copy/Paste Detector*) identifie les blocs de code dupliqués par copier/coller.
