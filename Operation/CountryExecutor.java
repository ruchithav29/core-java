class CountryExecutor {
    public static void main(String[] args) {

        Country ref = new Country();

        boolean added = ref.addState("Karnataka");
        System.out.println(added);

        added = ref.addState("Tamil Nadu");
        System.out.println(added);

        added = ref.addState("Kerala");
        System.out.println(added);

        added = ref.addState("Andhra Pradesh");
        System.out.println(added);

        added = ref.addState("Telangana");
        System.out.println(added);

        added = ref.addState("Maharashtra");
        System.out.println(added);

        added = ref.addState("Goa");
        System.out.println(added);

        added = ref.addState("Gujarat");
        System.out.println(added);

        added = ref.addState("Rajasthan");
        System.out.println(added);

        added = ref.addState("Punjab");
        System.out.println(added);
		
		added = ref.addState("Maharashtra");
        System.out.println(added);

        added = ref.addState("Goa");
        System.out.println(added);

        added = ref.addState("Gujarat");
        System.out.println(added);

        added = ref.addState("Rajasthan");
        System.out.println(added);

        added = ref.addState("Punjab");
        System.out.println(added);
		
		added = ref.addState("Karnataka");
        System.out.println(added);

        added = ref.addState("Tamil Nadu");
        System.out.println(added);

        added = ref.addState("Kerala");
        System.out.println(added);

        added = ref.addState("Andhra Pradesh");
        System.out.println(added);

        added = ref.addState("Telangana");
        System.out.println(added);

        added = ref.addState("Maharashtra");
        System.out.println(added);

		added = ref.addState("Karnataka");
        System.out.println(added);

        added = ref.addState("Tamil Nadu");
        System.out.println(added);
		
		added = ref.addState("Karnataka");
        System.out.println(added);

        added = ref.addState("Tamil Nadu");
        System.out.println(added);

        added = ref.addState("Kerala");
        System.out.println(added);

        added = ref.addState("Andhra Pradesh");
        System.out.println(added);

        added = ref.addState("Telangana");
        System.out.println(added);

        added = ref.addState("Maharashtra");
        System.out.println(added);

        ref.getStates();
		
		String state = ref.getStatesByNames("Kerala");
		System.out.println("\n" + state +" is available\n");
		
		boolean stateUpdated = ref.updateStates("Telangana", "Telangana TT");
		System.out.println(stateUpdated);
		
		boolean stateDeleted = ref.deleteStates("Kerala");
		System.out.println("Deleted : " + stateDeleted + "\n");
		
		ref.getStates();
		
    }
}