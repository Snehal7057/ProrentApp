package org.techhub.repo;

import java.util.List;

import org.techhub.model.City;

public interface CityRepo {
	 public boolean isAddCity(City city);
	 public List<City>getAllCities();
	 public boolean deleteCityById(int cid);
	 public boolean updateCityById(City city);
	 public int getCityIdByName(String name);
	 public List<String> getAllCityNames();
	 


}
