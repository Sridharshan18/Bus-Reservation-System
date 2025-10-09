package busResv;

import java.util.Scanner;

public class BusDemo {

    public static void main(String[] args){

        BusDAO busDAO = new BusDAO();

        try {
              busDAO.displayBusInfo();

              int userOption = 1;
              Scanner scanner = new Scanner(System.in);

            while(userOption == 1) {
                System.out.println("Enter 1 to Book and 2 to Exit..");
                userOption = scanner.nextInt();
                if (userOption == 1) {
                    Booking booking = new Booking();
                    if (booking.isAvailable()) {
                        BookingsDAO bookingsDAO = new BookingsDAO();
                        bookingsDAO.addBooking(booking);
                        System.out.println("Your Booking is Confirmed");
                    } else {
                        System.out.println("Sorry... Bus is full . Try another bus or date");
                    }
                }
        }

            scanner.close();

        }
        catch(Exception e)
        {
            System.out.println(e);
        }
    }
}

