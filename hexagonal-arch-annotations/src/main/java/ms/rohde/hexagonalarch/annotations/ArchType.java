package ms.rohde.hexagonalarch.annotations;

import java.lang.annotation.Documented;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

/**
 * Meta-annotation that marks an annotation as an architectural type designator.
 * All concrete arch annotations ({@link DomainEntity}, {@link ApplicationService}, etc.)
 * carry this meta-annotation, enabling ArchUnit rules to operate on the full set
 * of typed architectural elements uniformly.
 */
@Documented
@Retention(RetentionPolicy.RUNTIME)
@Target(ElementType.ANNOTATION_TYPE)
public @interface ArchType {
}
