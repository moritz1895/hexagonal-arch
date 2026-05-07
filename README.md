# hexagonal-arch

Annotation vocabulary and ArchUnit rule suite for enforcing [Hexagonal Architecture](https://alistair.cockburn.us/hexagonal-architecture/) (Ports & Adapters) in Java projects.

## Modules

| Module | Description |
|---|---|
| `hexagonal-arch-annotations` | Pure annotation vocabulary — zero runtime dependencies |
| `hexagonal-arch-archunit` | ArchUnit rules that enforce architectural boundaries using the annotations |
| `hexagonal-arch-spring` | Spring integration — `@ArchComponentScan` with JSR-330 scope resolver |

## Annotations

### Meta-annotations

| Annotation | Purpose |
|---|---|
| `@ArchType` | Marks an annotation as an architectural type designator |
| `@ArchComponent` | Marks that annotated classes should be managed as singletons (used by `@ArchComponentScan`) |
| `@PartOfDomainModel` | Marks that annotated classes belong to the domain model |

### Concrete annotations

| Annotation | Meta-annotations | Used on |
|---|---|---|
| `@DomainEntity` | `@ArchType`, `@PartOfDomainModel` | Domain entity classes |
| `@DomainValueObject` | `@ArchType`, `@PartOfDomainModel` | Value object classes/records |
| `@DomainService` | `@ArchType`, `@PartOfDomainModel`, `@ArchComponent` | Stateless domain service classes |
| `@ApplicationService` | `@ArchType`, `@ArchComponent` | Application service / use case classes |
| `@DrivingPort` | `@ArchType` | Inbound port interfaces |
| `@DrivingAdapter` | `@ArchType`, `@ArchComponent` | Inbound adapter classes (REST, UI, etc.) |
| `@InfrastructureServicePort` | `@ArchType` | Outbound port interfaces |
| `@InfrastructureServiceAdapter` | `@ArchType`, `@ArchComponent` | Outbound adapter classes (DB, messaging, etc.) |

## Usage

### 1. Annotate your classes

```java
@DomainEntity
public class Order { ... }

@DomainValueObject
public record OrderId(UUID value) { }

@ApplicationService
public class PlaceOrderService implements PlaceOrderUseCase { ... }

@DrivingPort
public interface PlaceOrderUseCase { ... }

@DrivingAdapter
@RestController
public class OrderController { ... }

@InfrastructureServicePort
public interface OrderRepository { ... }

@InfrastructureServiceAdapter
@Repository
public class JpaOrderRepository implements OrderRepository { ... }
```

### 2. Add ArchUnit rules to your test suite

```java
@AnalyzeClasses(packages = "com.example.myapp")
class HexagonalArchitectureTest {

    @ArchTest
    static final ArchRule domainModelMustNotDependOnApplicationServices =
        HexagonalArchitectureRules.domainModelMustNotDependOnApplicationServices();

    @ArchTest
    static final ArchRule drivingAdaptersMustNotBypassPorts =
        HexagonalArchitectureRules.drivingAdaptersMustNotBypassPorts();
}
```

### 3. Spring wiring (optional)

```java
@ArchComponentScan("com.example.myapp")
@Configuration
public class AppConfig { }
```

`@ArchComponentScan` picks up all classes annotated with `@ArchComponent` (i.e., `@DomainService`, `@ApplicationService`, `@DrivingAdapter`, `@InfrastructureServiceAdapter`) and registers them as Spring beans with the correct JSR-330 scope.

## Requirements

- Java 25
- ArchUnit 1.3+ (for `hexagonal-arch-archunit`)
- Spring Framework 6.2+ (for `hexagonal-arch-spring`)

## Build

```bash
mvn clean install    # build all modules and run tests
mvn test             # run tests only
```
