class IndianTestTeamExecutor
{
	public static void main(String[]exe)
	{
	IndianTestTeam players = new IndianTestTeam();
	
	boolean added = players.addPlayersNames("Shubman Gill");
	System.out.println(added);
	
	added = players.addPlayersNames("Rishab Pant");
	System.out.println(added);
	
	added = players.addPlayersNames("Yashasvi Jaiswal");
	System.out.println(added);
	
	added = players.addPlayersNames("KL Rahul");
	System.out.println(added);
	
	added = players.addPlayersNames("Sai Sudharsan");
	System.out.println(added);
	
	added = players.addPlayersNames("Karun Nair");
	System.out.println(added);
	
	added = players.addPlayersNames("Ravindra Jadeja");
	System.out.println(added);
	
	added = players.addPlayersNames("Washington Sundar");
	System.out.println(added);
	
	added = players.addPlayersNames("Jasprit Bumrah");
	System.out.println(added);
	
	added = players.addPlayersNames("Mohammed Siraj");
	System.out.println(added);
	
	added = players.addPlayersNames("Akash Deep");
	System.out.println(added);
		
	players.getPlayersNames();
	
	String player = players.getPlayersByNames("Washington Sundar");
	System.out.println("\n"+ player +" is available ");
		
	boolean updatedPlayers = players.updatePlayersName("Jasprit Bumrah", "Bumrah");
	System.out.println(updatedPlayers);
	
	boolean playersDeleted = players.deletePlayersName("Mohammed Siraj");
	System.out.println("Deleted : " + playersDeleted + "\n");
		
	players.getPlayersNames();
	
	
	}
}