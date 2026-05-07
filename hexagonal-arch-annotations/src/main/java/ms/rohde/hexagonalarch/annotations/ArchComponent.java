package ms.rohde.hexagonalarch.annotations;

import java.lang.annotation.Documented;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

/**
 * Meta-annotation that marks an architectural type as a singleton component —
 * a concrete class that should be managed by a dependency injection container.
 *
 * <p>Carried by {@link DomainService}, {@link ApplicationService},
 * {@link DrivingAdapter}, and {@link InfrastructureServiceAdapter}.
 * Not carried by value objects, entities, or port interfaces, which are
 * not container-managed singletons.
 *
 * <p>The {@code hexagonal-arch-spring} module uses this meta-annotation as a
 * filter in {@code @ArchComponentScan} to register beans automatically.
 */
@Documented
@Retention(RetentionPolicy.RUNTIME)
@Target(ElementType.ANNOTATION_TYPE)
public @interface ArchComponent {
}
