package repositoryImpl;

import dbrepository.DbConnectionObject;
import model.Address;
import model.Employee;
import repository.EmpmanagementRepo;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.List;

public class EmpManagementRepImpl implements EmpmanagementRepo {

    @Override
    public String insertEmpDetails(Employee empObject) throws Exception {
        Connection connection = null;
        PreparedStatement pstmt = null;
        PreparedStatement pstmtAddress = null;

        try {
            connection = DbConnectionObject.getConnection();
            connection.setAutoCommit(false); // Atomicity
            connection.setTransactionIsolation(Connection.TRANSACTION_READ_COMMITTED); // Isolation

            // ✅ Fixed column names to match DB (emp_birthdate, emp_joiningdate)
            String EMP_INSERT = "INSERT INTO empmanagementsystem.employee ("
                    + "emp_id, emp_name, emp_organisation, emp_salary, emp_gender, emp_birth_date, emp_joining_date"
                    + ") VALUES (?, ?, ?, ?, ?, ?, ?)";
            pstmt = connection.prepareStatement(EMP_INSERT);
            pstmt.setString(1, empObject.empId());
            pstmt.setString(2, empObject.empName());
            pstmt.setString(3, empObject.empOrganisation());
            pstmt.setDouble(4, empObject.empSalary());
            pstmt.setString(5, String.valueOf(empObject.empGender()));
            pstmt.setDate(6, empObject.empBirthDate());
            pstmt.setDate(7, empObject.empJoiningDate());

            // ✅ Insert into address (FK emp_id)
            Address address = empObject.empAddress();
            String ADDRESS_INSERT = "INSERT INTO empmanagementsystem.address ("
                    + "emp_id, street_name, city, state, pincode, country, door_number"
                    + ") VALUES (?, ?, ?, ?, ?, ?, ?)";
            pstmtAddress = connection.prepareStatement(ADDRESS_INSERT);
            pstmtAddress.setString(1, empObject.empId());
            pstmtAddress.setString(2, address.streetName());
            pstmtAddress.setString(3, address.city());
            pstmtAddress.setString(4, address.state());
            pstmtAddress.setString(5, address.pincode());
            pstmtAddress.setString(6, address.country());
            pstmtAddress.setString(7, address.doorNumber());

            int empData = pstmt.executeUpdate();
            int addData = pstmtAddress.executeUpdate();

            if (empData > 0 && addData > 0) {
                System.out.println("Insert Success");
            }

            connection.commit(); // Durability
            return "Employee Details added successfully: " + empObject.empId();

        } catch (SQLException e) {
            if (connection != null) {
                connection.rollback(); // Rollback on error
            }
            throw new Exception("Error inserting employee", e);
        } finally {
            if (pstmtAddress != null) pstmtAddress.close();
            if (pstmt != null) pstmt.close();
            if (connection != null && !connection.isClosed()) connection.close(); // Ensure closed
        }
    }

    @Override
    public boolean checkEmpIdExistsOrNot(Employee empObject) throws Exception {
        Connection connection = null;
        PreparedStatement ps = null;
        ResultSet rs = null;

        try {
            connection = DbConnectionObject.getConnection();
            String sql = "SELECT e.emp_id FROM empmanagementsystem.employee e " +
                    "INNER JOIN empmanagementsystem.address a ON e.emp_id = a.emp_id " +
                    "WHERE e.emp_id = ?";
            ps = connection.prepareStatement(sql);
            ps.setString(1, empObject.empId());
            rs = ps.executeQuery();

            return rs.next();

        } finally {
            if (rs != null) rs.close();
            if (ps != null) ps.close();
            if (connection != null && !connection.isClosed()) connection.close(); // Clean up
        }
    }

    @Override
    public boolean updateEmpDetails(Employee empObject) throws Exception {
        return false;
    }

    @Override
    public boolean deleteEmpDetails(Employee empObject) throws Exception {
        return false;
    }

    @Override
    public List<Employee> findAllEmpDetails(Employee empObject) throws Exception {
        return List.of();
    }
}
