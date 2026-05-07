package ms.rohde.hexagonalarch.annotations;

import java.lang.annotation.Documented;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

/**
 * Designates a class as a driving adapter (inbound adapter) — translates external
 * input (HTTP, UI events, CLI, etc.) into calls on a {@link DrivingPort}.
 *
 * <p>Driving adapters must not call {@link ApplicationService} or {@link DomainService}
 * directly — all interaction with the application core must go through a {@link DrivingPort}.
 */
@Documented
@Retention(RetentionPolicy.RUNTIME)
@Target(ElementType.TYPE)
@ArchType
@ArchComponent
public @interface DrivingAdapter {
}
