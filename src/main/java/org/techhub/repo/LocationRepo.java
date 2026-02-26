package org.techhub.repo;

import java.util.List;

import org.techhub.model.Location;

public interface LocationRepo {
	public boolean addLocation(Location location);
	public List<Location>getAllLocation(Location location);
	public boolean deleteLocationById(int locid);
	public boolean updateLocation(Location location);
	public List<Location> getLocationsByCityName(String cityName);
	public List<String> getLocationsByCityNameOnly(String cityName);
    public  int getLocationIdByNameAndCity(String locName, int cid);

}
