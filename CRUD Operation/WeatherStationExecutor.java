class WeatherStationExecutor {

    public static void main(String[] args) {

        WeatherStation ref = new WeatherStation();

        boolean added = ref.addTemperature("30°C");
        System.out.println(added);

        added = ref.addTemperature("32°C");
        System.out.println(added);

        added = ref.addTemperature("29°C");
        System.out.println(added);

        added = ref.addTemperature("31°C");
        System.out.println(added);

        added = ref.addTemperature("28°C");
        System.out.println(added);

        added = ref.addTemperature("27°C");
        System.out.println(added);

        added = ref.addTemperature("33°C");
        System.out.println(added);

        added = ref.addTemperature("34°C");
        System.out.println(added);

        added = ref.addTemperature("35°C");
        System.out.println(added);

        added = ref.addTemperature("36°C");
        System.out.println(added);

        added = ref.addTemperature("37°C");
        System.out.println(added);

        added = ref.addTemperature("38°C");
        System.out.println(added);

        added = ref.addTemperature("39°C");
        System.out.println(added);

        added = ref.addTemperature("40°C");
        System.out.println(added);

        added = ref.addTemperature("41°C");
        System.out.println(added);

        added = ref.addTemperature("42°C");
        System.out.println(added);

        added = ref.addTemperature("43°C");
        System.out.println(added);

        ref.getAddTemperatures();
		
		String name = ref.getTemperatureByReadings("39°C");
		System.out.println("\n"+ name +" is available\n");
			
		boolean updatedTemperature = ref.updateTemperatureByReadings("41°C", "98°C");
		System.out.println(updatedTemperature);
		
		boolean temperatureDeleted = ref.deleteisTemperatureReadingsUpdated("36°C");
		System.out.println("Deleted : " + temperatureDeleted + "\n");
			
		ref.getAddTemperatures();	
    }
}