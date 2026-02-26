package org.techhub.services;

import java.util.List;

import org.techhub.model.City;

public interface CityService {
	public boolean isAddCity(City city);
	 public List<City>getAllCities();
	 public boolean deleteCityById(int cid);
	 public boolean updateCityById(City city);
	 public int getCityIdByName(String name);
	 public List<String> getAllCityNames();

}
