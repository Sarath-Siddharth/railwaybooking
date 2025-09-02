import java.util.Scanner;

public class Main{
    public static void main(String[] args) {
        
        System.out.println("Welcome to flight reservation System");
        Scanner get = new Scanner(System.in);
        TicketBook booker = new TicketBook();
        
        boolean loop = true;

        while (loop) {

            System.out.println();
            System.out.println("Choose any one of the options \n1.Book Tickets\n2.Cancel Tickets\n3.Print Booked Tickets\n4.Print Availablity Tickets\n5.Exit");
            int inputFromUser = get.nextInt();

            switch (inputFromUser) {
                case 1:
                    System.out.print("Enter your name: "); get.nextLine();
                    String name = get.nextLine();
                    System.out.print("Enter your age: ");
                    int age = get.nextInt();
                    System.out.print("Enter your perference (l for left, r for right and m for middle): ");
                    char pref = get.next().charAt(0);
                    Passenger p = new Passenger(name,age,pref);
                    booker.bookTickets(p);
                    break;

                case 2:
                    System.out.print("Enter your ID: ");
                    int id = get.nextInt();
                    booker.cancelTickets(id);
                    break;

                case 3:
                    booker.printTickets();
                    break;
                case 4:
                    booker.printAvail();
                    break;
                case 5:
                    System.out.println("Thank you!");
                    loop=false;
                    break;
                default:
                    System.out.println("Invalid Option Entered");
            }
        }  
    get.close();}
}