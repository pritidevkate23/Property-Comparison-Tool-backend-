package org.techhub.repository;

import java.util.List;

import org.techhub.dbConfig.DBInitialize;
import org.techhub.model.PropertyModel;

public class PropertyRepositoryImpl extends DBInitialize implements PropertyRepository
{

	@Override
	public void saveProperty(PropertyModel model) {
		// TODO Auto-generated method stub
		
	}

	@Override
	public List<PropertyModel> getAllProperties() {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public PropertyModel updateProperty(PropertyModel model) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public boolean isDeleteProperty(int propId) {
		// TODO Auto-generated method stub
		return false;
	}

}
