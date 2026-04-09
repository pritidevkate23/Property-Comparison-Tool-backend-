package org.techhub.service;

import java.util.List;

import org.techhub.model.PropertyModel;
import org.techhub.repository.PropertyRepository;
import org.techhub.repository.PropertyRepositoryImpl;

public class PropertyServiceImpl implements PropertyService
{
	private PropertyRepository proRepo=new PropertyRepositoryImpl();
	@Override
	public boolean isSaveProperty(PropertyModel model) {
		boolean b=proRepo.isSaveProperty(model);
		return b;
	}

	@Override
	public List<PropertyModel> getAllProperties() {
		
		return proRepo.getAllProperties();
	}

	@Override
	public PropertyModel updateProperty(PropertyModel model) {
		
		return proRepo.updateProperty(model);
	}

	@Override
	public boolean isDeleteProperty(int propId) {
		
		return proRepo.isDeleteProperty(propId);
	}
	
}
