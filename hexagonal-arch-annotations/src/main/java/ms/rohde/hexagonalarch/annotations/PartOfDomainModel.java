package ms.rohde.hexagonalarch.annotations;

import java.lang.annotation.Documented;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

/**
 * Meta-annotation that marks an architectural type as belonging to the domain model.
 *
 * <p>Carried by {@link DomainEntity}, {@link DomainValueObject}, and {@link DomainService}.
 * ArchUnit rules use this meta-annotation to enforce that domain model classes
 * are free of framework dependencies and infrastructure concerns.
 */
@Documented
@Retention(RetentionPolicy.RUNTIME)
@Target(ElementType.ANNOTATION_TYPE)
public @interface PartOfDomainModel {
}
