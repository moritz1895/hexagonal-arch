package ms.rohde.hexagonalarch.spring;

import ms.rohde.hexagonalarch.annotations.ArchComponent;
import org.springframework.core.type.classreading.MetadataReader;
import org.springframework.core.type.classreading.MetadataReaderFactory;
import org.springframework.core.type.filter.TypeFilter;

import java.io.IOException;

/**
 * Spring {@link TypeFilter} that matches classes whose annotation hierarchy
 * transitively includes {@link ArchComponent}.
 *
 * <p>Matches {@code @ApplicationService}, {@code @DomainService},
 * {@code @DrivingAdapter}, and {@code @InfrastructureServiceAdapter}.
 * Does not match {@code @DomainEntity}, {@code @DomainValueObject},
 * or port interfaces.
 */
public class ArchComponentTypeFilter implements TypeFilter {

    @Override
    public boolean match(MetadataReader metadataReader, MetadataReaderFactory metadataReaderFactory)
            throws IOException {
        return metadataReader.getAnnotationMetadata()
                .isAnnotated(ArchComponent.class.getName());
    }
}
