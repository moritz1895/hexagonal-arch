package ms.rohde.hexagonalarch.annotations;

import java.lang.annotation.Documented;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

/**
 * Designates a class as an application service — orchestrates domain logic
 * and outbound port calls to fulfil a use case. Lives in the application core,
 * outside the domain model.
 *
 * <p>Application services are singleton components ({@link ArchComponent}).
 * They must not depend on driving adapters or infrastructure adapter implementations —
 * only on domain objects and port interfaces.
 */
@Documented
@Retention(RetentionPolicy.RUNTIME)
@Target(ElementType.TYPE)
@ArchType
@ArchComponent
public @interface ApplicationService {
}
