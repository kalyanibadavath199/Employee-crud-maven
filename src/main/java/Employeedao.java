import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class Employeedao {

    private static final String URL = "jdbc:mysql://localhost:3306/college_db";
    private static final String USERNAME = "root";
    private static final String PASSWORD = "root";

    // Get database connection
    private Connection getConnection() throws Exception {
        Class.forName("com.mysql.cj.jdbc.Driver"); // Updated driver
        return DriverManager.getConnection(URL, USERNAME, PASSWORD);
    }

    // SAVE EMPLOYEE
    public int save(Employee e) {
        String sql = "insert into employee(name,email,salary) values(?,?,?)";

        try (Connection con = getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, e.getName());
            ps.setString(2, e.getEmail());
            ps.setDouble(3, e.getSalary());

            return ps.executeUpdate(); // returns 1 if success

        } catch (Exception ex) {
            ex.printStackTrace();
            return 0;
        }
    }

    // UPDATE EMPLOYEE SALARY
    public boolean update(Employee e) {
        String sql = "update employee set salary=? where id=?";

        try (Connection con = getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setDouble(1, e.getSalary());
            ps.setInt(2, e.getId());

            return ps.executeUpdate() > 0;

        } catch (Exception ex) {
            ex.printStackTrace();
            return false;
        }
    }

    // DELETE EMPLOYEE
    public boolean delete(int id) {
        String sql = "delete from employee where id=?";

        try (Connection con = getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, id);
            return ps.executeUpdate() > 0;

        } catch (Exception ex) {
            ex.printStackTrace();
            return false;
        }
    }

    // FIND EMPLOYEE BY ID
    public Employee findById(int id) {
        String sql = "select * from employee where id=?";

        try (Connection con = getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, id);
            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                return new Employee(
                        rs.getInt("id"),
                        rs.getString("name"),
                        rs.getString("email"),
                        rs.getDouble("salary")
                );
            }

        } catch (Exception ex) {
            ex.printStackTrace();
        }
        return null;
    }

    // FIND ALL EMPLOYEES
    public List<Employee> findAll() {
        List<Employee> empList = new ArrayList<>();
        String sql = "select * from employee";

        try (Connection con = getConnection();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                Employee e = new Employee(
                        rs.getInt("id"),
                        rs.getString("name"),
                        rs.getString("email"),
                        rs.getDouble("salary")
                );
                empList.add(e);
            }

        } catch (Exception ex) {
            ex.printStackTrace();
        }
        return empList;
    }
}
