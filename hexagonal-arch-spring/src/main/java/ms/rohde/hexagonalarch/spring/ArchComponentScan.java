package ms.rohde.hexagonalarch.spring;

import org.springframework.context.annotation.ComponentScan;
import org.springframework.core.annotation.AliasFor;
import org.springframework.core.type.filter.TypeFilter;

import java.lang.annotation.Documented;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

/**
 * Enables Spring component scanning restricted to classes whose annotation hierarchy
 * transitively includes {@code @ArchComponent} — i.e. {@code @ApplicationService},
 * {@code @DomainService}, {@code @DrivingAdapter}, and
 * {@code @InfrastructureServiceAdapter}. All discovered beans default to singleton scope.
 *
 * <p>Usage:
 * <pre>{@code
 * @Configuration
 * @ArchComponentScan("com.example.myapp")
 * public class AppConfig { }
 * }</pre>
 */
@Target(ElementType.TYPE)
@Retention(RetentionPolicy.RUNTIME)
@Documented
@ComponentScan(
        useDefaultFilters = false,
        includeFilters = @ComponentScan.Filter(
                type = org.springframework.context.annotation.FilterType.CUSTOM,
                classes = ArchComponentTypeFilter.class
        )
)
public @interface ArchComponentScan {

    /**
     * Base packages to scan. Alias for {@link ComponentScan#basePackages()}.
     */
    @AliasFor(annotation = ComponentScan.class, attribute = "basePackages")
    String[] value() default {};

    /**
     * Base packages to scan. Alias for {@link ComponentScan#basePackages()}.
     */
    @AliasFor(annotation = ComponentScan.class, attribute = "basePackages")
    String[] basePackages() default {};

    /**
     * Type-safe alternative to {@link #basePackages()}.
     * Alias for {@link ComponentScan#basePackageClasses()}.
     */
    @AliasFor(annotation = ComponentScan.class, attribute = "basePackageClasses")
    Class<?>[] basePackageClasses() default {};
}
