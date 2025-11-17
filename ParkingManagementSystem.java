package ParkingSystem;

import java.util.Scanner; 

public class PMS {
	
	// =================== ParkingSlot Class ===================
	
	static class parkingSlot{

		int slotNum;
		boolean isBooked;
		String name;
		String vehicle;
		int timeIn;
		int timeOut;
		
		parkingSlot(int number){
			slotNum = number;
			isBooked = false;
			name = "";
			vehicle = "";
			timeIn = 0;
			timeOut = 0;
		}
		
		void checkIn(String n, String v, int ti) {
			isBooked = true;
			name = n;
			vehicle = v;
			timeIn = ti;
			
		}
		
		void checkOut( int to) {
			timeOut = to;
			
		}
		
		void release() {
			isBooked = false;
			name = "";
			vehicle = "";
			timeIn = 0;
			timeOut = 0;
		}
		
		void showDetails() {
			if(isBooked) {
				System.out.println("Slot " + slotNum + 
						" | Name: " + name + 
						" | Vehicle: " + vehicle + 
						" | Time In: " + timeIn + 
						" | Time Out: " + timeOut);
		    }
		}
	}
	
	// =================== ParkingSlot Class ===================
	
	static class parkinglot{
		
		parkingSlot[] slot;
		
		parkinglot(int totalslots){
			slot = new parkingSlot[totalslots];
			for(int i=0; i<totalslots; i++) {
				slot[i] = new parkingSlot(i+1);
			}
		}
		
		void showAvailable() {
			System.out.println("Available Slots: ");
			boolean free = false;
			for(parkingSlot s : slot) {
				if(!s.isBooked) {
					System.out.println(s.slotNum + "");
					free = true;
				}
			}
			if(!free) {
				System.out.println("None");
			}
		}
		
		void checkIn(int slotNum, String name, String vehicleNum, int timeIn) {
			if(slotNum < 1 || slotNum > slot.length) {
				System.out.println("Invalid Slots");
			}
			
			parkingSlot s = slot[slotNum - 1];
			if(s.isBooked) {
				System.out.println("Slot already booked!");
			}else {
				s.checkIn(name, vehicleNum, timeIn);
			    System.out.println("Checked In Successfully at Slot " + slotNum);
			}
		}
		
		void checkOut(int slotNum, int timeOut) {
			if(slotNum < 1 || slotNum > slot.length) {
				System.out.println("Invalid Slots");
				
			}
			
			parkingSlot s = slot[slotNum - 1];
			if(!s.isBooked) {
				System.out.println("Slot already empty!");
			}
			
			int in = s.timeIn;
			s.checkOut(timeOut);

			int hours = timeOut - in;
            if (hours <= 0) hours = 1; // minimum 1 hour charge

            int totalBill = hours * 10;  
            
            System.out.println("\n---------- PARKING BILL ----------");
            System.out.println("Customer Name  : " + s.name);
            System.out.println("Vehicle Number : " + s.vehicle);
            System.out.println("Slot Number    : " + s.slotNum);
            System.out.println("Time In        : " + s.timeIn);
            System.out.println("Time Out       : " + timeOut);
            System.out.println("Hours Parked   : " + hours);
            System.out.println("Total Amount   : " + totalBill +"rs");
            System.out.println("----------------------------------\n");

            s.release();
		}
		
		public void showAll() {
			System.out.println("\nCurrently Parked Vehicles:");
			System.out.println("");
			boolean found = false;
			for(parkingSlot s : slot) {
				if(s.isBooked) {
					s.showDetails();
					found = true;
				}
			}
			
			if(!found) {
				System.out.println("No Vehicles Parked!");
			}
		}
	}
	
	
	
	public static void main(String[] args) {
		
		Scanner sc = new Scanner(System.in);
		parkinglot lot = new parkinglot(10);
		int choice;
		
		System.out.println("===== Parking Management System =====");
		
		do {
			System.out.println("\n1. Show Available Slots");
            System.out.println("2. Check-In Vehicle");
            System.out.println("3. Check-Out Vehicle");
            System.out.println("4. Show All Parked Vehicles");
            System.out.println("5. Exit");
            System.out.print("Enter your choice: ");
            choice = sc.nextInt();
            sc.nextLine();
            
            switch(choice) {
            	case 1:
            		lot.showAvailable();
            		break;
            	case 2:
            		System.out.print("");
            		lot.showAvailable();
            		System.out.print("\nEnter Slot Number: ");
            		int slotNo = sc.nextInt();
            		sc.nextLine();
            		System.out.print("Enter Customer Name: ");
                    String name = sc.nextLine();
                    System.out.print("Enter Vehicle Number: ");
                    String vehicleNo = sc.nextLine();
                    System.out.print("Enter Time In: ");
                    int timeIn = sc.nextInt();
                    lot.checkIn(slotNo, name, vehicleNo, timeIn);
                    break;
            	case 3:
            		System.out.print("");
            		lot.showAll();
                    System.out.print("\nEnter Slot Number for Checkout: ");
                    int outSlot = sc.nextInt();
                    sc.nextLine();
                    System.out.print("Enter Time Out: ");
                    int timeOut = sc.nextInt();
                    lot.checkOut(outSlot, timeOut);
                    break;
            	case 4:
                    lot.showAll();
                    break;

                case 5:
                    System.out.println("Don't come again!!!");
                    break;

                default:
                    System.out.println("Invalid choice!");
            		
            }
     	
            
         }while(choice != 5);
            
		 sc.close();
		
	}

}
