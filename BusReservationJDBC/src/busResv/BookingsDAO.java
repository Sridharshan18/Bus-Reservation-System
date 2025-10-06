    package busResv;

    import java.sql.Connection;
    import java.sql.PreparedStatement;
    import java.sql.ResultSet;
    import java.sql.SQLException;

    import java.util.Date;

    public class BookingsDAO {

        public int getBookedCount(int busNo, Date date) throws SQLException {
            String query = "select count(passaengername) from bookings where busNo = ? and travel_date = ?";
            Connection con = DbConnection.getConnection();
            PreparedStatement preparedStatement = con.prepareStatement(query);
            java.sql.Date js = new java.sql.Date(date.getTime());
            preparedStatement.setInt(1,busNo);
            preparedStatement.setDate(2,js);
            ResultSet rs = preparedStatement.executeQuery();

            rs.next();

            return rs.getInt(1);

        }

        public void addBooking(Booking booking) throws SQLException {
            String query = "insert into bookings values (?,?,?)";
            Connection con = DbConnection.getConnection();
            PreparedStatement preparedStatement = con.prepareStatement(query);
            java.sql.Date js = new java.sql.Date(booking.date.getTime());
            preparedStatement.setString(1,booking.passengerName);
            preparedStatement.setInt(2,booking.busNo);
            preparedStatement.setDate(3,js);

            preparedStatement.executeUpdate();

        }


    }
