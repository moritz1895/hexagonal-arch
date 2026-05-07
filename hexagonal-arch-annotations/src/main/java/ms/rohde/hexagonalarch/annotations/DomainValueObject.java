package ms.rohde.hexagonalarch.annotations;

import java.lang.annotation.Documented;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

/**
 * Designates a class or record as a domain value object — an immutable object
 * defined entirely by its attributes, with no distinct identity.
 *
 * <p>Classes annotated with {@code @DomainValueObject} belong to the domain model
 * and must not depend on Spring, JPA, or any infrastructure framework.
 */
@Documented
@Retention(RetentionPolicy.RUNTIME)
@Target(ElementType.TYPE)
@ArchType
@PartOfDomainModel
public @interface DomainValueObject {
}
