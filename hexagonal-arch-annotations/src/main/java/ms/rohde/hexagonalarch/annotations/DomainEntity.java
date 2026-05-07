package ms.rohde.hexagonalarch.annotations;

import java.lang.annotation.Documented;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

/**
 * Designates a class as a domain entity — an object with a distinct identity
 * that persists over time and through state changes.
 *
 * <p>Classes annotated with {@code @DomainEntity} belong to the domain model
 * and must not depend on Spring, JPA, or any infrastructure framework.
 */
@Documented
@Retention(RetentionPolicy.RUNTIME)
@Target(ElementType.TYPE)
@ArchType
@PartOfDomainModel
public @interface DomainEntity {
}
