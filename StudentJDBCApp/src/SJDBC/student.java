package SJDBC;

import java.sql.*;
import java.util.Scanner;

public class Student {

    static final String URL = "jdbc:mysql://localhost:3306/school";
    static final String USER = "root";
    static final String PASS = "1234";   // use your MySQL password

    public static void main(String[] args) {

        try {
            Connection con = DriverManager.getConnection(URL, USER, PASS);
            System.out.println("Connected to Database!");

            Scanner sc = new Scanner(System.in);

            while (true) {
                System.out.println("\n1 Add  2 Update  3 Delete  4 Search  5 Exit");
                System.out.print("Choose: ");
                int ch = sc.nextInt();

                switch (ch) {

                    case 1:
                        sc.nextLine();
                        System.out.print("Name: ");
                        String name = sc.nextLine();

                        System.out.print("Marks: ");
                        int marks = sc.nextInt();

                        String grade = (marks>=80)?"A":(marks>=60)?"B":(marks>=40)?"C":"Fail";

                        PreparedStatement ps = con.prepareStatement(
                                "INSERT INTO student(name,marks,grade) VALUES(?,?,?)");

                        ps.setString(1, name);
                        ps.setInt(2, marks);
                        ps.setString(3, grade);

                        ps.executeUpdate();
                        System.out.println("Student Added!");
                        break;

                    case 2:
                        System.out.print("ID: ");
                        int id = sc.nextInt();

                        System.out.print("New Marks: ");
                        int newMarks = sc.nextInt();

                        String newGrade = (newMarks>=80)?"A":(newMarks>=60)?"B":(newMarks>=40)?"C":"Fail";

                        PreparedStatement up = con.prepareStatement(
                                "UPDATE student SET marks=?, grade=? WHERE id=?");

                        up.setInt(1, newMarks);
                        up.setString(2, newGrade);
                        up.setInt(3, id);

                        up.executeUpdate();
                        System.out.println("Updated!");
                        break;

                    case 3:
                        System.out.print("ID: ");
                        int did = sc.nextInt();

                        PreparedStatement del = con.prepareStatement(
                                "DELETE FROM student WHERE id=?");

                        del.setInt(1, did);
                        del.executeUpdate();
                        System.out.println("Deleted!");
                        break;

                    case 4:
                        System.out.print("ID: ");
                        int sid = sc.nextInt();

                        PreparedStatement se = con.prepareStatement(
                                "SELECT * FROM student WHERE id=?");

                        se.setInt(1, sid);
                        ResultSet rs = se.executeQuery();

                        if (rs.next()) {
                            System.out.println("Name: " + rs.getString("name"));
                            System.out.println("Marks: " + rs.getInt("marks"));
                            System.out.println("Grade: " + rs.getString("grade"));
                        } else {
                            System.out.println("Not found!");
                        }
                        break;

                    case 5:
                        con.close();
                        System.out.println("Exit");
                        return;
                }
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}