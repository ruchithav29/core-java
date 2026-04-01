class DoorExe
{
    public static void main(String[] args)
    {
        Door door1 = new Door();
        door1.doorId = 1;
        door1.doorMaterial = "Wood";
        door1.doorColor = "Brown";
        door1.doorPrice = 12000;

        Door door2 = new Door();
        door2.doorId = 2;
        door2.doorMaterial = "Steel";
        door2.doorColor = "Grey";
        door2.doorPrice = 15000;

        Door door3 = new Door();
        door3.doorId = 3;
        door3.doorMaterial = "Glass";
        door3.doorColor = "Transparent";
        door3.doorPrice = 20000;

        Door door4 = new Door();
        door4.doorId = 4;
        door4.doorMaterial = "PVC";
        door4.doorColor = "White";
        door4.doorPrice = 8000;

        Door door5 = new Door();
        door5.doorId = 5;
        door5.doorMaterial = "Aluminium";
        door5.doorColor = "Silver";
        door5.doorPrice = 11000;

		Door door6 = new Door();
		door6.doorId = 6;
		door6.doorMaterial = "Teak Wood";
		door6.doorColor = "Dark Brown";
		door6.doorPrice = 18000;

		Door door7 = new Door();
		door7.doorId = 7;
		door7.doorMaterial = "Oak Wood";
		door7.doorColor = "Light Brown";
		door7.doorPrice = 17000;

		Door door8 = new Door();
		door8.doorId = 8;
		door8.doorMaterial = "Fiberglass";
		door8.doorColor = "White";
		door8.doorPrice = 9000;

		Door door9 = new Door();
		door9.doorId = 9;
		door9.doorMaterial = "Steel Reinforced";
		door9.doorColor = "Black";
		door9.doorPrice = 16000;

		Door door10 = new Door();
		door10.doorId = 10;
		door10.doorMaterial = "Glass Panel";
		door10.doorColor = "Transparent";
		door10.doorPrice = 22000;

		Door door11 = new Door();
		door11.doorId = 11;
		door11.doorMaterial = "Plywood";
		door11.doorColor = "Cream";
		door11.doorPrice = 7000;

		Door door12 = new Door();
		door12.doorId = 12;
		door12.doorMaterial = "PVC";
		door12.doorColor = "Sky Blue";
		door12.doorPrice = 8500;

		Door door13 = new Door();
		door13.doorId = 13;
		door13.doorMaterial = "Metal";
		door13.doorColor = "Grey";
		door13.doorPrice = 14000;

		Door door14 = new Door();
		door14.doorId = 14;
		door14.doorMaterial = "Bamboo";
		door14.doorColor = "Natural";
		door14.doorPrice = 6000;

		Door door15 = new Door();
		door15.doorId = 15;
		door15.doorMaterial = "UPVC";
		door15.doorColor = "White";
		door15.doorPrice = 10000;

		Door door16 = new Door();
		door16.doorId = 16;
		door16.doorMaterial = "Mahogany";
		door16.doorColor = "Reddish Brown";
		door16.doorPrice = 21000;

		Door door17 = new Door();
		door17.doorId = 17;
		door17.doorMaterial = "Plastic";
		door17.doorColor = "Yellow";
		door17.doorPrice = 5000;

		Door door18 = new Door();
		door18.doorId = 18;
		door18.doorMaterial = "Iron";
		door18.doorColor = "Dark Grey";
		door18.doorPrice = 13000;

		Door door19 = new Door();
		door19.doorId = 19;
		door19.doorMaterial = "Composite";
		door19.doorColor = "Beige";
		door19.doorPrice = 15500;

		Door door20 = new Door();
		door20.doorId = 20;
		door20.doorMaterial = "Engineered Wood";
		door20.doorColor = "Walnut";
		door20.doorPrice = 17500;
        
        Lock lock1 = new Lock();
        lock1.lockId = 1;
        lock1.lockType = "Deadbolt";
        lock1.lockBrand = "Godrej";
        lock1.isSmartLock = false;
        lock1.warranty = 5;

        Lock lock2 = new Lock();
        lock2.lockId = 2;
        lock2.lockType = "Smart Lock";
        lock2.lockBrand = "Yale";
        lock2.isSmartLock = true;
        lock2.warranty = 3;

        Lock lock3 = new Lock();
        lock3.lockId = 3;
        lock3.lockType = "Padlock";
        lock3.lockBrand = "Harrison";
        lock3.isSmartLock = false;
        lock3.warranty = 2;

        Lock lock4 = new Lock();
        lock4.lockId = 4;
        lock4.lockType = "Mortise Lock";
        lock4.lockBrand = "Europa";
        lock4.isSmartLock = false;
        lock4.warranty = 4;

        Lock lock5 = new Lock();
        lock5.lockId = 5;
        lock5.lockType = "Biometric";
        lock5.lockBrand = "Samsung";
        lock5.isSmartLock = true;
        lock5.warranty = 6;

		Lock lock6 = new Lock();
		lock6.lockId = 6;
		lock6.lockType = "Deadbolt";
		lock6.lockBrand = "Godrej";
		lock6.isSmartLock = false;
		lock6.warranty = 5;

		Lock lock7 = new Lock();
		lock7.lockId = 7;
		lock7.lockType = "Smart Lock";
		lock7.lockBrand = "Yale";
		lock7.isSmartLock = true;
		lock7.warranty = 3;

		Lock lock8 = new Lock();
		lock8.lockId = 8;
		lock8.lockType = "Padlock";
		lock8.lockBrand = "Harrison";
		lock8.isSmartLock = false;
		lock8.warranty = 2;

		Lock lock9 = new Lock();
		lock9.lockId = 9;
		lock9.lockType = "Mortise Lock";
		lock9.lockBrand = "Europa";
		lock9.isSmartLock = false;
		lock9.warranty = 4;

		Lock lock10 = new Lock();
		lock10.lockId = 10;
		lock10.lockType = "Biometric";
		lock10.lockBrand = "Samsung";
		lock10.isSmartLock = true;
		lock10.warranty = 6;

		Lock lock11 = new Lock();
		lock11.lockId = 11;
		lock11.lockType = "Digital Lock";
		lock11.lockBrand = "Godrej";
		lock11.isSmartLock = true;
		lock11.warranty = 5;

		Lock lock12 = new Lock();
		lock12.lockId = 12;
		lock12.lockType = "Cylinder Lock";
		lock12.lockBrand = "Yale";
		lock12.isSmartLock = false;
		lock12.warranty = 3;

		Lock lock13 = new Lock();
		lock13.lockId = 13;
		lock13.lockType = "Rim Lock";
		lock13.lockBrand = "Harrison";
		lock13.isSmartLock = false;
		lock13.warranty = 2;

		Lock lock14 = new Lock();
		lock14.lockId = 14;
		lock14.lockType = "Smart Lock";
		lock14.lockBrand = "Samsung";
		lock14.isSmartLock = true;
		lock14.warranty = 4;

		Lock lock15 = new Lock();
		lock15.lockId = 15;
		lock15.lockType = "Padlock";
		lock15.lockBrand = "Europa";
		lock15.isSmartLock = false;
		lock15.warranty = 3;

		Lock lock16 = new Lock();
		lock16.lockId = 16;
		lock16.lockType = "Biometric";
		lock16.lockBrand = "Godrej";
		lock16.isSmartLock = true;
		lock16.warranty = 7;

		Lock lock17 = new Lock();
		lock17.lockId = 17;
		lock17.lockType = "Deadbolt";
		lock17.lockBrand = "Yale";
		lock17.isSmartLock = false;
		lock17.warranty = 5;

		Lock lock18 = new Lock();
		lock18.lockId = 18;
		lock18.lockType = "Digital Lock";
		lock18.lockBrand = "Samsung";
		lock18.isSmartLock = true;
		lock18.warranty = 6;

		Lock lock19 = new Lock();
		lock19.lockId = 19;
		lock19.lockType = "Mortise Lock";
		lock19.lockBrand = "Godrej";
		lock19.isSmartLock = false;
		lock19.warranty = 4;

		Lock lock20 = new Lock();
		lock20.lockId = 20;
		lock20.lockType = "Smart Lock";
		lock20.lockBrand = "Yale";
		lock20.isSmartLock = true;
		lock20.warranty = 5;
      
        door1.lock = lock1;
        door1.getDoorDetails();

        door2.lock = lock2;
        door2.getDoorDetails();

        door3.lock = lock3;
        door3.getDoorDetails();

        door4.lock = lock4;
        door4.getDoorDetails();

        door5.lock = lock5;
        door5.getDoorDetails();
		
		door6.lock = lock6;
		door6.getDoorDetails();

		door7.lock = lock7;
		door7.getDoorDetails();

		door8.lock = lock8;
		door8.getDoorDetails();

		door9.lock = lock9;
		door9.getDoorDetails();

		door10.lock = lock10;
		door10.getDoorDetails();

		door11.lock = lock11;
		door11.getDoorDetails();

		door12.lock = lock12;
		door12.getDoorDetails();

		door13.lock = lock13;
		door13.getDoorDetails();

		door14.lock = lock14;
		door14.getDoorDetails();

		door15.lock = lock15;
		door15.getDoorDetails();

		door16.lock = lock16;
		door16.getDoorDetails();

		door17.lock = lock17;
		door17.getDoorDetails();

		door18.lock = lock18;
		door18.getDoorDetails();

		door19.lock = lock19;
		door19.getDoorDetails();

		door20.lock = lock20;
		door20.getDoorDetails();
    }
}