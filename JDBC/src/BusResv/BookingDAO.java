package BusResv;
import java.util.Date;
import java.sql.*;

public class BookingDAO {

    // Count total seats booked, not just bookings
    public int getBookedSeats(int busNo, Date date) throws SQLException {
        String query = "SELECT COALESCE(SUM(num_of_passengers), 0) FROM booking WHERE bus_no=? AND travel_date=?";
        Connection con = DbConnection.getConnection();
        PreparedStatement pst = con.prepareStatement(query);
        java.sql.Date sqldate = new java.sql.Date(date.getTime());
        pst.setInt(1, busNo);
        pst.setDate(2, sqldate);
        ResultSet rs = pst.executeQuery();
        rs.next();
        return rs.getInt(1);
    }

    public void addBooking(Booking booking) throws SQLException {
        String query = "INSERT INTO booking (passenger_name, bus_no, travel_date, num_of_passengers) VALUES (?,?,?,?)";
        Connection con = DbConnection.getConnection();
        java.sql.Date sqldate = new java.sql.Date(booking.date.getTime());
        PreparedStatement pst = con.prepareStatement(query);
        pst.setString(1, booking.passengerName);
        pst.setInt(2, booking.busNo);
        pst.setDate(3, sqldate);
        pst.setInt(4, booking.numOfPassengers);
        pst.executeUpdate();
    }
}
