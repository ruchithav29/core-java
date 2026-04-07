class WeatherStation {

    String temperatureReadings[] = new String[17];
    int index;

    public boolean addTemperature(String temperature) {
        boolean isTemperatureAdded = false;

        if (index < temperatureReadings.length) {
            if (temperature != null && !temperature.isEmpty()) {

                temperatureReadings[index++] = temperature;
                isTemperatureAdded = true;

            } else {
                System.out.println(temperature + " is not valid");
            }
        } else {
            System.out.println("Temperature list is full");
        }
        return isTemperatureAdded;
    }

    public void getAddTemperatures() {
        for (String temperature : temperatureReadings)
            System.out.println(temperature);
    }
	
	//get operation
	public String getTemperatureByReadings(String temperatureRead)
	{
		String name = null;
		for(String names : temperatureReadings){
			if(names == temperatureRead){
				name = names;
				
			}
		}
		if(name == null)
			System.out.println("\n"+ temperatureRead +" is not found ");
			
		return name;			
	}
	
	//update operation
	public boolean updateTemperatureByReadings(String existingtemperatureReadings, String updatedtemperatureReadings)
	{
		boolean isTemperatureReadingsUpdated = false;
		for(int index=0; index<temperatureReadings.length; index++)
		{
			if(temperatureReadings[index] == existingtemperatureReadings)
			{
				temperatureReadings[index] = updatedtemperatureReadings;
				isTemperatureReadingsUpdated = true;
			}
		}
		if(isTemperatureReadingsUpdated == false)
		{
			System.out.println("\n" + existingtemperatureReadings + " is not found ");
		}
		
		return isTemperatureReadingsUpdated;
	
	}
	
	//Delete Operation
	public boolean deleteisTemperatureReadingsUpdated(String temperatureReading)
	{
		boolean isTemperatureReadingsDeleted = false;

		for(int index = 0; index < temperatureReadings.length; index++)
		{
			if(temperatureReadings[index] != null && temperatureReadings[index].equals(temperatureReading))
			{
				temperatureReadings[index] = null;
				isTemperatureReadingsDeleted = true;
				break;
			}
		}

		if(isTemperatureReadingsDeleted == false)
		{
			System.out.println("\n" + temperatureReading + " is not found");
		}

		return isTemperatureReadingsDeleted;
	}
	
}