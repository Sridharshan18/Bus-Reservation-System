package busResv;

import java.sql.SQLException;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Scanner;

public class Booking {

    String passengerName;
    int busNo;
    Date date;

    Booking()
    {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Enter the Passenger Name");
        passengerName = scanner.next();
        System.out.println("Enter the Bus No");
        busNo = scanner.nextInt();
        System.out.println("Enter the date dd-mm-yyyy");
        String dateF = scanner.next();
        SimpleDateFormat dateFormat = new SimpleDateFormat("dd-MM-yyyy");
        try {
            date = dateFormat.parse(dateF);
        } catch (ParseException e) {
            throw new RuntimeException(e);
        }

    }

    public  boolean isAvailable() throws SQLException {
        BusDAO busDAO = new BusDAO();
        BookingsDAO bookingsDAO = new BookingsDAO();
        int capacity = busDAO.getCapacity(busNo);
        int booked = bookingsDAO.getBookedCount(busNo,date);

        return booked<capacity;
    }
}
