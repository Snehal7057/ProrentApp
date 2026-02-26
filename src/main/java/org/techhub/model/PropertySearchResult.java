package org.techhub.model;

import lombok.Getter;
import lombok.Setter;

@Setter
@Getter
public class PropertySearchResult {
	private int pid;
    private String propname;
    private String address;
    private String city;
    private String location;
    private String category;

    private String ownerName;
    private String ownerEmail;
    private String ownerContact;

}
