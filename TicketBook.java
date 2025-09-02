
import java.util.*;

public class TicketBook{
    // static int id = 1;
    static int availableLeft = 2;
    static int availableRight = 0;
    static int availableMiddle = 0;
    static int reserved = 1;
    static int waiting = 1;

    static Queue<Integer> reservedQ = new LinkedList<>();
    static Queue<Integer> waitingQ = new LinkedList<>();
    static List<Integer> list = new ArrayList<>();

    static List<Integer> leftPos = new ArrayList<>();
    static List<Integer> rightPos = new ArrayList<>();
    static List<Integer> middlePos = new ArrayList<>();

    static List<Integer> reservedPos = new ArrayList<>();
    static List<Integer> waitingPos = new ArrayList<>();

    static Map<Integer, Passenger> passengerMap = new HashMap<>();

    // till this just for initializing man
    // now time to input variables in List

    static{
        for(int i = 1 ; i <= availableLeft ; i++){
            leftPos.add(i);
            rightPos.add(i);
            middlePos.add(i);
        }
        for(int i = 1 ; i <= reserved ; i++){
            reservedPos.add(i);
            waitingPos.add(i);
        }
    }

    // now all are done, time for functions.
    // time for functions mate.

    public void bookTickets(Passenger p){
        if (waiting == 0){
            System.out.println();
            System.out.print("No Tickets Left!");
            return;}

        if((p.pref == 'l' && availableLeft >0) || (p.pref == 'r' && availableRight >0) || (p.pref == 'm' && availableMiddle >0)){

            System.out.println();
            System.out.println("Preference is available!");
            if(p.pref == 'l'){
                System.out.println("Left Seat given");
                 p.allocated = leftPos.get(0);
                p.allocatedc = 'l';
                passengerMap.put(p.id, p);
                list.add(p.id);
                leftPos.remove(0);
                availableLeft--;}

            else if(p.pref == 'r'){
                System.out.println("Right Seat given");
                p.allocated = rightPos.get(0);
                p.allocatedc = 'r';
                passengerMap.put(p.id, p);
                list.add(p.id);
                rightPos.remove(0);
                availableRight--;}
                
            else if(p.pref == 'm'){
                System.out.println("Middle Seat given");
                p.allocated = middlePos.get(0);
                p.allocatedc = 'm';
                passengerMap.put(p.id, p);
                list.add(p.id);
                middlePos.remove(0);
                availableMiddle--;}

            else System.out.print("Invalid input");}


            else{
                if(availableLeft >0){
                    System.out.println();
                    System.out.println("Your preference was unavailable.\nAlloted Left Seat");
                    p.allocated = leftPos.get(0);
                    p.allocatedc = 'l';
                    passengerMap.put(p.id, p);
                    list.add(p.id);
                    leftPos.remove(0);
                    availableLeft--;}

                else if(availableMiddle >0){
                    System.out.println();
                    System.out.println("Your preference was unavailable.\nAlloted Middle Seat");
                    p.allocated = middlePos.get(0);
                    p.allocatedc = 'm';
                    passengerMap.put(p.id, p);
                    list.add(p.id);
                    middlePos.remove(0);
                    availableMiddle--;}

                else if(availableRight >0){
                    System.out.println();
                    System.out.println("Your preference was unavailable.\nAlloted Right Seat");
                    p.allocated = rightPos.get(0);
                    p.allocatedc = 'r';
                    passengerMap.put(p.id, p);
                    list.add(p.id);
                    rightPos.remove(0);
                    availableRight--;}

                else if(reserved > 0){
                    System.out.println();
                    System.out.println("Your have been put on reserved list, Kindly wait for further updates!");
                    p.allocated = reservedPos.get(0);
                    p.allocatedc = 's';
                    passengerMap.put(p.id , p);
                    list.add(p.id);
                    reservedQ.add(p.id);
                    reservedPos.remove(0);
                    reserved--; 
                }
                else{
                    System.out.println();
                    System.out.println("Your have been put on waiting list, Kindly wait for further updates!");
                    p.allocated = waitingPos.get(0);
                    p.allocatedc = 'w';
                    passengerMap.put(p.id , p);
                    list.add(p.id);
                    waitingQ.add(p.id);
                    waitingPos.remove(0);
                    waiting--;
                }
                }
        }

    // public void cancelTickets(int id){
    //     if(!passengerMap.contains(id))
    // }
    public void cancelTickets(int id){
    if(!passengerMap.containsKey(id)){
        System.out.println("Invalid Passenger ID");
        return;
    }

    Passenger p = passengerMap.get(id);
    passengerMap.remove(id);
    list.remove(Integer.valueOf(id));

    char type = p.allocatedc;
    int pos = p.allocated;

    System.out.println("\nPassenger with ID " + id + " has cancelled their ticket.");

    // Return the seat to the corresponding category
    if(type == 'l'){
        availableLeft++;
        leftPos.add(pos);
    }
    else if(type == 'm'){
        availableMiddle++;
        middlePos.add(pos);
    }
    else if(type == 'r'){
        availableRight++;
        rightPos.add(pos);
    }
    else if(type == 's'){  // Reserved
        reserved++;
        reservedPos.add(pos);
        reservedQ.remove(Integer.valueOf(id));
    }
    else if(type == 'w'){  // Waiting
        waiting++;
        waitingPos.add(pos);
        waitingQ.remove(Integer.valueOf(id));
    }

    // Promote from reserved to confirmed
    if(!reservedQ.isEmpty()){
        int reservedId = reservedQ.poll();
        Passenger rp = passengerMap.get(reservedId);
        reservedPos.add(rp.allocated); // return old reserved position
        reserved++;

        if(availableLeft > 0){
            rp.allocated = leftPos.get(0);
            rp.allocatedc = 'l';
            leftPos.remove(0);
            availableLeft--;
        }
        else if(availableMiddle > 0){
            rp.allocated = middlePos.get(0);
            rp.allocatedc = 'm';
            middlePos.remove(0);
            availableMiddle--;
        }
        else if(availableRight > 0){
            rp.allocated = rightPos.get(0);
            rp.allocatedc = 'r';
            rightPos.remove(0);
            availableRight--;
        }

        System.out.println("Passenger with ID " + reservedId + " moved from Reserved to Confirmed");
    }

    // Promote from waiting to reserved
    if(!waitingQ.isEmpty()){
        int waitingId = waitingQ.poll();
        Passenger wp = passengerMap.get(waitingId);
        waitingPos.add(wp.allocated); // return old waiting position
        waiting++;

        wp.allocated = reservedPos.get(0);
        wp.allocatedc = 's';
        reservedPos.remove(0);
        reservedQ.add(waitingId);
        reserved--;

        System.out.println("Passenger with ID " + waitingId + " moved from Waiting to Reserved");
    }
}

    public void printTickets(){
        for(Passenger p : passengerMap.values()){
            System.out.println();
            System.out.println("User ID: " + p.id);
            System.out.println("User Name: " + p.name);
            System.out.println("User Age: " + p.age);
            System.out.println("User Preference: " + p.pref);
            System.out.println("User Allocated: " + p.allocated + '_' + p.allocatedc);
        }
    }

    public void printAvail(){
        System.out.println("Available left tickets: " + availableLeft);
        System.out.println("Available middle tickets: " + availableMiddle);
        System.out.println("Available right tickets: " + availableRight);
        System.out.println("Available reserved tickets: " + reserved);
        System.out.println("Available waitiing tickets: " + waiting);
    }

}
