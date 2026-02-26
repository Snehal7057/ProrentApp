package org.techhub.services;

import java.util.List;

import org.techhub.model.Location;
import org.techhub.repo.LocationRepo;
import org.techhub.repo.LocationRepoImpl;

public class LocationServiceImpl  implements LocationService{
LocationRepo repo=new LocationRepoImpl();
	@Override
	public boolean addLocation(Location location) {
		return repo.addLocation(location);
	}

	@Override
	public List<Location> getAllLocation(Location location) {
		return repo.getAllLocation(location);
	}

	@Override
	public boolean deleteLocationById(int locid) {
		return repo.deleteLocationById(locid);
	}

	@Override
	public boolean updateLocation(Location location) {
		return repo.updateLocation(location);
	}

	@Override
	public List<Location> getLocationsByCityName(String cityName) {
		// TODO Auto-generated method stub
		return repo.getLocationsByCityName(cityName);
	}

	@Override
	public int getLocationIdByNameAndCity(String locName, int cid) {
		// TODO Auto-generated method stub
		return repo.getLocationIdByNameAndCity(locName, cid);
	}

}
