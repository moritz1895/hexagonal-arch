package ms.rohde.hexagonalarch.annotations;

import java.lang.annotation.Documented;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

/**
 * Designates a class as an infrastructure service adapter (outbound adapter) — implements
 * an infrastructure service port to connect the application core to a specific
 * infrastructure technology.
 */
@Documented
@Retention(RetentionPolicy.RUNTIME)
@Target(ElementType.TYPE)
@ArchComponent
public @interface InfrastructureServiceAdapter {
}
