package org.techhub.services;

import java.util.List;

import org.techhub.model.LocationProperty;
import org.techhub.model.PropertyCategoryWise;
import org.techhub.model.PropertyCityWise;
import org.techhub.model.PropertyMaster;
import org.techhub.model.PropertySearchResult;

public interface PropertyService {
	public boolean addProperty(PropertyMaster propMaster);
	List<PropertyCityWise> viewPropertyCityWise(String cityName);
	List<LocationProperty> viewPropertiesLocationWise();
	List<PropertyCategoryWise> viewAllPropertiesCategoryWise();
	public boolean deletePropertyUsingid(int id);
	public boolean updatePropertyUsingid(PropertyMaster model);
	public List<PropertySearchResult> searchProperties(
	        String city, String location, String category);

}
