package ms.rohde.hexagonalarch.spring;

import ms.rohde.hexagonalarch.spring.fixtures.AComponent;
import ms.rohde.hexagonalarch.spring.fixtures.ADomainEntity;
import ms.rohde.hexagonalarch.spring.fixtures.ADomainService;
import ms.rohde.hexagonalarch.spring.fixtures.ADomainValueObject;
import ms.rohde.hexagonalarch.spring.fixtures.ADrivingAdapter;
import ms.rohde.hexagonalarch.spring.fixtures.AnInfrastructureServiceAdapter;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.core.io.DefaultResourceLoader;
import org.springframework.core.type.classreading.MetadataReader;
import org.springframework.core.type.classreading.SimpleMetadataReaderFactory;

import static org.assertj.core.api.Assertions.assertThat;

class ArchComponentTypeFilterTest {

    private ArchComponentTypeFilter filter;
    private SimpleMetadataReaderFactory readerFactory;

    @BeforeEach
    void setUp() {
        filter = new ArchComponentTypeFilter();
        readerFactory = new SimpleMetadataReaderFactory(new DefaultResourceLoader());
    }

    @Test
    void match_givenApplicationService_thenMatches() throws Exception {
        assertThat(filter.match(readerFor(AComponent.class), readerFactory)).isTrue();
    }

    @Test
    void match_givenDomainService_thenMatches() throws Exception {
        assertThat(filter.match(readerFor(ADomainService.class), readerFactory)).isTrue();
    }

    @Test
    void match_givenDrivingAdapter_thenMatches() throws Exception {
        assertThat(filter.match(readerFor(ADrivingAdapter.class), readerFactory)).isTrue();
    }

    @Test
    void match_givenInfrastructureServiceAdapter_thenMatches() throws Exception {
        assertThat(filter.match(readerFor(AnInfrastructureServiceAdapter.class), readerFactory)).isTrue();
    }

    @Test
    void match_givenDomainEntity_thenDoesNotMatch() throws Exception {
        assertThat(filter.match(readerFor(ADomainEntity.class), readerFactory)).isFalse();
    }

    @Test
    void match_givenDomainValueObject_thenDoesNotMatch() throws Exception {
        assertThat(filter.match(readerFor(ADomainValueObject.class), readerFactory)).isFalse();
    }

    private MetadataReader readerFor(Class<?> clazz) throws Exception {
        return readerFactory.getMetadataReader(clazz.getName());
    }
}
