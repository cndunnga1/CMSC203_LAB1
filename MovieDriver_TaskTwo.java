import java.util.Scanner;
/*
 * Class: CMSC203 CRN 22313
 Program: Lab 1
 Instructor: Farnaz Eivazi
 Summary of Description: This program uses the movie.java class to create a movie object using user input 
 Due Date: 09/29/202 
 Integrity Pledge: I pledge that I have completed the programming assignment independently.
 I have not copied the code from a student or any source.
*/
public class MovieDriver_TaskTwo {

	public static void main(String[] args) {
		Scanner input = new Scanner(System.in); 
		Movie movie = new Movie();
		boolean run = true;  //this regulates when the while loop will run
		
		while(run) {
			System.out.println("Enter the name of a movie"); //asks the user to enter a movie title
			String m = input.nextLine();
			movie.setTitle(m); //a title is added to the movie object
			
			System.out.println("Enter the rating of the movie");
			String r = input.nextLine();
			movie.setRating(r); //a rating is added to the movie object
			
			System.out.println("Enter the number of tickets");
			int t = input.nextInt();
			movie.setSoldTickets(t); // the number of tickets sold is added to the movie object
			
			input.nextLine();
			System.out.println("Do you want to enter another? (y or n)");
			String redo = input.nextLine();
			
			if(redo.compareToIgnoreCase("y")==0) { //depending on the input from the user this will 
				run = true;							// continue or end the while loops run
			}else {
				run = false;
			}
		}
		
		System.out.print("Goodbye");
		
		input.close();
	}

}
