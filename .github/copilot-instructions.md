# Gestion Coiffeur - AI Coding Agent Instructions

## Project Overview
**Gestion Coiffeur** is a full-stack salon management system: Java Spring Boot REST API backend + Angular 19.2 frontend with SSR enabled. The application manages clients, hairdressers, services (prestations), appointments (rendezvous), and payments in French.

Stack:
- **Backend**: Spring Boot 3.3 (Java 17), H2 in-memory database, Maven
- **Frontend**: Angular 19.2 (standalone components), TypeScript 5.7, npm
- **Backend API**: Runs on port **8081** at `http://localhost:8081/`
- **Frontend dev server**: Runs on port **4200**

---

## Architecture & Domain Model

### 5-Module Domain (Controllers → Services → Repositories → Entities)
Each module follows the same layered pattern:

```
src/main/java/com/coiffeur/
├── controllers/        # @RestController endpoints
├── services/          # @Service business logic (validation, orchestration)
├── repositories/      # JpaRepository (CRUD auto-generated)
└── entities/          # @Entity JPA models with relationships
```

**Core Entities** and their relationships:
- **Client** (`idClient`): nom, prenom, telephone, email, adresse
  - `@OneToMany` → RendezVous (one client has many appointments)
- **Coiffeur** (`idCoiffeur`): salon hairdressers  
- **Prestation** (`idPrestation`): services offered (haircut, coloring, etc.)
- **RendezVous** (`idRendezVous`): appointments linking Client → Coiffeur → Prestation
- **Paiement** (`idPaiement`): payment records

### Database
- **Type**: H2 in-memory (defined in [application.properties](../app-gestion/src/main/resources/application.properties))
- **DDL Strategy**: `create-drop` (recreated on each startup – data NOT persisted)
- **SQL Logging**: Enabled (`spring.jpa.show-sql=true`)
- **Console**: H2 web console available at `/h2-console`

---

## Key Coding Patterns

### Backend (Java)

**Controller Pattern** (e.g., [ClientController.java](../app-gestion/src/main/java/com/coiffeur/controllers/ClientController.java)):
```java
@RestController
@RequestMapping("/api/clients")
public class ClientController {
    @Autowired
    private ClientService service;
    
    @PostMapping
    public ResponseEntity<?> creerClient(@RequestBody Client client) {
        // Input validation
        if (client == null) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST)
                .body(Map.of("message", "Les données du client sont requises"));
        }
        try {
            return ResponseEntity.status(HttpStatus.CREATED).body(service.sauvegarderClient(client));
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                .body(Map.of("message", "Erreur: " + e.getMessage()));
        }
    }
}
```
- Return `ResponseEntity<?>` for mixed response types (avoid raw generics if possible)
- Always validate input before processing
- Wrap errors in `HashMap<String, String>` with "message" key
- Use French method names: `creer*`, `obtenir*`, `lister*`, `supprimer*`, `mettreAJour*`

**Service Pattern** (e.g., [ClientService.java](../app-gestion/src/main/java/com/coiffeur/services/ClientService.java)):
```java
@Service
public class ClientService {
    @Autowired private ClientRepository repository;
    
    public Client sauvegarderClient(Client client) {
        if (client == null) throw new IllegalArgumentException("...");
        return repository.save(client);
    }
}
```
- Validate in service layer (throw `IllegalArgumentException` for invalid IDs/nulls)
- Delegate persistence to repository
- Add JavaDoc comments on public methods

**Repository**: Auto-generated CRUD, extend `JpaRepository<Entity, ID>`

### Frontend (Angular)

**Service Pattern** (e.g., [client.service.ts](../gestion-coiffeur-front/src/app/app/clients/client.service.ts)):
```typescript
@Injectable({ providedIn: 'root' })
export class ClientService {
  private apiUrl = 'http://localhost:8080/api/clients'; // ⚠️ Note: Port 8080 (see issue below)
  
  constructor(private http: HttpClient) {}
  
  getClients(): Observable<Client[]> {
    return this.http.get<Client[]>(this.apiUrl);
  }
}
```
- Service wraps `HttpClient`
- Define interfaces for API response shapes
- Use typed `Observable<T>` returns

**Component Pattern** (e.g., [clients.component.ts](../gestion-coiffeur-front/src/app/app/clients/clients.component.ts)):
```typescript
@Component({
  selector: 'app-clients',
  imports: [],  // Standalone: explicitly import dependencies
  templateUrl: './clients.component.html',
  styleUrl: './clients.component.css'
})
export class ClientsComponent { }
```
- Use standalone components (no NgModule)
- Import required modules in `imports` array
- Use separate template/style files (not inline)

**Routing**: Defined in [app.routes.ts](../gestion-coiffeur-front/src/app/app.routes.ts)
- Path routes for 5 main features: `clients`, `rendezvous`, `prestations`, `paiement`, `coiffeur`
- Default redirect to `clients`

---

## Critical Configuration Issues & Notes

⚠️ **Port Mismatch**: 
- Backend application.properties: `server.port=8081`
- Frontend ClientService: `apiUrl = 'http://localhost:8080/...'`
- **Fix needed**: Update ClientService to use port 8081, or add proxy configuration in Angular dev server

🔄 **CORS**: Not yet configured – may be needed if frontend/backend run on different ports in production

📦 **H2 Database**: Data resets on startup (`create-drop`). Consider switching to persistent DB (MySQL/PostgreSQL) for production

---

## Build & Run Commands

### Backend (Java/Spring Boot)
```bash
cd app-gestion
mvn clean package          # Build JAR
mvn spring-boot:run        # Run dev server (port 8081)
mvn test                   # Run tests
```

### Frontend (Angular)
```bash
cd gestion-coiffeur-front
npm install               # Install dependencies
npm start                 # Dev server (ng serve, port 4200)
npm run build            # Production build (dist/)
npm test                 # Karma tests
```

---

## Common Development Workflows

**Adding a new feature**:
1. Create `@Entity` in `app-gestion/src/main/java/com/coiffeur/entities/`
2. Create `@Repository extends JpaRepository<T, ID>` 
3. Create `@Service` with business logic
4. Create `@RestController @RequestMapping("/api/...")` with CRUD endpoints
5. Add `@Injectable() export class XyzService` in Angular with HttpClient
6. Add component, template, and route

**Testing API endpoints**:
- Use H2 console at `http://localhost:8081/h2-console` (JDBC URL: `jdbc:h2:mem:fastcar_db`)
- Check SQL logs in console (enabled)

---

## Language & Naming Conventions
- **French everywhere**: Class names, method names, variable names, comments use French
- **Entities**: PascalCase (`Client`, `RendezVous`), ID fields like `idClient`
- **Methods**: camelCase with French verbs (`sauvegarder`, `obtenir`, `lister`, `supprimer`, `mettreAJour`)
- **Comments**: JavaDoc in English; inline comments in French per existing code
