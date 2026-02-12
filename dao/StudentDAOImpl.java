package dao;

import java.sql.*;

import model.Student;
import util.DBConnection;

public class StudentDAOImpl implements StudentDAO {

    @Override
    public void addStudent(Student student) throws Exception {

        Connection con = DBConnection.getConnection();

        String sql = "INSERT INTO students(id,first_name,last_name,type,date_of_joining) VALUES(?,?,?,?,?)";
        PreparedStatement ps = con.prepareStatement(sql);

        ps.setInt(1, student.getId());
        ps.setString(2, student.getFirstName());
        ps.setString(3, student.getLastName());
        ps.setString(4, student.getType());
        ps.setDate(5, student.getDoj());

        ps.executeUpdate();
        con.close();
    }

    @Override
    public void deleteStudent(int id) throws Exception {

        Connection con = DBConnection.getConnection();

        PreparedStatement ps =
                con.prepareStatement("DELETE FROM students WHERE id=?");

        ps.setInt(1, id);
        ps.executeUpdate();

        con.close();
    }

    @Override
    public void viewAll(String orderBy) throws Exception {

        Connection con = DBConnection.getConnection();
        Statement st = con.createStatement();

        ResultSet rs =
                st.executeQuery("SELECT * FROM students ORDER BY " + orderBy);

        while (rs.next()) {
            System.out.println(
                    rs.getInt("id") + " " +
                    rs.getString("first_name") + " " +
                    rs.getString("last_name") + " " +
                    rs.getString("type") + " " +
                    rs.getDate("date_of_joining")
            );
        }

        con.close();
    }
}
