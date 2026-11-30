package com.dufuna.berlin.jesutomiwoogundare.lekki;

import com.dufuna.berlin.jesutomiwoogundare.lekki.repository.SimpleLekkiPropertyRepository;
import com.dufuna.berlin.jesutomiwoogundare.lekki.repository.SimpleLekkiPropertyRepositoryImpl;
import com.dufuna.berlin.jesutomiwoogundare.lekki.service.LekkiPropertyService;
import com.dufuna.berlin.jesutomiwoogundare.lekki.service.MockLekkiPropertyService;
import com.dufuna.berlin.jesutomiwoogundare.model.LekkiProperty;

import java.time.LocalDate;
import java.util.List;

public class MockLekkiPropertyApp {

    public static void main(String[] args) {
        SimpleLekkiPropertyRepository repository = new SimpleLekkiPropertyRepositoryImpl();
        LekkiPropertyService service = new MockLekkiPropertyService(repository);

        String[] addresses = {
                "12 Admiralty Way, Lekki Phase 1, Lagos",
                "5 Fola Osibo Street, Lekki Phase 1, Lagos",
                "22 Chevron Drive, Lekki, Lagos"
        };
        String[] types = {"Duplex", "Bungalow", "Apartment"};
        String[] owners = {"Ada Obi", "Tunde Bello", "Chinedu Eze"};
        int[] bedrooms = {4, 3, 2};

        System.out.println("=== Saving properties ===");
        for (int i = 0; i < addresses.length; i++) {
            LekkiProperty property = createProperty(
                    i + 1, addresses[i], types[i], owners[i], bedrooms[i]);
            LekkiProperty saved = service.saveProperty(property);
            System.out.println("Saved property " + saved.getPropertyId() + " (" + saved.getType() + ")");
        }

        System.out.println();
        System.out.println("=== Retrieving property with ID 2 ===");
        LekkiProperty found = service.getProperty(2L);
        System.out.println(found);

        System.out.println();
        System.out.println("=== Retrieving all properties ===");
        List<LekkiProperty> allProperties = service.getProperties();
        System.out.println("Total properties: " + allProperties.size());
        for (LekkiProperty property : allProperties) {
            System.out.println(property);
        }

        System.out.println();
        System.out.println("=== Updating property with ID 3 ===");
        LekkiProperty updated = createProperty(
                3, "22 Chevron Drive, Lekki, Lagos", "Apartment", "Chinedu Eze", 3);
        updated.setDescription("Renovated with an extra bedroom");
        service.updateProperty(updated);
        System.out.println("After update: " + service.getProperty(3L));

        System.out.println();
        System.out.println("=== Edge cases ===");
        System.out.println("Property with ID 99: " + service.getProperty(99L));
        try {
            service.updateProperty(createProperty(99, "Unknown", "Unknown", "Unknown", 0));
        } catch (IllegalArgumentException e) {
            System.out.println("Update failed: " + e.getMessage());
        }
    }

    private static LekkiProperty createProperty(long id, String address, String type,
                                                String owner, int bedrooms) {
        LekkiProperty property = new LekkiProperty();
        property.setPropertyId(id);
        property.setAddress(address);
        property.setType(type);
        property.setOwner(owner);
        property.setNoOfBedrooms(bedrooms);
        property.setNoOfSittingRooms(1);
        property.setNoOfKitchens(1);
        property.setNoOfBathrooms(bedrooms);
        property.setNoOfToilets(bedrooms + 1);
        property.setDescription(type + " in Lekki");
        property.setValidFrom(LocalDate.of(2026, 1, 1));
        property.setValidTo(LocalDate.of(2027, 12, 31));
        return property;
    }
}
