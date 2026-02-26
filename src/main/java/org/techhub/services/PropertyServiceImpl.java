package org.techhub.services;

import java.util.List;

import org.techhub.model.LocationProperty;
import org.techhub.model.PropertyCategoryWise;
import org.techhub.model.PropertyCityWise;
import org.techhub.model.PropertyMaster;
import org.techhub.model.PropertySearchResult;
import org.techhub.repo.PropertyRepo;
import org.techhub.repo.PropertyRepoImpl;


public class PropertyServiceImpl  implements PropertyService{
PropertyRepo repo=new PropertyRepoImpl();

@Override
public boolean addProperty(PropertyMaster propMaster) {
	// TODO Auto-generated method stub
	return repo.addProperty(propMaster);
}




@Override
public boolean deletePropertyUsingid(int id) {
	// TODO Auto-generated method stub
	return repo.deletePropertyUsingid(id);
}

@Override
public boolean updatePropertyUsingid(PropertyMaster model) {
	// TODO Auto-generated method stub
	return repo.updatePropertyUsingid(model);
}



@Override
public List<PropertyCityWise> viewPropertyCityWise(String cityName) {
	// TODO Auto-generated method stub
	return repo.viewPropertyCityWise(cityName);
}




@Override
public List<LocationProperty> viewPropertiesLocationWise() {
	// TODO Auto-generated method stub
	return repo.viewPropertiesLocationWise();
}




@Override
public List<PropertyCategoryWise> viewAllPropertiesCategoryWise() {
	// TODO Auto-generated method stub
	return repo.viewAllPropertiesCategoryWise();
}




@Override
public List<PropertySearchResult> searchProperties(String city, String location, String category) {
	// TODO Auto-generated method stub
	return repo.searchProperties(city, location, category);
}

}
