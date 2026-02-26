package org.techhub.services;

import java.util.List;

import org.techhub.model.PropertyCategory;
import org.techhub.repo.CategoryRepo;
import org.techhub.repo.CategoryRepoImpl;

public class CategoryServiceImpl  implements CategoryService{
 CategoryRepo catrepo=new CategoryRepoImpl();

 @Override
 public boolean addCategory(PropertyCategory model) {
	return catrepo.addCategory(model);
 }

 @Override
 public List<PropertyCategory> viewAllCategories() {
	return catrepo.viewAllCategories();
 }

 @Override
 public boolean deleteCategory(int id) {
	return catrepo.deleteCategory(id);
 }

 @Override
 public boolean updateCategory(PropertyCategory model) {
	return catrepo.updateCategory(model);
 }
	

}
