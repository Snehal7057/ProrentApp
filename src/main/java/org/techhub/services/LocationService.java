package org.techhub.services;

import java.util.List;

import org.techhub.model.Location;

public interface LocationService {
	public boolean addLocation(Location location);
	public List<Location>getAllLocation(Location location);
	public boolean deleteLocationById(int locid);
	public boolean updateLocation(Location location);
	public List<Location> getLocationsByCityName(String cityName);
	 public  int getLocationIdByNameAndCity(String locName, int cid);

}
