package com.dufuna.berlin.jesutomiwoogundare.lekki.repository;

import com.dufuna.berlin.jesutomiwoogundare.model.LekkiProperty;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

@DisplayName("SimpleLekkiPropertyRepositoryImpl")
class SimpleLekkiPropertyRepositoryImplTest {

    private SimpleLekkiPropertyRepositoryImpl repository;

    @BeforeEach
    void setUp() {
        repository = new SimpleLekkiPropertyRepositoryImpl();
    }

    private static LekkiProperty property(long id, String type) {
        LekkiProperty property = new LekkiProperty();
        property.setPropertyId(id);
        property.setType(type);
        property.setAddress(id + " Admiralty Way, Lekki Phase 1, Lagos");
        property.setOwner("Ada Obi");
        return property;
    }

    @Test
    @DisplayName("save stores the property and returns it")
    void save_validProperty_storesAndReturnsProperty() {
        LekkiProperty duplex = property(1, "Duplex");

        LekkiProperty saved = repository.save(duplex);

        assertThat(saved).isSameAs(duplex);
        assertThat(repository.findById(1)).isEqualTo(duplex);
    }

    @Test
    @DisplayName("save rejects a null property")
    void save_nullProperty_throwsIllegalArgumentException() {
        assertThatThrownBy(() -> repository.save(null))
                .isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    @DisplayName("findById returns the property with the given ID")
    void findById_existingId_returnsProperty() {
        repository.save(property(1, "Duplex"));
        repository.save(property(2, "Bungalow"));

        assertThat(repository.findById(2).getType()).isEqualTo("Bungalow");
    }

    @Test
    @DisplayName("findById returns null for a missing ID")
    void findById_missingId_returnsNull() {
        repository.save(property(1, "Duplex"));

        assertThat(repository.findById(99)).isNull();
    }

    @Test
    @DisplayName("findAll returns an empty list when nothing is saved")
    void findAll_emptyRepository_returnsEmptyList() {
        assertThat(repository.findAll()).isEmpty();
    }

    @Test
    @DisplayName("findAll returns every saved property")
    void findAll_withProperties_returnsAllProperties() {
        LekkiProperty duplex = property(1, "Duplex");
        LekkiProperty bungalow = property(2, "Bungalow");
        repository.save(duplex);
        repository.save(bungalow);

        assertThat(repository.findAll()).containsExactlyInAnyOrder(duplex, bungalow);
    }

    @Test
    @DisplayName("update replaces an existing property")
    void update_existingProperty_replacesStoredProperty() {
        repository.save(property(1, "Duplex"));
        LekkiProperty changed = property(1, "Penthouse");

        LekkiProperty updated = repository.update(changed);

        assertThat(updated).isSameAs(changed);
        assertThat(repository.findById(1).getType()).isEqualTo("Penthouse");
        assertThat(repository.findAll()).hasSize(1);
    }

    @Test
    @DisplayName("update rejects a property whose ID does not exist")
    void update_missingId_throwsIllegalArgumentException() {
        assertThatThrownBy(() -> repository.update(property(42, "Terrace")))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("42");
    }

    @Test
    @DisplayName("update rejects a null property")
    void update_nullProperty_throwsIllegalArgumentException() {
        assertThatThrownBy(() -> repository.update(null))
                .isInstanceOf(IllegalArgumentException.class);
    }
}
