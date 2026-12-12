package com.dufuna.berlin.jesutomiwoogundare.lekki.service;

import com.dufuna.berlin.jesutomiwoogundare.lekki.repository.SimpleLekkiPropertyRepositoryImpl;
import com.dufuna.berlin.jesutomiwoogundare.model.LekkiProperty;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

@DisplayName("MockLekkiPropertyService")
class MockLekkiPropertyServiceTest {

    private MockLekkiPropertyService service;

    @BeforeEach
    void setUp() {
        service = new MockLekkiPropertyService(new SimpleLekkiPropertyRepositoryImpl());
    }

    private static LekkiProperty property(long id, String type) {
        LekkiProperty property = new LekkiProperty();
        property.setPropertyId(id);
        property.setType(type);
        property.setOwner("Tunde Bello");
        return property;
    }

    @Test
    @DisplayName("Constructor rejects a null repository")
    void constructor_nullRepository_throwsNullPointerException() {
        assertThatThrownBy(() -> new MockLekkiPropertyService(null))
                .isInstanceOf(NullPointerException.class)
                .hasMessageContaining("repository");
    }

    @Test
    @DisplayName("saveProperty stores the property so it can be retrieved")
    void saveProperty_validProperty_canBeRetrieved() {
        LekkiProperty duplex = property(1, "Duplex");

        assertThat(service.saveProperty(duplex)).isSameAs(duplex);
        assertThat(service.getProperty(1)).isEqualTo(duplex);
    }

    @Test
    @DisplayName("saveProperty rejects a null property")
    void saveProperty_nullProperty_throwsIllegalArgumentException() {
        assertThatThrownBy(() -> service.saveProperty(null))
                .isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    @DisplayName("getProperty returns null for a missing ID")
    void getProperty_missingId_returnsNull() {
        assertThat(service.getProperty(7)).isNull();
    }

    @Test
    @DisplayName("getProperties returns an empty list when nothing is saved")
    void getProperties_noProperties_returnsEmptyList() {
        assertThat(service.getProperties()).isEmpty();
    }

    @Test
    @DisplayName("getProperties returns every saved property")
    void getProperties_withProperties_returnsAllProperties() {
        LekkiProperty duplex = property(1, "Duplex");
        LekkiProperty apartment = property(3, "Apartment");
        service.saveProperty(duplex);
        service.saveProperty(apartment);

        assertThat(service.getProperties()).containsExactlyInAnyOrder(duplex, apartment);
    }

    @Test
    @DisplayName("updateProperty replaces an existing property")
    void updateProperty_existingProperty_replacesStoredProperty() {
        service.saveProperty(property(1, "Duplex"));

        service.updateProperty(property(1, "Terrace"));

        assertThat(service.getProperty(1).getType()).isEqualTo("Terrace");
    }

    @Test
    @DisplayName("updateProperty rejects a property whose ID does not exist")
    void updateProperty_missingId_throwsIllegalArgumentException() {
        assertThatThrownBy(() -> service.updateProperty(property(5, "Bungalow")))
                .isInstanceOf(IllegalArgumentException.class);
    }
}
