// Develop a Java program that will store data in the form of daily average temperatures for one week. 
//Store the day and average temperature in two different array lists. Your program should prompt the user for the day of the week (Monday through Sunday) 
// and display both the day and temperature for each day. If "week" is entered, the output for your program should provide the temperature for each day 
// and the weekly average. 
// Use the looping and decision constructs in combination with the arrays to complete this assignment.

import java.util.Scanner;

public class WeeklyTemperature {
	public static void main (String [] args ) {
		Scanner scnr = new Scanner(System.in);
		int [] dailyTemps = new int [7];
		dailyTemps = new int[] {85, 83, 75, 67, 50, 55, 60};
		final String [] dayOfWeek = {"Monday", "Tuesday", "Wednesday", "Thursday", "Friday", "Saturday", "Sunday"};
		
	System.out.println("For temperature information, please enter day of week or type 'week': ");
	String day = scnr.nextLine();
	if (day.contains("Monday")) {
		System.out.println(day + " " + dailyTemps[0]);
	} else if (day.contains("Tuesday")) {
		System.out.println(day + " " + dailyTemps[1]);
	} else if (day.contains("Wednesday")) {
		System.out.println(day + " " + dailyTemps[2]);
	} else if (day.contains("Thursday")) {
		System.out.println(day + " " + dailyTemps[3]);
	}else if (day.contains("Friday")) {
		System.out.println(day + " " + dailyTemps[4]);
	} else if (day.contains("Saturday")) {
		System.out.println(day + " " + dailyTemps[5]); 
	} else if (day.contains("Sunday")) {
		System.out.println(day + " " + dailyTemps[6]);
	} else if (day.contains("Week")) {
		int sum = 0;
		for (int i = 0; i < 7; ++i) {
			System.out.println("Day: " + dayOfWeek[i] + " Temperature: " + dailyTemps[i]);
			sum += dailyTemps[i];
		} 
		double average = (double) sum / dailyTemps.length;
		System.out.println("Weekly Average Temperature: " + average);
	} 

	}	
	}
