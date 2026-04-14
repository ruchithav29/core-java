class HospitalExecutor
{
	public static void main(String [] exe)
	{
		String ramSpecializations[] = {"Cardiology","Heart Fitness"};
		String anoopSpecializations[]= {"bp","sugar"};
		String swarajSpecializations[]= {"bp","dp"};
		
	
		Hospital hospital = new Hospital();
		
		Doctor doctor = new Doctor();
		
		doctor.doctorId = 1;
		doctor.doctorName = "Ram";
		doctor.designation = "Chairman";
		doctor.expericence = "40 Years";
		doctor.fees = 2000;
		doctor.specializations = ramSpecializations;
		
		boolean isDoctorAdd = hospital.createDoctor(doctor);
		System.out.println(isDoctorAdd);
		
		Doctor doctorOne = new Doctor();
		
		doctorOne.doctorId = 2;
		doctorOne.doctorName = "Ram";
		doctorOne.designation = "Chairman";
		doctorOne.expericence = "40 Years";
		doctorOne.fees = 2000;
		doctorOne.specializations = anoopSpecializations;
		
		boolean isDoctorAdded = hospital.createDoctor(doctor);
		System.out.println(isDoctorAdded);
		
		Doctor doctorTwo = new Doctor();
		
		doctorTwo.doctorId = 3;
		doctorTwo.doctorName = "Ram";
		doctorTwo.designation = "Chairman";
		doctorTwo.expericence = "40 Years";
		doctorTwo.fees = 2000;
		doctorTwo.specializations = swarajSpecializations;
		
		boolean isDoctorsAdd = hospital.createDoctor(doctor);
		System.out.println(isDoctorsAdd);
		
		hospital.getDoctorAllDetails();
	}
}
