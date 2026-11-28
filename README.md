# SmartLib : serveur MCP avec Spring Boot

Projet de Systèmes distribués (ESSAT Gabès, 2026-2027).
Application Spring Boot qui expose la gestion d'une bibliothèque universitaire de deux façons :
une **API REST** et un **serveur MCP** dont les méthodes sont des *tools*.

Une seule logique métier : les contrôleurs REST et les tools MCP appellent les mêmes services.

## Stack

- Java 17+ (Java 21 recommandé)
- Spring Boot 4.x, Spring Web MVC, Spring Data JPA, Validation
- Spring AI (starter MCP server WebMVC), transport Streamable HTTP
- H2 en mode fichier

## Architecture

```
controller (REST /api/**)  ─┐
                            ├─> service ─> repository ─> H2
tools MCP (POST /mcp)      ─┘
```

Packages : `entity`, `repository`, `service`, `controller`, `dto`, `exception`, `config`.

## Lancer le projet

```bash
./mvnw spring-boot:run
```

Le serveur écoute sur le port **8090**. Au premier démarrage, un `CommandLineRunner`
insère 5 livres, 3 adhérents et 3 emprunts (dont un déjà rendu).

- Console H2 : http://localhost:8090/h2-console (JDBC URL : `jdbc:h2:file:./data/smartlib`, utilisateur `sa`)
- Endpoint MCP : `POST http://localhost:8090/mcp`

## Les 10 tools MCP

| Service | Tool | Arguments |
|---|---|---|
| LivreService | `get_all_livres` | |
| LivreService | `get_livre_by_id` | `id` |
| LivreService | `search_livres` | `keyword` |
| LivreService | `add_livre` | `isbn`, `titre`, `auteur`, `nbExemplaires`, `categorie?` |
| LivreService | `delete_livre` | `id` |
| AdherentService | `get_all_adherents` | |
| AdherentService | `add_adherent` | `nom`, `prenom`, `email` |
| EmpruntService | `emprunter_livre` | `adherentId`, `livreId` |
| EmpruntService | `retourner_livre` | `empruntId` |
| EmpruntService | `get_emprunts_adherent` | `adherentId` |

## API REST

| Méthode et route | Tool équivalent |
|---|---|
| `GET /api/livres` (`?q=` pour chercher) | `get_all_livres` / `search_livres` |
| `GET /api/livres/{id}` | `get_livre_by_id` |
| `POST /api/livres` | `add_livre` |
| `DELETE /api/livres/{id}` | `delete_livre` |
| `GET /api/adherents`, `POST /api/adherents` | `get_all_adherents`, `add_adherent` |
| `POST /api/emprunts` | `emprunter_livre` |
| `PUT /api/emprunts/{id}/retour` | `retourner_livre` |
| `GET /api/adherents/{id}/emprunts` | `get_emprunts_adherent` |

Codes : `201` à la création, `404` pour un identifiant inconnu, `400` pour une règle métier ou une donnée invalide.

## Règles métier

- ISBN et email uniques
- Un livre ne peut être emprunté que s'il reste un exemplaire disponible
- Un emprunt déjà rendu ne peut pas être rendu une seconde fois
- Un livre ayant des emprunts ne peut pas être supprimé

## Tests

Testé avec Postman (requête de type MCP : `tools/list` puis `tools/call`),
et avec un assistant IA via un connecteur MCP.
## Démonstration

### Test avec Postman (requête de type MCP)

Connexion à `http://localhost:8090/mcp`, liste des tools et appel de `get_all_adherents` :

![Postman : tools/call get_all_adherents](docs/postman-get-all-adherents.png)

### Test avec un assistant IA (connecteur MCP)

L'assistant choisit lui-même les tools à partir de leurs descriptions.

**Liste des livres** (`get_all_livres`) :

![Liste des livres](docs/chatgpt-liste-livres.png)

![Statistiques du catalogue](docs/chatgpt-statistiques.png)

**Inscription d'un adhérent** (`add_adherent`) :

![Inscription d'un adhérent](docs/chatgpt-inscription-adherent.png)

**Cas d'erreur** : livre inexistant (`ResourceNotFoundException`) :

![Livre introuvable](docs/chatgpt-livre-introuvable.png)

## Auteure

Hayfa Bouali, étudiante ingénieure en Génie Logiciel, ESSAT Gabès.