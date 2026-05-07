package ms.rohde.hexagonalarch.annotations;

import java.lang.annotation.Documented;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

/**
 * Designates a class as a domain service — a stateless operation that belongs
 * to the domain model but does not fit naturally within a single entity or value object.
 *
 * <p>Domain services are singleton components ({@link ArchComponent}) and are
 * part of the domain model ({@link PartOfDomainModel}). They must not depend on
 * Spring, JPA, or any infrastructure framework.
 */
@Documented
@Retention(RetentionPolicy.RUNTIME)
@Target(ElementType.TYPE)
@ArchType
@PartOfDomainModel
@ArchComponent
public @interface DomainService {
}
