package metroCardSystem;

import java.util.HashMap;
import java.util.Scanner;

public class MetroCardSystem {
	
	static int revenue;

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		
		String[] stations = {"CENTRAL", "MARKET", "COLLEGE", "PARK", "AIRPORT"};
		
		HashMap<String, Integer> user=new HashMap<>();
		HashMap<String, Boolean> userLogs=new HashMap<>();
		HashMap<String, Integer> userCheckIn=new HashMap<>();
		HashMap<String, Integer> userCheckOut=new HashMap<>();
		HashMap<String, Integer> userFare=new HashMap<>();
		
		while (true) {
			String operation=sc.next().toUpperCase();
			
			switch (operation) {
			case "NEW":	
				String card=sc.next();
				int balance=sc.nextInt();
				if (user.containsKey(card)) {
					System.out.println("CARD EXISTS");
				} else {
					user.put(card, balance);
					userLogs.put(card, false);
					System.out.println("OK "+card+" "+user.get(card));
				}
				break;
				
			case "TOPUP":
				card=sc.next();
				int amt=sc.nextInt();
				if (user.containsKey(card)) {
					user.put(card, user.get(card)+amt);
					System.out.println("OK "+card+" "+user.get(card));
				}
				break;
				
			case "BALANCE":
				card=sc.next();
				if (user.containsKey(card)) {
					System.out.println(card+" "+user.get(card));
				} else {
					System.out.println("NO CARD");
				}
				break;
				
			case "IN":
				card=sc.next();
				String station=sc.next();
				if (!userLogs.get(card)) {
					if (user.get(card)>=20) {
						userLogs.put(card, true);
						System.out.println("IN "+card+" "+station);
						for (int i=0;i<5;i++) {
							if (stations[i].equals(station)) {
								userCheckIn.put(card, i);
								break;
							}
						}
					} else {
						System.out.println("LOW BALANCE");
					}
				} else {
					System.out.println("ALREADY IN");
				}
				break;
				
			case "OUT":
				card=sc.next();
				station=sc.next();
				if (userLogs.get(card)) {
					userLogs.put(card, false);
					int fare=10;
					for (int i=0;i<5;i++) {
						if (stations[i].equals(station)) {
							userCheckOut.put(card, i);
							break;
						}
					}
					if (userCheckOut.get(card)>userCheckIn.get(card)) {
						userFare.put(card, fare+((userCheckOut.get(card)-userCheckIn.get(card))*5));
					} else {
						userFare.put(card, fare+((userCheckIn.get(card)-userCheckOut.get(card))*5));
					}
					user.put(card, user.get(card)-userFare.get(card));
					System.out.println("OUT "+card+" FARE "+userFare.get(card)+" BALANCE "+user.get(card));
					revenue+=userFare.get(card);
					} else {
					System.out.println("NOT IN");
				}
				break;
				
			case "HISTORY":
				card=sc.next();
				if (user.containsKey(card)) {
					if (userFare.containsKey(card)) {
						System.out.println(stations[userCheckIn.get(card)]+" -> "+stations[userCheckOut.get(card)]+" : "+userFare.get(card));
					} else {
						System.out.println("NO TRIPS");
					}
				}
				break;
				
			case "REPORT":
				System.out.println("REVENUE "+revenue);
				break;
				
			case "END":
				return;
			}
		}
	}
}
