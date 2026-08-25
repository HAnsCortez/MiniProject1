package Mini_Project;
import java.util.Scanner;
public class Group2_Mproject {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
	
Scanner sc = new Scanner(System.in);
char[][] seats = new char[5][8];

   // initialize all seats as available (O)
    for (int i = 0; i < 5; i++) {
    	for (int j = 0; j < 8; j++) {
    		seats[i][j] = 'O';
	    }
	}

		        while (true) {
		            System.out.println("\n==== AVR SEAT RESERVATION ====");
		            System.out.println("1. Reserve Seat");
		            System.out.println("2. Cancel Reservation");
		            System.out.println("3. Display Seat Map");
		            System.out.println("4. Exit");
		            System.out.print("Enter choice: ");
		            int choice = sc.nextInt();
		            sc.nextLine(); // consume newline

		            	switch (choice) {
		            		case 1:
		            			System.out.print("Enter seat (e.g., A1): ");
		            			String reserveSeat = sc.nextLine().toUpperCase();
		            			int rRow = reserveSeat.charAt(0) - 'A';
		            			int rCol = reserveSeat.charAt(1) - '1';
		            				if (valid(rRow, rCol)) {
		            					if (seats[rRow][rCol] == 'O') {
		            						seats[rRow][rCol] = 'X';
		            						System.out.println("Seat reserved!");
		                                } else {
		                                      System.out.println("Already reserved.");
		                                }
		                            } else {
		                            	System.out.println("Invalid seat.");
		                             }
		            					break;

		            		 case 2:
		            			System.out.print("Enter seat (e.g., A1): ");
		            			String cancelSeat = sc.nextLine().toUpperCase();
		            			int cRow = cancelSeat.charAt(0) - 'A';
		            			int cCol = cancelSeat.charAt(1) - '1';
		            			if (valid(cRow, cCol)) {
		                        if (seats[cRow][cCol] == 'X') {
		                            seats[cRow][cCol] = 'O';
		                            System.out.println("Reservation cancelled!");
		                        } else {
		                            System.out.println("Seat not reserved.");
		                        }
		            			} else {
		            				System.out.println("Invalid seat.");
		            			}
		            				break;

		            		 case 3:
		            			display(seats);
		            			 break;

		                case 4:
		                    System.out.println("Goodbye!");
		                    return;

		                default:
		                    System.out.println("Invalid choice.");
		            }
		        }
		    }

		    static boolean valid(int row, int col) {
		        return row >= 0 && row < 5 && col >= 0 && col < 8;
		    }

		    static void display(char[][] seats) {
		        System.out.println("\n==== AVR SEAT MAP ====");
		        System.out.print("    ");
		        for (int j = 1; j <= 8; j++) System.out.print(j + " ");
		        System.out.println();
		        for (int i = 0; i < 5; i++) {
		            System.out.print((char)('A' + i) + "   ");
		            for (int j = 0; j < 8; j++) {
		                System.out.print(seats[i][j] + " ");
		            }
		            System.out.println();
		        }

		        int available = 0, reserved = 0;
		        for (int i = 0; i < 5; i++) {
		            for (int j = 0; j < 8; j++) {
		                if (seats[i][j] == 'O') available++;
		                else reserved++;
		            }
		        }
		        System.out.println("\nAvailable: " + available + " of 40 seats");
		        System.out.printf("Occupancy: %.2f%%\n", (reserved * 100.0 / 40));
		    }
		

	

		      
	}


