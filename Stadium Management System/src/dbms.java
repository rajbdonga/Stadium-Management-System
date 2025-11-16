
import java.sql.*;
import java.util.*;

public class dbms {
    Connection con;

    dbms(Connection con) {
        this.con = con;
    }

    // public void defaullt() throws Exception {
    // String sql = "DELETE FROM matches WHERE m_date <= NOW()";
    // Statement st = con.createStatement();
    // st.executeUpdate(sql);

    // }

    Scanner sc = new Scanner(System.in);
    manage Manage = new manage();

    public void remove(Connection con) throws Exception {
        System.out.println("Enter match unique id or match id");
        int id = sc.nextInt();
        String sql = "delete from matches where m_id = ?";
        PreparedStatement pst = con.prepareStatement(sql);
        pst.setInt(1, id);
        pst.execute();
    }

    int checkk(int id) throws Exception {
        String sql = "select m_id from matches";
        Statement st = con.createStatement();
        ResultSet rs = st.executeQuery(sql);
        System.out.println("------Match Details------");

        while (rs.next()) {
            int a = rs.getInt(1);
            if (a == 0)
                System.out.println();

            return 1;
        }
        return 0;
    }

    public void insertt(Connection con, String f, String l, long mo, String i, String pass) throws Exception {
        String fname = f;
        String lname = l;
        long mobilenumber = mo;
        String id = i;
        String password = pass;

        Manage.insert_Last(fname, lname, mobilenumber, id, pass);
        String sql = "insert into user(u_fname,u_lname,u_mo,u_eid,u_pass) values(?,?,?,?,?)";
        PreparedStatement pst = con.prepareStatement(sql);
        pst.setString(1, fname);
        pst.setString(2, lname);
        pst.setLong(3, mobilenumber);
        pst.setString(4, id);
        pst.setString(5, password);
        Manage.peek();

        pst.execute();
    }

    void user() throws Exception {
        String sql = "select * from user";
        PreparedStatement pst = con.prepareStatement(sql);

        ResultSet rs = pst.executeQuery();

        while (rs.next()) {
            System.out.println("--------- YOUR DETAILS ---------");
            System.out.println("First Name: " + rs.getString(2));
            System.out.println("Last Name: " + rs.getString(3));
            System.out.println("Id: " + rs.getString(5));
            System.out.println("Password : " + rs.getString(6));
            System.out.println("Mobile Number: " + rs.getLong(4));

            System.out.println();

        }
    }

    void displaymatches() throws Exception {
        String sql = "select * from matches";
        Statement st = con.createStatement();
        ResultSet rs = st.executeQuery(sql);
        System.out.println("------Match Details------");

        while (rs.next()) {
            System.out.println("Match id : " + rs.getInt(1));
            System.out.println("Name: " + rs.getString(2));
            System.out.println("Date & Time : " + rs.getTimestamp(3));
            System.out.println("Venue : " + rs.getString(4));
            System.out.println("Platinum Seats : " + rs.getInt(5));
            System.out.println("Platinum Price : " + rs.getInt(7));
            System.out.println("Gold Price : " + rs.getInt(6));

            System.out.println("Gold seats : " + rs.getInt(8));
            System.out.println();

        }
        if (!rs.next()) {

            System.out.println();
            System.out.println("No matches found");
            System.out.println();

        }

    }

    int check(int mnum) throws Exception {
        String sql = "select m_id from matches";
        Statement st = con.createStatement();
        ResultSet rs = st.executeQuery(sql);
        while (rs.next()) {

            if (rs.getInt(1) == mnum) {
                return rs.getInt(1);
            }
        }
        return rs.getInt(1);

    }

    String user_match;
    Timestamp user_date;
    String user_venue;

    void search(String name) throws SQLException {
        // String sql = "{call search(?,?,?,?)}";
        String sql1 = "select * from matches where m_name like '%" + name + "%'";
        Statement st = con.createStatement();
        ResultSet rs = st.executeQuery(sql1);
        System.out.println("--------Match Details--------");
        System.out.println();
        while (rs.next()) {
            System.out.println("Name : " + rs.getString(2));
            System.out.println("Date & Time : " + rs.getString(3));
            System.out.println("Venue : " + rs.getString(4));
            System.out.println("Seats : " + rs.getString(5));
            System.out.println("Price : " + rs.getInt(6));
            System.out.println();

        }
        if (rs == null) {
            System.out.println();
            System.out.println("Mtch not found");
            System.out.println();
        }

    }

    void profile(String tempid) throws Exception {

        String sql = "select * from user where u_eid = ?";
        PreparedStatement pst = con.prepareStatement(sql);

        pst.setString(1, tempid);
        ResultSet rs = pst.executeQuery();

        while (rs.next()) {
            System.out.println("--------- YOUR DETAILS ---------");
            System.out.println("First Name: " + rs.getString(2));
            System.out.println("Last Name: " + rs.getString(3));
            System.out.println("Id: " + rs.getString(5));
            System.out.println("Password : " + rs.getString(6));
            System.out.println("Mobile Number: " + rs.getLong(4));

            System.out.println();

        }
    }

    long getnumber(String tempid) throws Exception {
        String sql = "select u_mo from user where u_eid = ?";
        PreparedStatement pst = con.prepareStatement(sql);
        pst.setString(1, tempid);
        ResultSet rs = pst.executeQuery();
        long mo = 0;
        while (rs.next()) {
            mo = rs.getLong("u_mo");
        }
        return mo;
    }

    void history(String tempid) throws Exception {
        String sql = "select * from history where user_id = ?";
        PreparedStatement pst = con.prepareStatement(sql);

        pst.setString(1, tempid);
        ResultSet rs = pst.executeQuery();
        System.out.println("---------Your history---------");
        int m = 0;
        while (rs.next()) {
            m++;
            System.out.println("User id : " + rs.getString(2));
            System.out.println("Mobile number : " + rs.getString(3));
            System.out.println("Match: " + rs.getString(4));
            System.out.println("Date & Time : " + rs.getString(5));
            System.out.println("Platinum : " + rs.getString(6));
            System.out.println("Gold : " + rs.getString(7));

            System.out.println("Price : " + rs.getString(8));

            System.out.println();

        }
        if (m == 0) {
            System.out.println();
            System.out.println("No history");
        }
    }

    void update(int num, String tempid) throws Exception {
        if (num == 1) {

            System.out.println("Enter new Email Id : ");
            String eid = null;
            try {
                eid = sc.next();
            } catch (Exception e) {
                System.out.println("Enter valid ID");
            }
            String sql = "update user set u_eid = ? where u_eid = ?";
            PreparedStatement pst = con.prepareStatement(sql);
            pst.setString(2, tempid);
            pst.setString(1, eid);
            pst.executeUpdate();
            System.out.println("------Updated Profile------");
            profile(eid);

        }
        if (num == 2) {
            System.out.println("Enter firstname : ");
            String fname = null;
            try {
                fname = sc.next();
            } catch (Exception e) {
                System.out.println("Enter valid name");
            }
            String sql = "update user set u_fname = ? where u_eid = ?";
            PreparedStatement pst = con.prepareStatement(sql);
            pst.setString(2, tempid);
            pst.setString(1, fname);
            pst.executeUpdate();
            System.out.println("------Updated Profile------");
            profile(tempid);

        }
        if (num == 3) {
            System.out.println("Enter Lastname : ");
            String lname = null;
            try {
                lname = sc.next();
            } catch (Exception e) {
                System.out.println("Enter valid name");
            }
            String sql = "update user set u_lname = ? where u_eid = ?";
            PreparedStatement pst = con.prepareStatement(sql);
            pst.setString(2, tempid);
            pst.setString(1, lname);
            pst.executeUpdate();
            System.out.println("------Updated Profile------");
            profile(tempid);

        }
        if (num == 4) {
            System.out.println("Enter Mobilenumber : ");
            String numer = null;
            try {
                numer = sc.next();
            } catch (Exception e) {
                System.out.println("Enter valid number");
            }
            String sql = "update user set u_mo = ? where u_eid = ?";
            PreparedStatement pst = con.prepareStatement(sql);
            pst.setString(2, tempid);
            pst.setString(1, numer);
            pst.executeUpdate();
            System.out.println("------Updated Profile------");
            profile(tempid);

        }
    }

    void seat() throws Exception {
        String sql = "";
        Statement st = con.createStatement();
    }

    void recorddetails() throws Exception {
        String sql = "select * from record ";
        PreparedStatement pst = con.prepareStatement(sql);

        ResultSet rs = pst.executeQuery();
        System.out.println("---------Records---------");
        int m = 0;
        while (rs.next()) {
            m++;
            System.out.println("Record id: " + rs.getString(1));
            System.out.println("User id : " + rs.getString(2));
            System.out.println("User mobile number : " + rs.getString(3));
            System.out.println("Platinum: " + rs.getString(4));
            System.out.println("Gold : " + rs.getString(5));
            System.out.println("Price : " + rs.getString(6));
            System.out.println("Match  : " + rs.getString(7));
            System.out.println("Match venue : " + rs.getString(8));

            System.out.println();

        }
        if (m == 0) {
            System.out.println();
            System.out.println(" No record found ");
        }
    }

    public int getSeatPrice(int matchID, String seatType) throws Exception {

        if (seatType.equalsIgnoreCase("platinum")) {
            String sql = "select m_platinumprice,m_name,m_venue,m_date from matches where m_id = ?";
            try (PreparedStatement pstmt = con.prepareStatement(sql)) {

                pstmt.setInt(1, matchID);
                try (ResultSet rs = pstmt.executeQuery()) {
                    if (rs.next()) {
                        user_match = rs.getString("m_name");
                        user_venue = rs.getString("m_venue");
                        user_date = rs.getTimestamp("m_date");
                        return rs.getInt("m_platinumprice");
                    }
                }
            }

        } else if (seatType.equalsIgnoreCase("gold")) {
            String sql = "select m_goldprice,m_name,m_venue,m_date from matches where m_id = ?";
            try (PreparedStatement pstmt = con.prepareStatement(sql)) {

                pstmt.setInt(1, matchID);
                try (ResultSet rs = pstmt.executeQuery()) {
                    if (rs.next()) {
                        user_match = rs.getString("m_name");
                        user_venue = rs.getString("m_venue");
                        user_date = rs.getTimestamp("m_date");
                        return rs.getInt("m_goldprice");
                    }
                }
            }

        } else {
            System.out.println("Enter valid match id");
        }
        return 0;
    }

    public void recordBooking(String tempid, long mmob, int matchID, String seatType, int ticketCount, int totalPrice)
            throws Exception {

        String insertRecord = "INSERT INTO record (u_id, u_mo, u_platinum, u_gold,s_price,s_match,s_venue) VALUES (?, ?, ?, ?,?,?,?);";
        try (PreparedStatement pstmt = con.prepareStatement(insertRecord)) {
            pstmt.setString(1, tempid);
            pstmt.setLong(2, mmob);
            if (seatType.equalsIgnoreCase("platinum")) {
                pstmt.setInt(3, ticketCount);
                pstmt.setInt(4, 0);

            } else {
                pstmt.setInt(3, 0);
                pstmt.setInt(4, ticketCount);

            }

            pstmt.setInt(5, totalPrice);
            pstmt.setString(6, user_match);
            pstmt.setString(7, user_venue);
            pstmt.executeUpdate();
        }

        String insertHistory = "INSERT INTO history (user_id, user_mo, user_match, user_date,user_platinum,user_gold,user_price) VALUES (?, ?, ?, ?,?,?,?) ;";
        try (PreparedStatement pstmt = con.prepareStatement(insertHistory)) {
            pstmt.setString(1, tempid);
            pstmt.setLong(2, mmob);
            pstmt.setString(3, user_match);
            pstmt.setTimestamp(4, user_date);
            if (seatType.equalsIgnoreCase("platinum")) {
                pstmt.setInt(5, ticketCount);
                pstmt.setInt(6, 0);
            } else {
                pstmt.setInt(5, 0);
                pstmt.setInt(6, ticketCount);
            }
            pstmt.setInt(7, totalPrice);
            pstmt.executeUpdate();
        }

    }
}
