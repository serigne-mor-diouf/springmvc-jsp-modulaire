# springmvc-jsp

Projet multi-module Maven en architecture en couches (Spring 5.2, Java 11, JPA/Hibernate, PostgreSQL).

## Architecture en couches

```
Présentation (ihm, api, webservices)
        ↓
   Métier (metier)
        ↓
 Persistance (repository)
        ↓
   PostgreSQL
```

- **Couche présentation** — point d'entrée/sortie vers l'extérieur (utilisateur ou système). Elle reçoit une requête, la transmet telle quelle à la couche métier, puis met en forme la réponse (HTML, JSON, XML SOAP). Elle ne contient aucune règle de gestion.
- **Couche métier** — logique de gestion (validations, orchestration, mapping DTO ↔ entité). C'est la seule couche qui « décide ».
- **Couche persistance** — accès aux données via JPA/Hibernate.
- **`common`** — DTOs partagés entre toutes les couches (transverse, ne fait partie d'aucune des trois couches ci-dessus).

## Modules et couche d'appartenance

| Module | Couche | Rôle |
|---|---|---|
| `ihm` | Présentation | Interface web Spring MVC + JSP (pages HTML pour un utilisateur humain) |
| `api` | Présentation | API REST (JAX-RS/RESTEasy) exposant les données en JSON |
| `webservices` | Présentation | Web service SOAP (JAX-WS) exposant les données en XML |
| `metier` | Métier | Services métier (`IResourceService`) et mappers DTO ↔ entité |
| `repository` | Persistance | DAO JPA/Hibernate, configuration `EntityManagerFactory`/`DataSource`, connexion PostgreSQL |
| `common` | Transverse | DTOs partagés (`Resource`) utilisés par toutes les couches |

Les trois modules de présentation (`ihm`, `api`, `webservices`) exposent chacun un canal différent, mais s'appuient sur le **même** module `metier` — la logique de gestion n'est écrite qu'une seule fois.

## Entité gérée

- **Resource** : `id`, `nom`, `nature`, `etat`

## Base de données

Configuration dans [`repository/src/main/resources/db.properties`](repository/src/main/resources/db.properties) :

```
db.url=jdbc:postgresql://localhost:5432/springmvc_jsp
db.username=postgres
db.password=root
```

La table `resource` est créée automatiquement au démarrage (`hibernate.hbm2ddl.auto=update`).

## Lancer les modules

- `ihm` / `webservices` : via le plugin IDE SmartTomcat, ou `mvn cargo:run` pour `webservices` (Cargo est déjà configuré dans son `pom.xml`).
- `api` : servlet RESTEasy auto-enregistrée (Servlet 3.0), à déployer sur un serveur d'applications ou via l'IDE.

http://localhost:8086/api/swagger-ui/

http://localhost:8091/ihm/resources
