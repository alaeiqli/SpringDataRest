## 🚀 Étapes pour exécuter le Backend

Le backend est configuré pour communiquer avec une base de données MariaDB. Vous pouvez l'exécuter de deux manières différentes :

### Option A : Exécution avec Docker (Recommandé)

1.  Assurez-vous que Docker Desktop est démarré et qu'un serveur MariaDB tourne sur votre machine hôte (port `3306`) avec une base de données nommée `springboot`.
2. **Cloner le projet** :
   ```bash
   git clone [https://github.com/alaeiqli/SpringDataRest.git](https://github.com/alaeiqli/SpringDataRest.git)
   cd SpringDataRest

3.**Construire l'image Docker** :
docker build -t springboot-voiture-backend .

4.**Lancer le conteneur** :
docker run -d -p 8081:8081 --name backend-app springboot-voiture-backend

### Option B : Exécution Locale (Recommandé):
**Ouvrez le fichier src/main/resources/application.properties.**
**Modifiez l'URL de la base de données pour cibler localhost à la place du réseau virtuel Docker** :
******   spring.datasource.url=jdbc:mariadb://localhost:3306/springboot *******

**Lancez l'application directement depuis votre IDE via la classe principale SpringDataRestApplication.**
