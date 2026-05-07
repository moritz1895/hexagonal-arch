package ms.rohde.hexagonalarch.annotations;

import java.lang.annotation.Documented;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

/**
 * Designates a class as an application service — orchestrates domain logic
 * and outbound port calls to fulfil a use case.
 */
@Documented
@Retention(RetentionPolicy.RUNTIME)
@Target(ElementType.TYPE)
@ArchComponent
public @interface ApplicationService {
}
