package com.dufuna.berlin.jesutomiwoogundare.lekki.repository;

import com.dufuna.berlin.jesutomiwoogundare.model.LekkiProperty;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class SimpleLekkiPropertyRepositoryImpl implements SimpleLekkiPropertyRepository {

    private final Map<Long, LekkiProperty> properties = new HashMap<>();

    @Override
    public LekkiProperty save(LekkiProperty property) {
        if (property == null) {
            throw new IllegalArgumentException("Property cannot be null");
        }
        properties.put(property.getPropertyId(), property);
        return property;
    }

    @Override
    public LekkiProperty findById(long propertyId) {
        return properties.get(propertyId);
    }

    @Override
    public List<LekkiProperty> findAll() {
        return new ArrayList<>(properties.values());
    }

    @Override
    public LekkiProperty update(LekkiProperty property) {
        if (property == null) {
            throw new IllegalArgumentException("Property cannot be null");
        }
        if (!properties.containsKey(property.getPropertyId())) {
            throw new IllegalArgumentException(
                    "No property found with ID " + property.getPropertyId());
        }
        properties.put(property.getPropertyId(), property);
        return property;
    }
}
