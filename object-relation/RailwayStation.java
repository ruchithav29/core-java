class RailwayStation
{
String railwayStationName;
String location;
int noofStaff;
String counterName;
Platform platform;

public void getRailwayStationDetails()

{
System.out.println("\n"+"The railwayStation are.....");
System.out.println("The Name of the Station is"+railwayStationName);
System.out.println("The Location is "+location);
System.out.println("The number of staffs are "+noofStaff);
System.out.println("The counter Name is "+counterName);
platform.getPlatformDetails();
}
}