package busreservation;
import java.util.*;
import java.text.ParseException;
import java.text.SimpleDateFormat;
public class booking {
	
 String passengerName;
 
 int busNo;
 Date date;   
 
     booking(){
	Scanner scan= new Scanner(System.in);
	System.out.println("enter name of the passenger:");
	passengerName = scan.nextLine();
	System.out.println("enter bus no:");
	busNo = scan.nextInt();
	System.out.print("enter date dd-mm-yyyy");
	String dateInput = scan.nextLine();
	SimpleDateFormat dateFormat = new SimpleDateFormat("dd-MM-yyyy");
	   try {
		date= dateFormat.parse(dateInput);
		
	} catch (ParseException e) {
		// TODO Auto-generated catch block
		e.printStackTrace();
	}
	
	
	
}
     public boolean isAvailable(ArrayList<booking>books, ArrayList<bus>buses) {
    	 
      int capacity=0;
      for(bus bus:buses) {
    	  if(bus.getBusNo()==busNo)
    		  capacity = bus.getCapacity();
      }
      int booked=0;
      for (booking b:books) {
    	  if(b.busNo== busNo && b.date.equals(date)) {
    		  booked++;
    	  }
      }
      return booked<capacity?true:false;
     }
     


} 
