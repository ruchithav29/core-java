class Hospital
{
	Doctor doctors[] = new Doctor[3];
	int index;
	
	public boolean createDoctor(Doctor doctor)
	{
		boolean isDoctorAdded = false;
		
		boolean isDoctorIdAdded = false;
		boolean isDoctorNameAdded = false;
		boolean isDoctorDesignationAdded = false;
		boolean isDoctorExperienceAdded = false;
		boolean isDoctorFeesAdded = false;
		boolean isDoctorSpecializationsAdded = false;
		
		if(doctor.doctorId>0)
		{
			isDoctorIdAdded = true;
		}
			
		
		if(doctor.doctorName != null && !doctor.doctorName.isEmpty())
		{
			isDoctorNameAdded = true;
		}
			
		
		if(doctor.designation != null && !doctor.designation.isEmpty())
		{
			isDoctorDesignationAdded = true;
		}
			
		if(doctor.expericence != null && !doctor.expericence.isEmpty())
		{
			isDoctorExperienceAdded = true;
		}
			
		if(doctor.fees>250)
		{
			isDoctorFeesAdded = true;
		}
			
		if(doctor.specializations != null && doctor.specializations.length>0)
		{
			isDoctorSpecializationsAdded = true;
		}
			
		
		
		if(isDoctorIdAdded && isDoctorNameAdded && isDoctorDesignationAdded && isDoctorExperienceAdded && isDoctorFeesAdded && isDoctorSpecializationsAdded){
			
		doctors[index++] = doctor;
		isDoctorAdded = true;
			
		}	
		return isDoctorAdded;
	}
	
	public void getDoctorAllDetails()
	{
		for(Doctor doctor : doctors){
			System.out.println("\n---------------------");
			System.out.println("Doctor ID is :" + doctor.doctorId);
			System.out.println("Doctor Name is :" + doctor.doctorName);
			System.out.println("Doctor designation is :" + doctor.designation);
			System.out.println("Doctor expericence  is :" + doctor.expericence);
			System.out.println("Doctor fees is :" + doctor.fees);
			for(String specialization : doctor.specializations){
				System.out.println("Doctor specialization is: " + specialization);
			}
		}	
	}
}