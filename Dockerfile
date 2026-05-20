# --- ÉTAPE 1 : Compilation avec Maven ---
FROM maven:3.8.8-eclipse-temurin-17 AS build

WORKDIR /app

# Copie du fichier pom.xml seul pour mettre les dépendances en cache Docker
COPY pom.xml .

# CORRECTION : Commande Maven propre pour télécharger les dépendances hors-ligne
RUN mvn dependency:go-offline

# Copie du code source
COPY src ./src

# Compilation et packaging du projet sans exécuter les tests réels
RUN mvn clean package -DskipTests

# --- ÉTAPE 2 : Environnement d'exécution (Runtime) ---
FROM eclipse-temurin:17-jre-alpine

WORKDIR /app

# Copie du fichier JAR généré à l'étape précédente (cible le dossier target)
COPY --from=build /app/target/*.jar app.jar

# Le backend écoute sur le port 8081
EXPOSE 8081

# Lancement de l'application Spring Boot
ENTRYPOINT ["java", "-jar", "app.jar"]