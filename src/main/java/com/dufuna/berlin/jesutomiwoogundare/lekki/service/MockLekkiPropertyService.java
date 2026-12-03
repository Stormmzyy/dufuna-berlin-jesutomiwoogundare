package com.dufuna.berlin.jesutomiwoogundare.lekki.service;

import com.dufuna.berlin.jesutomiwoogundare.lekki.repository.SimpleLekkiPropertyRepository;
import com.dufuna.berlin.jesutomiwoogundare.model.LekkiProperty;

import java.util.List;
import java.util.Objects;

public class MockLekkiPropertyService implements LekkiPropertyService {

    private final SimpleLekkiPropertyRepository repository;

    public MockLekkiPropertyService(SimpleLekkiPropertyRepository repository) {
        Objects.requireNonNull(repository, "repository must not be null");
        this.repository = repository;
    }

    @Override
    public LekkiProperty saveProperty(LekkiProperty property) {
        System.out.println("MockLekkiPropertyService.saveProperty called");
        return repository.save(property);
    }

    @Override
    public LekkiProperty getProperty(long propertyId) {
        System.out.println("MockLekkiPropertyService.getProperty called");
        return repository.findById(propertyId);
    }

    @Override
    public List<LekkiProperty> getProperties() {
        System.out.println("MockLekkiPropertyService.getProperties called");
        return repository.findAll();
    }

    @Override
    public LekkiProperty updateProperty(LekkiProperty property) {
        System.out.println("MockLekkiPropertyService.updateProperty called");
        return repository.update(property);
    }
}
