package busResv;

import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

public class BusDAO{

    public void displayBusInfo() throws SQLException {
        String query = "select * from buses";
        Connection con = DbConnection.getConnection();
        Statement st = con.createStatement();
        ResultSet rs = st.executeQuery(query);

        while(rs.next())
        {
            System.out.println("Bus No : "+rs.getInt(1));
            System.out.println("Travels Name :" + rs.getString(2));
            if(rs.getInt(3)==0)
            {
                System.out.println("AC : No" );
            }
            else
            {
                System.out.println("AC");
            }
            System.out.println("Capacity : " + rs.getInt(4));
        }
        System.out.println("--------------------------------------------------------------------------------");
    }

    public int getCapacity(int busNo) throws SQLException {
        String query = "select capacity from buses where id="+busNo;
        Connection con = DbConnection.getConnection();
        Statement st = con.createStatement();
        ResultSet rs = st.executeQuery(query);
        rs.next();
        return rs.getInt(1);
    }
}
