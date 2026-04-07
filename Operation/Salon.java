class Salon
{
	String Services[] = new String[7];
	int index;
	
	public boolean addServices(String services)
	{
	boolean isAddedServices = false;
	if(services != null && !services.isEmpty()){
		Services[index++] = services;
		isAddedServices = true;
	}else
		System.out.println(services +"is not available");
	return isAddedServices;
	}
	
	public void getServices()
	{
		System.out.println("\nSalon Services are...");
		for(String service : Services)
		System.out.println(service);
	}
	
	//get operation
	public String getServicesbyName(String servicesName)
	{
		String name = null;
		for(String names : Services){
			if(names == servicesName){
				name = names;
				
			}
		}
		if(name == null)
			System.out.println("\n"+ servicesName +" is not found ");
			
		return name;			
	}
	
	//update operation
	public boolean updateServices(String existingServices, String updatedServices)
	{
		boolean isServicesNameUpdated = false;
		for(int index=0; index<Services.length; index++)
		{
			if(Services[index] == existingServices)
			{
				Services[index] = updatedServices;
				isServicesNameUpdated = true;
			}
		}
		if(isServicesNameUpdated == false)
		{
			System.out.println("\n" + existingServices + " is not found ");
		}
		
		return isServicesNameUpdated;
	
	}
	
	//Delete Operation
	public boolean deleteServices(String serviceName)
	{
		boolean isServiceNameDeleted = false;

		for(int index = 0; index < Services.length; index++)
		{
			if(Services[index] != null && Services[index].equals(serviceName))
			{
				Services[index] = null;
				isServiceNameDeleted = true;
				break;
			}
		}

		if(isServiceNameDeleted == false)
		{
			System.out.println("\n" + serviceName + " is not found");
		}

		return isServiceNameDeleted;
	}
	
}