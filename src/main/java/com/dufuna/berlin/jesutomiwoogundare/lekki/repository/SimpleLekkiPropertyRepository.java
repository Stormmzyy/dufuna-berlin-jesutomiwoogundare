package com.dufuna.berlin.jesutomiwoogundare.lekki.repository;

import com.dufuna.berlin.jesutomiwoogundare.model.LekkiProperty;

import java.util.List;

public interface SimpleLekkiPropertyRepository {

    LekkiProperty save(LekkiProperty property);

    LekkiProperty findById(long propertyId);

    List<LekkiProperty> findAll();

    LekkiProperty update(LekkiProperty property);
}
