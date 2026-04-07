class YouTube{
    String videoTitleNames[] = new String[15];
    int index;
	
	//Add Operation
    public boolean addVideoTitle(String videoTitle) {
        boolean isVideoAdded = false;

        if (index < videoTitleNames.length) {
            if (videoTitle != null && !videoTitle.isEmpty()) {

                videoTitleNames[index++] = videoTitle;
                isVideoAdded = true;

            } else {
                System.out.println(videoTitle + " is not valid");
            }
        } else {
            System.out.println("Video list is full");
        }

        return isVideoAdded;
    }

    public void getAddVideoTitles() {
        for (String videoTitle : videoTitleNames)
            System.out.println(videoTitle);
    }
	
	//get operation
	public String getvideoTitleNames(String titleNames)
	{
		String name = null;
		for(String names : videoTitleNames){
			if(names == titleNames){
				name = names;
				
			}
		}
		if(name == null)
			System.out.println("\n"+ titleNames +" is not found ");
			
		return name;			
	}
	
	//update operation
	public boolean updateTitleNames(String existingTitleNames, String updatedTitleNames)
	{
		boolean isTitleNamesUpdated = false;
		for(int index=0; index<videoTitleNames.length; index++)
		{
			if(videoTitleNames[index] == existingTitleNames)
			{
				videoTitleNames[index] = updatedTitleNames;
				isTitleNamesUpdated = true;
			}
		}
		if(isTitleNamesUpdated == false)
		{
			System.out.println("\n" + existingTitleNames + " is not found ");
		}
		
		return isTitleNamesUpdated;
	
	}
	
	//Delete Operation
	public boolean deleteTitleNames(String titleNames)
	{
		boolean isTitleNamesDeleted = false;

		for(int index = 0; index < videoTitleNames.length; index++)
		{
			if(videoTitleNames[index] != null && videoTitleNames[index].equals(titleNames))
			{
				videoTitleNames[index] = null;
				isTitleNamesDeleted = true;
				break;
			}
		}

		if(isTitleNamesDeleted == false)
		{
			System.out.println("\n" + titleNames + " is not found");
		}

		return isTitleNamesDeleted;
	}
}