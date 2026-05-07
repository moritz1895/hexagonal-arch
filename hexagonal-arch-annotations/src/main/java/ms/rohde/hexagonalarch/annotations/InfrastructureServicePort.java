package ms.rohde.hexagonalarch.annotations;

import java.lang.annotation.Documented;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

/**
 * Designates an interface as an infrastructure service port (outbound port) — the contract
 * through which the application core reaches out to infrastructure (databases, messaging,
 * external services, etc.).
 *
 * <p>Infrastructure service ports are interfaces defined in the application core;
 * they are implemented by {@link InfrastructureServiceAdapter} classes in the
 * adapter layer.
 */
@Documented
@Retention(RetentionPolicy.RUNTIME)
@Target(ElementType.TYPE)
@ArchType
public @interface InfrastructureServicePort {
}
