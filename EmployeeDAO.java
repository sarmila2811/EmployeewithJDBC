import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Statement;

public class EmployeeDAO {

    Connection con = DBConnection.getConnection();

    // Add Employee
    public void addEmployee(Employee e) {

        try {

            String query =
                    "insert into employee(name,salary,department) values(?,?,?)";

            PreparedStatement ps =
                    con.prepareStatement(query);

            ps.setString(1, e.getName());
            ps.setDouble(2, e.getSalary());
            ps.setString(3, e.getDepartment());

            ps.executeUpdate();

            System.out.println("Employee Added Successfully");

        } catch (Exception ex) {
            System.out.println(ex);
        }
    }

    // Display Employees
    public void displayEmployees() {

        try {

            String query = "select * from employee";

            Statement st = con.createStatement();

            ResultSet rs = st.executeQuery(query);

            System.out.println("\nID\tNAME\tSALARY\tDEPARTMENT");

            while (rs.next()) {

                System.out.println(
                        rs.getInt("id") + "\t"
                                + rs.getString("name") + "\t"
                                + rs.getDouble("salary") + "\t"
                                + rs.getString("department")
                );
            }

        } catch (Exception e) {
            System.out.println(e);
        }
    }

    // Search Employee
    public void searchEmployee(int id) {

        try {

            String query =
                    "select * from employee where id=?";

            PreparedStatement ps =
                    con.prepareStatement(query);

            ps.setInt(1, id);

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {

                System.out.println("\nEmployee Found");

                System.out.println(
                        rs.getInt("id") + " "
                                + rs.getString("name") + " "
                                + rs.getDouble("salary") + " "
                                + rs.getString("department")
                );

            } else {

                System.out.println("Employee Not Found");
            }

        } catch (Exception e) {
            System.out.println(e);
        }
    }

    // Update Employee
    public void updateEmployee(int id,
                               double salary) {

        try {

            String query =
                    "update employee set salary=? where id=?";

            PreparedStatement ps =
                    con.prepareStatement(query);

            ps.setDouble(1, salary);
            ps.setInt(2, id);

            int rows = ps.executeUpdate();

            if (rows > 0) {

                System.out.println("Employee Updated Successfully");

            } else {

                System.out.println("Employee Not Found");
            }

        } catch (Exception e) {
            System.out.println(e);
        }
    }

    // Delete Employee
    public void deleteEmployee(int id) {

        try {

            String query =
                    "delete from employee where id=?";

            PreparedStatement ps =
                    con.prepareStatement(query);

            ps.setInt(1, id);

            int rows = ps.executeUpdate();

            if (rows > 0) {

                System.out.println("Employee Deleted Successfully");

            } else {

                System.out.println("Employee Not Found");
            }

        } catch (Exception e) {
            System.out.println(e);
        }
    }
}