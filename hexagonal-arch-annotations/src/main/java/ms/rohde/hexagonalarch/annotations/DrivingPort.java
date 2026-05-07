package ms.rohde.hexagonalarch.annotations;

import java.lang.annotation.Documented;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

/**
 * Designates an interface as a driving port (inbound port) — the contract through
 * which the outside world initiates interaction with the application core.
 *
 * <p>Driving ports are interfaces; they are not container-managed singletons and
 * therefore do not carry {@link ArchComponent}. Implementations are
 * {@link ApplicationService} classes. Callers are {@link DrivingAdapter} classes.
 */
@Documented
@Retention(RetentionPolicy.RUNTIME)
@Target(ElementType.TYPE)
@ArchType
public @interface DrivingPort {
}
