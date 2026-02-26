package org.techhub.services;

import java.util.List;

import org.techhub.model.City;
import org.techhub.repo.CityRepo;
import org.techhub.repo.CityRepoImpl;

public class CityServiceImpl implements CityService {

    private CityRepo cityRepo = new CityRepoImpl();

    @Override
    public boolean isAddCity(City city) {
        return cityRepo.isAddCity(city);
    }

	

	@Override
	public List<City> getAllCities() {
		
		return cityRepo.getAllCities();
	}



	@Override
	public boolean deleteCityById(int cid) {
		// TODO Auto-generated method stub
		return cityRepo.deleteCityById(cid);
	}



	



	@Override
	public boolean updateCityById(City city) {
		// TODO Auto-generated method stub
		return cityRepo.updateCityById(city);
	}



	@Override
	public int getCityIdByName(String name) {
		// TODO Auto-generated method stub
		return cityRepo.getCityIdByName(name);
	}



	@Override
	public List<String> getAllCityNames() {
		// TODO Auto-generated method stub
		return cityRepo.getAllCityNames();
	}
}
