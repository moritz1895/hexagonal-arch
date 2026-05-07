package ms.rohde.hexagonalarch.annotations;

import java.lang.annotation.Documented;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

/**
 * Designates a class as an infrastructure service adapter (outbound adapter) — implements
 * an {@link InfrastructureServicePort} to connect the application core to a specific
 * infrastructure technology (JPA, JDBC, REST client, message broker, etc.).
 *
 * <p>Infrastructure service adapters must only be accessed through their corresponding
 * {@link InfrastructureServicePort} interface — never injected or called directly
 * from the application core.
 */
@Documented
@Retention(RetentionPolicy.RUNTIME)
@Target(ElementType.TYPE)
@ArchType
@ArchComponent
public @interface InfrastructureServiceAdapter {
}
