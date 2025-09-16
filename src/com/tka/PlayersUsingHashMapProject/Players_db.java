 package com.tka.PlayersUsingHashMapProject;

import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Map.Entry;
import java.util.Scanner;

public class Players_db {

	public static void main(String[] args) {
		Map<String, Map<String, List<Players>>> IPLData = new HashMap<>();

		Map<String, List<Players>> team2022 = new HashMap<>();
		team2022.put("Gujarat Titans", Arrays.asList(
				new Players(7, "Shubman Gill", "Batsman"),
				new Players(17, "Hardik Pandya", "All-Rounder (C)"), 
				new Players(33, "Wriddhiman Saha", "WK"),
				new Players(10, "David Miller", "Batsman"),
				new Players(21, "Mohammed Shami", "Bowler"),
				new Players(25, "Sai Sudharsan", "Batsman"),
				new Players(34, "Alzarri Joseph", "Bowler"),
				new Players(36, "Lockie Ferguson", "Bowler"), 
				new Players(45, "Yash Dayal", "Bowler"),
				new Players(99, "Rashid Khan", "All-Rounder"), 
				new Players(11, "Rahul Tewatia", "All-Rounder")
				));
		
		
		team2022.put("Rajasthan Royals",Arrays.asList(
						new Players(7, "Sanju Samson", "WK (C)"),
						new Players(63, "Jos Buttler", "Batsman"),
						new Players(18, "Yashasvi Jaiswal", "Batsman"),
						new Players(99, "Trent Boult", "Bowler"),
						new Players(33, "R Ashwin", "All-Rounder"), 
						new Players(29, "Y Chahal", "Bowler"),
						new Players(12, "Devdutt Padikkal", "Batsman"),
						new Players(24, "Shimron Hetmyer", "Batsman"),
						new Players(95, "Prasidh Krishna", "Bowler"),
						new Players(25, "Riyan Parag", "All-Rounder"),
						new Players(11, "Obed McCoy", "Bowler")
						));
		
		team2022.put("Lucknow Super Giants",Arrays.asList(
				        new Players(1, "KL Rahul", "Batsman (C)"),
				        new Players(7, "Quinton de Kock", "WK"),
						new Players(99, "Marcus Stoinis", "All-Rounder"),
						new Players(11, "Deepak Hooda", "All-Rounder"),
						new Players(29, "Krunal Pandya", "All-Rounder"),
						new Players(9, "Avesh Khan", "Bowler"),
						new Players(12, "Ravi Bishnoi", "Bowler"),
						new Players(27, "Evin Lewis", "Batsman"),
						new Players(42, "Jason Holder", "All-Rounder"),
						new Players(33, "Mohsin Khan", "Bowler"),
						new Players(17, "Ayush Badoni", "Batsman")));
		team2022.put("Royal Challengers Bangalore",Arrays.asList(
				        new Players(7, "Faf du Plessis", "Batsman (C)"),
						new Players(18, "Virat Kohli", "Batsman"),
						new Players(32, "Glenn Maxwell", "All-Rounder"),
						new Players(21, "Dinesh Karthik", "WK"), 
						new Players(25, "Shahbaz Ahmed", "All-Rounder"),
						new Players(99, "Josh Hazlewood", "Bowler"), 
						new Players(34, "Harshal Patel", "Bowler"),
						new Players(11, "Mohammed Siraj", "Bowler"),
						new Players(23, "Wanindu Hasaranga", "Bowler"),
						new Players(45, "Anuj Rawat", "Batsman"), 
						new Players(90, "Mahipal Lomror", "All-Rounder")));

		IPLData.put("2022", team2022);

		Map<String, List<Players>> team2023 = new HashMap<>();
		team2023.put("Chennai Super Kings", Arrays.asList(
				new Players(31, "Ruturaj Gaikwad", "Batsman (Opener)"),
				new Players(88, "Devon Conway", "Batsman (Opener)"),
				new Players(70, "Shivam Dube", "All-Rounder"),
				new Players(18, "Moeen Ali", "All-Rounder"),
				new Players(24, "Ambati Rayudu", "Batsman"),
				new Players(7, "MS Dhoni", "Wicketkeeper & Captain"), 
				new Players(8, "Ravindra Jadeja", "All-Rounder"),
				new Players(55, "Ben Stokes", "All-Rounder"),
				new Players(90, "Deepak Chahar", "Bowler"),
				new Players(36, "Maheesh Theekshana", "Bowler (Spinner)"),
				new Players(81, "Matheesha Pathirana", "Bowler (Fast)")
				
				));
		team2023.put("Gujarat Titans", Arrays.asList(
				new Players(7, "Shubman Gill", "Batsman (Opener)"),
				new Players(33, "Wriddhiman Saha", "Wicketkeeper"),
				new Players(17, "Hardik Pandya", "All-Rounder (Captain)"), 
				new Players(10, "David Miller", "Batsman"),
				new Players(25, "Sai Sudharsan", "Batsman"),
				new Players(11, "Rahul Tewatia", "All-Rounder"),
				new Players(99, "Rashid Khan", "All-Rounder (Vice-Captain)"),
				new Players(21, "Mohammed Shami", "Bowler"),
				new Players(34, "Alzarri Joseph", "Bowler"),
				new Players(16, "Mohit Sharma", "Bowler"), 
				new Players(23, "Noor Ahmad", "Bowler")
				));
		
		team2023.put("Mumbai Indians",Arrays.asList(
				        new Players(45, "Rohit Sharma", "Batsman (Captain)"),
						new Players(17, "Ishan Kishan", "Wicketkeeper"), 
						new Players(63, "Suryakumar Yadav", "Batsman"),
						new Players(77, "Tilak Varma", "Batsman"),
						new Players(93, "Cameron Green", "All-Rounder"),
						new Players(99, "Tim David", "All-Rounder"), 
						new Players(18, "Nehal Wadhera", "Batsman"),
						new Players(11, "Piyush Chawla", "Bowler (Spinner)"),
						new Players(34, "Chris Jordan", "Bowler"),
						new Players(19, "Jason Behrendorff", "Bowler"),
						new Players(96, "Akash Madhwal", "Bowler")
						));
		
		team2023.put("Lucknow Super Giants",Arrays.asList(
				        new Players(1, "KL Rahul", "Batsman (Captain)"),
						new Players(7, "Quinton de Kock", "Wicketkeeper"), 
						new Players(71, "Kyle Mayers", "Batsman"),
						new Players(99, "Marcus Stoinis", "All-Rounder"),
						new Players(11, "Deepak Hooda", "All-Rounder"),
						new Players(29, "Krunal Pandya", "All-Rounder"),
						new Players(5, "Nicholas Pooran", "Wicketkeeper-Batsman"),
						new Players(17, "Ayush Badoni", "Batsman"),
						new Players(12, "Ravi Bishnoi", "Bowler (Spinner)"),
						new Players(78, "Naveen-ul-Haq", "Bowler"), 
						new Players(9, "Avesh Khan", "Bowler")
						));

		IPLData.put("2023", team2023);

		Map<String, List<Players>> team2024 = new HashMap<>();
		team2024.put("Kolkata Knight Riders", Arrays.asList(
				new Players(27, "Shreyas Iyer", "Batsman (Captain)"),
				new Players(12, "Venkatesh Iyer", "All-Rounder"), 
				new Players(99, "Rinku Singh", "Batsman"),
				new Players(23, "Andre Russell", "All-Rounder"), 
				new Players(10, "Sunil Narine", "All-Rounder"),
				new Players(24, "Rahmanullah Gurbaz", "Wicketkeeper"), 
				new Players(17, "Mitchell Starc", "Bowler"),
				new Players(45, "Harshit Rana", "Bowler"), 
				new Players(3, "Varun Chakravarthy", "Bowler (Spinner)"),
				new Players(34, "Suyash Sharma", "Bowler"), 
				new Players(7, "Nitish Rana", "Batsman")
				));
		
		team2024.put("Sunrisers Hyderabad", Arrays.asList(
				new Players(1, "Pat Cummins", "All-Rounder (Captain)"),
				new Players(52, "Abhishek Sharma", "Batsman"),
				new Players(33, "Travis Head", "Batsman"),
				new Players(19, "Rahul Tripathi", "Batsman"), 
				new Players(77, "Heinrich Klaasen", "Wicketkeeper"),
				new Players(10, "Aiden Markram", "Batsman"),
				new Players(11, "Washington Sundar", "All-Rounder"),
				new Players(23, "Bhuvneshwar Kumar", "Bowler"),
				new Players(25, "T Natarajan", "Bowler"),
				new Players(55, "Umran Malik", "Bowler"),
				new Players(21, "Marco Jansen", "All-Rounder")
				));
		
		team2024.put("Rajasthan Royals", Arrays.asList(
				new Players(7, "Sanju Samson", "Wicketkeeper (Captain)"),
				new Players(63, "Jos Buttler", "Batsman"),
				new Players(18, "Yashasvi Jaiswal", "Batsman"),
				new Players(24, "Shimron Hetmyer", "Batsman"),
				new Players(25, "Riyan Parag", "All-Rounder"),
				new Players(29, "Yuzvendra Chahal", "Bowler (Spinner)"),
				new Players(33, "R Ashwin", "All-Rounder"),
				new Players(99, "Trent Boult", "Bowler"),
				new Players(95, "Sandeep Sharma", "Bowler"),
				new Players(42, "Dhruv Jurel", "Batsman"),
				new Players(77, "Avesh Khan", "Bowler")
				));
		
		team2024.put("Royal Challengers Bangalore", Arrays.asList(
				new Players(18, "Virat Kohli", "Batsman"),
				new Players(7, "Faf du Plessis", "Batsman (Captain)"),
				new Players(32, "Glenn Maxwell", "All-Rounder"),
				new Players(21, "Dinesh Karthik", "Wicketkeeper"),
				new Players(25, "Rajat Patidar", "Batsman"),
				new Players(13, "Cameron Green", "All-Rounder"), 
				new Players(90, "Mohammed Siraj", "Bowler"),
				new Players(99, "Josh Hazlewood", "Bowler"), 
				new Players(23, "Karn Sharma", "Bowler (Spinner)"),
				new Players(34, "Vyshak Vijaykumar", "Bowler"),
				new Players(17, "Anuj Rawat", "Batsman")
				));

		IPLData.put("2024", team2024);

		Map<String, List<Players>> team2025 = new HashMap<>();
		team2025.put("Royal Challengers Bengaluru", Arrays.asList(
				new Players(18, "Virat Kohli", "Batsman"),
				new Players(20, "Rajat Patidar", "Batsman (Captain)"),
				new Players(5, "Philip Salt", "Batsman"),
				new Players(48, "Josh Hazlewood", "Bowler"),
				new Players(33, "Bhuvneshwar Kumar", "Bowler"),
				new Players(24, "Krunal Pandya", "All-Rounder"),
				new Players(71, "Romario Shepherd", "All-Rounder"),
				new Players(7, "Jitesh Sharma", "Wicketkeeper"),
				new Players(40, "Tim Seifert", "Wicketkeeper-Batsman"),
				new Players(76, "Suyash Sharma", "Bowler"),
				new Players(44, "Swapnil Singh", "All-Rounder")
				));
		
		team2025.put("Punjab Kings", Arrays.asList(
				new Players(9, "Shreyas Iyer", "Batsman (Captain)"),
				new Players(51, "Josh Inglis", "Wicketkeeper"),
				new Players(17, "Marcus Stoinis", "All-Rounder"),
				new Players(88, "Nehal Wadhera", "Batsman"), 
				new Players(13, "Shashank Singh", "Batsman"),
				new Players(78, "Kyle Jamieson", "Bowler"),
				new Players(19, "Yuzvendra Chahal", "Bowler"),
				new Players(21, "Arshdeep Singh", "Bowler"), 
				new Players(26, "Vijaykumar Vyshak", "Bowler"),
				new Players(47, "Priyansh Arya", "Batsman"),
				new Players(72, "Harpreet Brar", "All-Rounder")
				));
		
		team2025.put("Gujarat Titans",Arrays.asList(
				        new Players(17, "Hardik Pandya", "All-Rounder (Captain)"),
						new Players(7, "Shubman Gill", "Batsman"),
						new Players(10, "David Miller", "Batsman"),
						new Players(11, "Rahul Tewatia", "All-Rounder"),
						new Players(99, "Rashid Khan", "All-Rounder"),
						new Players(21, "Mohammed Shami", "Bowler"),
						new Players(34, "Alzarri Joseph", "Bowler"),
						new Players(25, "Sai Sudharsan", "Batsman"),
						new Players(45, "Yash Dayal", "Bowler"),
						new Players(16, "Mohit Sharma", "Bowler"),
						new Players(52, "Noor Ahmad", "Bowler")
						));

		team2025.put("Mumbai Indians", Arrays.asList(
				new Players(45, "Rohit Sharma", "Batsman (Captain)"),
				new Players(17, "Ishan Kishan", "Wicketkeeper-Batsman"),
				new Players(63, "Suryakumar Yadav", "Batsman"),
				new Players(77, "Tilak Varma", "Batsman"),
				new Players(99, "Tim David", "All-Rounder"),
				new Players(93, "Cameron Green", "All-Rounder"),
				new Players(11, "Piyush Chawla", "Bowler"),
				new Players(22, "Jasprit Bumrah", "Bowler"),
				new Players(34, "Chris Jordan", "Bowler"),
				new Players(19, "Jason Behrendorff", "Bowler"),
				new Players(96, "Akash Madhwal", "Bowler")
				));

		IPLData.put("2025", team2025);

		for (Entry<String, Map<String, List<Players>>> yearEntry : IPLData.entrySet()) {
			String year = yearEntry.getKey();
			System.err.println("------->" + year + "------->");

			Map<String, List<Players>> teams = yearEntry.getValue();

			
			
			
			for (Entry<String, List<Players>> teamEntry : teams.entrySet()) {
				String teamName = teamEntry.getKey();
				System.out.println("----->" + teamName + "----->");

				List<Players> players = teamEntry.getValue();

				for (Players p : players) {
				
					System.out.println(p);
				}
				
				
			}

		}
		System.err.println("Available Years in DB: " + IPLData.keySet());

		
		Scanner sc = new Scanner(System.in);
		System.out.println("choose option");
		System.out.println("1. enter year");
		System.out.println("2. enter player name");
		System.out.println("3. enter team name");
		System.out.println("4. enter role");
		int  choice =sc.nextInt();
		sc.nextLine();
		
		switch(choice) {
		
		case 1:
			System.out.println("enter year");
			String year=sc.nextLine().trim();
			
			Map<String,List<Players>> teamYear=IPLData.get(year);
			if(teamYear ==null) {
				System.out.println("no data found for year"+year);
			
			}else {
				System.out.println("\n IPL teams for year"+year);
				for(Map.Entry<String,List<Players>>teamEntry:teamYear.entrySet()) {
					System.out.println("\n team"+teamEntry.getKey());
					for (Players p : teamEntry.getValue()) {
						System.out.println(" " +p);
					
				}
			}
		}
			break;
			
			
		case 2:
			System.out.println(" enter Player name");
			String playerName=sc.nextLine().trim();
			boolean found=false;
			
			for(Map.Entry<String, Map<String,List<Players>>> yearEntry:IPLData.entrySet()) {
				String y= yearEntry.getKey();
				Map<String, List<Players>> teams=yearEntry.getValue();
				
				for(Map.Entry<String,List<Players>> teamEntry:teams.entrySet()) {
					String teamName=teamEntry.getKey();
					List<Players>players=teamEntry.getValue();
					
					for(Players p:teamEntry.getValue()) {
						if(p.getName().equalsIgnoreCase(playerName)) {
							System.out.println(""+p.getName()+"played for"+teamName+"in year"+y);
							found=true;
						}
						
					}
				}
				
			}
			if(! found) {
				System.out.println("player not found in IPL data");
			}
			break;
		 case 3:
             System.out.print("Enter team name to search: ");
             String teamNameInput = sc.nextLine().trim();

             boolean teamFound = false;
             for (Map.Entry<String, Map<String, List<Players>>> yearEntry : IPLData.entrySet()) {
                 String y = yearEntry.getKey();
                 Map<String, List<Players>> teams = yearEntry.getValue();

                 for (Map.Entry<String, List<Players>> teamEntry : teams.entrySet()) {
                     if (teamEntry.getKey().equalsIgnoreCase(teamNameInput)) {
                         System.out.println("\n Team " + teamNameInput + " in year " + y + ":");
                         for (Players p : teamEntry.getValue()) {
                             System.out.println("   " + p);
                         }
                         teamFound = true;
                     }
                 }
             }
             if (!teamFound) {
                 System.out.println("Team not found in IPL data");
             }
             break;

         case 4:
             System.out.print("Enter role");
             String roleInput = sc.nextLine().trim();

             boolean roleFound = false;
             for (Map.Entry<String, Map<String, List<Players>>> yearEntry : IPLData.entrySet()) {
                 String y = yearEntry.getKey();
                 Map<String, List<Players>> teams = yearEntry.getValue();

                 for (Map.Entry<String, List<Players>> teamEntry : teams.entrySet()) {
                     for (Players p : teamEntry.getValue()) {
                         if (p.getRole().equalsIgnoreCase(roleInput)) {
                             System.out.println(" " + p.getName() + " (" + roleInput + ") played for " + teamEntry.getKey() + " in year " + y);
                             roleFound = true;
                         }
                     }
                 }
             }
             if (!roleFound) {
                 System.out.println("No players found with role " + roleInput);
             }
             break;

         default:
             System.out.println("Invalid choice");
     }

     sc.close();
 }
			
			
	  }