import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Empapp {

    private static final String URL = "jdbc:mysql://localhost:3306/college_db";
    private static final String USER = "root";
    private static final String PASS = "root";

    // ✅ Get Connection
    private Connection getConnection() throws Exception {
        Class.forName("com.mysql.cj.jdbc.Driver");
        return DriverManager.getConnection(URL, USER, PASS);
    }

    // ✅ INSERT EMPLOYEE
    public int save(Employee e) {
        int status = 0;
        try (Connection con = getConnection()) {

            String sql = "INSERT INTO employee(name, email, salary) VALUES(?,?,?)";
            PreparedStatement ps = con.prepareStatement(sql);

            ps.setString(1, e.getName());
            ps.setString(2, e.getEmail());
            ps.setDouble(3, e.getSalary());

            status = ps.executeUpdate();

        } catch (Exception ex) {
            ex.printStackTrace();
        }
        return status;
    }

    // ✅ UPDATE SALARY
    public int updateSalary(int id, double salary) {
        int status = 0;

        try (Connection con = getConnection()) {

            String sql = "UPDATE employee SET salary=? WHERE id=?";
            PreparedStatement ps = con.prepareStatement(sql);

            ps.setDouble(1, salary);
            ps.setInt(2, id);

            status = ps.executeUpdate();

        } catch (Exception e) {
            e.printStackTrace();
        }
        return status;
    }

    // ✅ FIND BY ID
    public Employee findById(int id) {
        Employee emp = null;

        try (Connection con = getConnection()) {

            String sql = "SELECT * FROM employee WHERE id=?";
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setInt(1, id);

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                emp = new Employee(
                        rs.getInt("id"),
                        rs.getString("name"),
                        rs.getString("email"),
                        rs.getDouble("salary")
                );
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
        return emp;
    }

    // ✅ FIND ALL
    public List<Employee> findAll() {
        List<Employee> list = new ArrayList<>();

        try (Connection con = getConnection()) {

            String sql = "SELECT * FROM employee";
            PreparedStatement ps = con.prepareStatement(sql);

            ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                Employee e = new Employee(
                        rs.getInt("id"),
                        rs.getString("name"),
                        rs.getString("email"),
                        rs.getDouble("salary")
                );
                list.add(e);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
        return list;
    }

    // ✅ DELETE EMPLOYEE
    public int delete(int id) {
        int status = 0;

        try (Connection con = getConnection()) {

            String sql = "DELETE FROM employee WHERE id=?";
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setInt(1, id);

            status = ps.executeUpdate();

        } catch (Exception e) {
            e.printStackTrace();
        }
        return status;
    }

    // ✅ ✅ ✅ MAIN METHOD ADDED HERE ✅ ✅ ✅
    public static void main(String[] args) {

        Empapp dao = new Empapp();
        Scanner sc = new Scanner(System.in);

        while (true) {

            System.out.println("\n1.Insert  2.Update Salary  3.Find By Id  4.Find All  5.Delete  6.Exit");
            System.out.print("Enter choice: ");
            int ch = sc.nextInt();

            switch (ch) {

                case 1:
                    System.out.print("Enter Name: ");
                    sc.nextLine();
                    String name = sc.nextLine();

                    System.out.print("Enter Email: ");
                    String email = sc.nextLine();

                    System.out.print("Enter Salary: ");
                    double salary = sc.nextDouble();

                    Employee e = new Employee(0, name, email, salary);
                    int r1 = dao.save(e);

                    if (r1 == 1)
                        System.out.println("Record Inserted");
                    else
                        System.out.println("Insert Failed");
                    break;

                case 2:
                    System.out.print("Enter ID: ");
                    int uid = sc.nextInt();

                    System.out.print("Enter New Salary: ");
                    double ns = sc.nextDouble();

                    int r2 = dao.updateSalary(uid, ns);
                    System.out.println(r2 == 1 ? "Updated" : "Update Failed");
                    break;

                case 3:
                    System.out.print("Enter ID: ");
                    int fid = sc.nextInt();

                    Employee emp = dao.findById(fid);
                    System.out.println(emp != null ? emp : "Not Found");
                    break;

                case 4:
                    List<Employee> list = dao.findAll();
                    for (Employee emp1 : list)
                        System.out.println(emp1);
                    break;

                case 5:
                    System.out.print("Enter ID to Delete: ");
                    int did = sc.nextInt();

                    int r5 = dao.delete(did);
                    System.out.println(r5 == 1 ? "Deleted" : "Delete Failed");
                    break;

                case 6:
                    System.out.println("Exit...");
                    sc.close();
                    System.exit(0);

                default:
                    System.out.println("Invalid Choice");
            }
        }
    }
}
