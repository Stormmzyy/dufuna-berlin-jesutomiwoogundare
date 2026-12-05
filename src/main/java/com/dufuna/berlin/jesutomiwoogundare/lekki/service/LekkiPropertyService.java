package com.dufuna.berlin.jesutomiwoogundare.lekki.service;

import com.dufuna.berlin.jesutomiwoogundare.model.LekkiProperty;

import java.util.List;

public interface LekkiPropertyService {

    LekkiProperty saveProperty(LekkiProperty property);

    LekkiProperty getProperty(long propertyId);

    List<LekkiProperty> getProperties();

    LekkiProperty updateProperty(LekkiProperty property);
}
