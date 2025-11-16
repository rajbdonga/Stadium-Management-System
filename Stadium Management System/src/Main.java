
import java.sql.*;
import java.util.*;

class manage extends Main {
    Scanner sca = new Scanner(System.in);
    Node head;

    class Node {
        String fname;
        String lname;
        long MobileNumber;
        String lid;
        String lpass;
        Node next;

        Node(String fname, String lname, long MobileNumber, String lid, String lpass) {
            this.fname = fname;
            this.lname = lname;
            this.MobileNumber = MobileNumber;
            this.lid = lid;
            this.lpass = lpass;
        }
    }

    void insert_Last(String fname, String lname, long MobileNumber, String lid, String lpass) {

        Node newNode = new Node(fname, lname, MobileNumber, lid, lpass);
        if (head == null) {
            head = newNode;
        } else {
            Node temp = head;
            while (temp.next != null) {
                temp = temp.next;
            }
            temp.next = newNode;
        }
    }

    void display() {
        Node temp = head;
        while (temp != null) {

            System.out.println("First name : " + temp.fname);
            System.out.println("Last name : " + temp.lname);
            System.out.println("Mobile Number : " + temp.MobileNumber);
            System.out.println("Login Id : " + temp.lid);
            System.out.println("Login Password : " + temp.lpass);

            temp = temp.next;

        }
        System.out.println("null");
    }

    void peek() {
        System.out.println("----- YOUR DETAILS -----");
        Node temp = head;
        while (temp.next != null) {
            temp = temp.next;
        }

        System.out.println("First name : " + temp.fname);
        System.out.println("Last name : " + temp.lname);
        System.out.println("Mobile Number : " + temp.MobileNumber);
        System.out.println("Login Id : " + temp.lid);
        System.out.println("Login Password : " + temp.lpass);

    }

    String fnamee() {
        String fname = "";
        try {
            System.out.print("Enter your firstname : ");
            fname = sca.next();
            if (fname.isBlank()) {
                System.out.println("Field can not be empty");
                fnamee();
            }
        } catch (Exception e) {
            System.out.println("Enter valid first name");
            fnamee();
        }

        return fname;

    }

    String lname = "";

    String lnamee() {

        try {
            System.out.print("Enter your lastname : ");
            lname = sca.next();
            if (lname.isBlank()) {
                System.out.println("Field can not be empty");
                lnamee();
            }
        } catch (Exception e) {
            System.out.println("Enter valid last name");
            lnamee();
        }

        return lname;

    }

    long MobileNumber = 0;

    long membermobilenumber() {

        try {
            System.out.println("Enter your Mobile number : ");
            MobileNumber = sca.nextLong();
            if (MobileNumber == 0) {
                System.out.println("Field can not be empty");
                membermobilenumber();
            }
        } catch (Exception e) {
            System.out.println("Enter valid mobile number");
            membermobilenumber();
        }

        return MobileNumber;
    }

    String lid;

    String eid() {

        System.out.println("Enter you email id : ");
        String eid = sca.next();
        if (eid.isBlank()) {
            System.out.println("Field can not be empty");
            eid();
        }
        return eid;
    }

    String lpass;

    String lpasss() {

        System.out.println("Create you password [minimum 8 character]");
        String lpass = sca.next();
        if (lpass.length() >= 8) {
            System.out.println("Enter you password again");
            String conpass = sca.next();
            if (lpass.equals(conpass)) {
                System.out.println("Password succefully created");

            } else {
                System.out.println("Enter same password");
                lpasss();
            }
        } else {
            System.out.println("Password length must be 8");
            lpasss();
        }

        return lpass;
    }

    void add(String fname, String lname, long MobileNumber, String lid, String lpass) {

        insert_Last(fname, lname, MobileNumber, lid, lpass);
    }

}

public class Main {

    public static void main(String[] args) throws Exception {

        String name;
        manage m = new manage();
        Scanner sc = new Scanner(System.in);
        String dburl = "jdbc:mysql://localhost:3306/Stadium Management System";
        String dbuser = "root";
        String dbpass = "";
        String driverName = "com.mysql.jdbc.Driver";

        Class.forName(driverName);
        Connection con = DriverManager.getConnection(dburl, dbuser, dbpass);
        dbms db = new dbms(con);
        booking book = new booking(con);
        if (con != null) {
            System.out.println();
            System.out.println("Connection Success");
            System.out.println();
        } else {
            System.out.println("Connection failed");
        }

        int n = 0;
        do {
            //db.defaullt();
            System.out.println();
            System.out.println("---------------------------------------------------");
            System.out.println("    Welcome to the Stadium Management System    ");
            System.out.println("---------------------------------------------------");
            System.out.println("\nChoose the option :\n1. Register \n2. Login \n3. Admin Page \n4. Exit ");
            n = sc.nextInt();

            switch (n) {

                case 1:
                    String f = m.fnamee();
                    String l = m.lnamee();
                    long mo = m.membermobilenumber();
                    String id = m.eid();
                    String pass = m.lpasss();
                    db.insertt(con, f, l, mo, id, pass);

                    break;
                case 2:
                    boolean q = false;
                    System.out.print("Enter your login id : ");
                    String tempid = sc.next();
                    System.out.print("Enter Your Password : ");
                    String temppass = sc.next();
                    String sql2 = "select u_eid,u_pass from user ";

                    Statement st = con.createStatement();
                    PreparedStatement pst1 = con.prepareStatement(sql2);

                    ResultSet c = pst1.executeQuery();
                    while (c.next()) {
                        if (c.getString("u_eid").equals(tempid) &&
                                c.getString("u_pass").equals(temppass)) {
                            System.out.println("---------WELCOME---------");
                            q = true;
                        }
                    }
                    if (q) {
                        int ch;
                        do {
                            System.out.println("1. Profile");
                            System.out.println("2. Update details");
                            System.out.println("3. Match Details");
                            System.out.println("4. Search match");
                            System.out.println("5. Ticket booking");
                            System.out.println("6. History");
                            System.out.println("7. Exit");
                            ch = sc.nextInt();
                            switch (ch) {
                                case 1:
                                    db.profile(tempid);
                                    break;
                                case 2:
                                    System.out.println("What you want to update");
                                    System.out
                                            .println("1. Email Id \n2. First name \n3. Last  name \n4. Mobile number ");
                                    int choice = sc.nextInt();
                                    switch (choice) {
                                        case 1:
                                            db.update(choice, tempid);
                                            break;
                                        case 2:
                                            db.update(choice, tempid);
                                            break;
                                        case 3:
                                            db.update(choice, tempid);
                                            break;
                                        case 4:
                                            db.update(choice, tempid);
                                            break;
                                        default:
                                            break;
                                    }
                                    break;
                                case 3:
                                    db.displaymatches();
                                    break;
                                case 4:
                                    System.out.println("Enter match name");
                                    String mname = sc.next();
                                    db.search(mname);
                                    break;
                                case 5:
                                    System.out.println("-----------Welcome to ticket booking portal-----------");
                                    long mob = db.getnumber(tempid);

                                    book.bookk(tempid, mob);

                                    break;
                                case 6:
                                    db.history(tempid);
                                    break;

                                default:

                                    break;
                            }
                        } while (ch != 7);

                    } else {
                        System.out.println("Enter valid Id or Password");
                    }
                    break;

                case 3:
                    System.out.print("Enter admin ID : ");
                    String aid = sc.next();
                    System.out.print("Enter admin Password : ");
                    String Apass = sc.next();

                    if (aid.equalsIgnoreCase("admin") && Apass.equalsIgnoreCase("admin")) {
                        int ch;
                        do {
                            System.out.println("---------WELCOME TO ADMIN PAGE---------");
                            System.out.println("1. Match list");
                            System.out.println("2. Add Match");
                            System.out.println("3. Delete Match");
                            System.out.println("4. Record");
                            System.out.println("5. Users");

                            System.out.println("6. Exit");
                            ch = sc.nextInt();
                            switch (ch) {
                                case 1:
                                    db.displaymatches();
                                    break;
                                case 2:
                                    // SimpleDateFormat format = new SimpleDateFormat("yyyy-mm-dd hh:mm:ss");

                                    System.out.println("Enter below details");
                                    System.out.println("Enter match name without space(MIvsCSK)");

                                    String match = sc.next();

                                    System.out.println("Enter match date with time( YYYY-MM-DD HH:MM:SS)");
                                    sc.nextLine();
                                    String user = sc.nextLine();

                                    Timestamp userTimestamp = Timestamp.valueOf(user);

                                    System.out.println("Enter match venue ");
                                    String venue = sc.nextLine();
                                    System.out.println("Enter platinum seats");
                                    int pseat = sc.nextInt();
                                    System.out.println("Enter gold seats");
                                    int gseat = sc.nextInt();
                                    System.out.println("Enter platinum Price");
                                    int pprice = sc.nextInt();
                                    System.out.println("Enter gold Price");
                                    int gprice = sc.nextInt();
                                    sc.nextLine();
                                    String sqll = "insert into matches(m_name,m_date,m_venue,m_pseats,m_gseats,m_goldprice,m_platinumprice) values (?,?,?,?,?,?,?) ";
                                    PreparedStatement mp = con.prepareStatement(sqll);
                                    mp.setString(1, match);
                                    mp.setTimestamp(2, userTimestamp);
                                    mp.setString(3, venue);
                                    mp.setInt(4, pseat);
                                    mp.setInt(5, gseat);
                                    mp.setInt(6, gprice);
                                    mp.setInt(7, pprice);

                                    mp.execute();

                                    break;

                                case 3:
                                    db.remove(con);
                                    break;
                                case 4:
                                    db.recorddetails();
                                    break;
                                    case 5:
                                    db.user();
                                default:
                                    break;
                            }
                        } while (ch != 6);

                    }

                    break;

                case 4:
                    System.out.println("---------THANK YOU---------");
                    System.exit(0);
                    break;
                default:
                    break;
            }
        } while (n != 4);
    }

}