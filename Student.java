import java.sql.*;
import java.util.Scanner;
 public class Student  {

    int rollNo;
    String name;
    String course;
    int marks;

    public static void main(String[] args) {

        System.out.println("SMART STUDENT MANAGEMENT SYSTEM");
        System.out.println("--------------------------------");

        Student s1 = new Student();

        s1.rollNo = 101;
        s1.name = "GITIKA";
        s1.course = "BCA";
        s1.marks = 85;

        System.out.println("Roll Number: " + s1.rollNo);
        System.out.println("Name: " + s1.name);
        System.out.println("Course: " + s1.course);
        System.out.println("Marks: " + s1.marks);
        
String url = "jdbc:mysql://localhost:3306/student_management?useSSL=false&allowPublicKeyRetrieval=true&serverTimezone=UTC";

String username = "student_app";

// Yahan apna MySQL Server password likhna hai
String password = "gitanjli@9368#";

try {
    Class.forName("com.mysql.cj.jdbc.Driver");

    Connection con = DriverManager.getConnection(
        url, username, password
    );

    System.out.println("================================");
    System.out.println("MYSQL CONNECTION SUCCESSFUL!");
    System.out.println("Database: " + con.getCatalog());
    System.out.println("================================");

Scanner sc = new Scanner(System.in);

System.out.print("Enter Roll Number: ");
int rollNo = sc.nextInt();
sc.nextLine();

System.out.print("Enter Student Name: ");
String name = sc.nextLine();

System.out.print("Enter Course: ");
String course = sc.nextLine();

System.out.print("Enter Marks: ");
int marks = sc.nextInt();

String insertQuery = "INSERT INTO students (roll_no, name, course, marks) VALUES (?, ?, ?, ?)";

PreparedStatement insertPs = con.prepareStatement(insertQuery);

insertPs.setInt(1, rollNo);
insertPs.setString(2, name);
insertPs.setString(3, course);
insertPs.setInt(4, marks);

int rows = insertPs.executeUpdate();

System.out.println(rows + " Student Added Successfully!");

insertPs.close();

System.out.print("Enter Roll Number to Update: ");
int updateRoll = sc.nextInt();

System.out.print("Enter New Marks: ");
int newMarks = sc.nextInt();

String updateQuery =
    "UPDATE students SET marks = ? WHERE roll_no = ?";

PreparedStatement updatePs = con.prepareStatement(updateQuery);

updatePs.setInt(1, newMarks);
updatePs.setInt(2, updateRoll);

int updated = updatePs.executeUpdate();

if (updated > 0) {
    System.out.println("Student Updated Successfully!");
} else {
    System.out.println("Student Roll Number Not Found!");
}

updatePs.close();

System.out.print("Enter Roll Number to Delete: ");
int deleteRoll = sc.nextInt();

String deleteQuery = "DELETE FROM students WHERE roll_no = ?";

PreparedStatement deletePs = con.prepareStatement(deleteQuery);

deletePs.setInt(1, deleteRoll);

int deleted = deletePs.executeUpdate();

if (deleted > 0) {
    System.out.println("Student Deleted Successfully!");
} else {
    System.out.println("Student Roll Number Not Found!");
}

deletePs.close();

String query = "SELECT roll_no, name, course, marks FROM students";

PreparedStatement ps = con.prepareStatement(query);

ResultSet rs = ps.executeQuery();

System.out.println("\n--- ALL STUDENT RECORDS ---");

while (rs.next()) {
    System.out.println("Roll No: " + rs.getInt("roll_no"));
    System.out.println("Name: " + rs.getString("name"));
    System.out.println("Course: " + rs.getString("course"));
    System.out.println("Marks: " + rs.getInt("marks"));
    System.out.println("--------------------------");
}

rs.close();
ps.close();
    con.close();

} catch (ClassNotFoundException e) {

    System.out.println("MySQL Connector JAR not found!");
    e.printStackTrace();

} catch (SQLException e) {

    System.out.println("Database Connection Failed!");
    e.printStackTrace();
}
    }
}  

