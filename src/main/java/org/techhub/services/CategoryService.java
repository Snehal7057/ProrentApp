package org.techhub.services;

import java.util.List;

import org.techhub.model.PropertyCategory;

public interface CategoryService {
	public boolean addCategory(PropertyCategory model);
	public List<PropertyCategory>viewAllCategories();
	public boolean deleteCategory(int id);
	public boolean updateCategory(PropertyCategory model);

}
