package busreservation;
import java.util.Scanner;
import java.util.ArrayList;
public class busdemo {

	public static void main(String[] args) {
		
		ArrayList<bus> buses=new ArrayList<bus>();
		ArrayList<booking> books=new ArrayList<booking>();
		buses.add(new bus(1,true,2));
		buses.add(new bus(2,false,54));
		buses.add(new bus(3,true,35));
		int userOpt=1;
		Scanner scan =new Scanner(System.in);
		
		for (bus b:buses) {
			b.displayBusInfo();
		}
		while(userOpt==1) {
		System.out.println("enter 1 to book and 2 to exit");
		userOpt = scan.nextInt();
		if(userOpt==1) {
			 booking book=new booking();
			 if(book.isAvailable(books,buses)) {
				 books.add(book);
				 System.out.println("your booking is confirmed");
			 }
				 else 
					 System.out.println("sorry.bus is full.try another bus or date");
				 
			 }
			 
		}
		}
		// TODO Auto-generated method stub

	}


