import java.sql.*;
import java.util.*;

public class booking {
    public Connection conn = null;
    dbms dbs;

    booking(Connection con) {
        conn = con;
        dbs = new dbms(con);
    }

    Scanner sc = new Scanner(System.in);
    String tempid;

    void bookk(String tempid, long mob) throws Exception {

        String createProcedure = "CREATE PROCEDURE BookSeat( IN seatType VARCHAR(10), IN matchID INT,  OUT "
                + "resultMessage VARCHAR(100)) "
                + "    BEGIN "
                + "     DECLARE availableSeats INT; "
                + "     IF seatType = 'Platinum' THEN "
                + "         SELECT m_pseats INTO availableSeats "
                + "            FROM matches "
                + "        WHERE m_id = matchID; "
                + "       IF availableSeats > 0 THEN "
                + "             UPDATE matches "
                + "             SET m_pseats = m_pseats - 1 "
                + "            WHERE m_id = matchID; "
                + "        SET resultMessage = 'Platinum seat booked successfully.'; "
                + "        ELSE "
                + "              SET resultMessage = 'No Platinum seats available.'; "
                + "        END IF; "
                + "    ELSEIF seatType = 'Gold' THEN "
                + "       SELECT m_gseats INTO availableSeats "
                + "       FROM matches "
                + "      WHERE m_id = matchID;"
                + "       IF availableSeats > 0 THEN "
                + "       UPDATE matches "
                + "           SET m_gseats = m_gseats - 1 "
                + "           WHERE m_id = matchID; "
                + "             SET resultMessage = 'Gold seat booked successfully.'; "
                + "       ELSE "
                + "               SET resultMessage = 'No Gold seats available.'; "
                + "          END IF; "
                + "       ELSE"
                + "          SET resultMessage = 'Invalid seat type. Please enter Platinum or Gold.'; "
                + "      END IF; "
                + "    END;";

       
        System.out.print("Enter the match ID: ");
        int matchID = sc.nextInt();
        int a = dbs.checkk(matchID);
        if (a == 0) {
            System.out.println("Match id not valid");
            bookk(tempid, mob);
        }
        System.out.println("Enter seat type (Platinum/Gold): ");
        String seatType = sc.next();

        System.out.print("Enter the number of tickets you want to book: ");
        int ticketCount = sc.nextInt();

        int seatPrice = dbs.getSeatPrice(matchID, seatType);
        int totalPrice = seatPrice * ticketCount;

        System.out.println("Total price for " + ticketCount + " " + seatType + " seats is: " + totalPrice);
        if (totalPrice == 0) {
            System.out.println("Enter valid match ID");
            bookk(tempid, mob);
        }

        System.out.print("Enter the payment amount: ");
        int payment = sc.nextInt();

        if (payment == totalPrice) {
            System.out.println("Payment successful. Booking your tickets...");

            String callProcedure = "{CALL BookSeat(?, ?,?)}";
            try (CallableStatement cstmt = conn.prepareCall(callProcedure)) {
                cstmt.setString(1, seatType);
                cstmt.setInt(2, matchID);
                cstmt.registerOutParameter(3, java.sql.Types.VARCHAR);
                cstmt.execute();

                String resultMessage = cstmt.getString(3);
                System.out.println("Result: " + resultMessage);

                if (resultMessage.contains("booked successfully")) {

                    dbs.recordBooking(tempid, mob, matchID, seatType, ticketCount, totalPrice);
                    return;
                }
            }
        } else {
            System.out.println("Payment failed. Please enter the correct amount.");
            bookk(tempid, mob);

        }

    }

}
