package org.techhub.repo;

import java.util.List;
import java.util.Locale.Category;

import org.techhub.model.PropertyCategory;

public interface CategoryRepo {
	public boolean addCategory(PropertyCategory model);
	public List<PropertyCategory>viewAllCategories();
	public boolean deleteCategory(int id);
	public boolean updateCategory(PropertyCategory model);
}
