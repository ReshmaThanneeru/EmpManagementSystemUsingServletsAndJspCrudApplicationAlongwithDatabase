package dbrepository;

import model.Address;
import model.Employee;

import java.sql.Connection;
import java.sql.SQLException;
import java.sql.Date;
import java.sql.PreparedStatement;

public class DbConnectionTest {
    public static void main(String[] args) throws SQLException, ClassNotFoundException {
        Connection connection = DbConnectionObject.getConnection();
        //ACID:-
        //Atomicity:-If all transactions should be success or failure.
        //Consistency:-make sure the db state should not be disturb
        //isolation:-make sure one transaction cannot be disturb another transaction4
        //Durability:-make sure commit.

        //Disable the auto commit
        //Atomicity:-If all transactions should be success or failure.
        connection.setAutoCommit(false);

        //Construct the Address object

        //Consistency:-make sure the db state should not be disturb
        Address address = new Address("ChandhaNagar","Nellore","Andhra","678908","India","23/89");
        //Construct the Employee Object
        Employee employee= new Employee("VL-19","Karthik","Value Labs",20000.00D,
                'M',new Date(System.currentTimeMillis()),new Date(System.currentTimeMillis()),address);

        String EMP_INSERT = "INSERT INTO empmanagementsystem.employee ("
                + "emp_id, emp_name, emp_organisation, emp_salary, emp_gender, emp_birth_date, emp_joining_date"
                + ") VALUES (?, ?, ?, ?, ?, ?, ?)";
        PreparedStatement pstmt = connection.prepareStatement(EMP_INSERT);
        pstmt.setString(1, employee.empId());
        pstmt.setString(2, employee.empName());
        pstmt.setString(3, employee.empOrganisation());
        pstmt.setDouble(4, employee.empSalary());
        pstmt.setString(5, String.valueOf(employee.empGender()));
        pstmt.setDate(6, employee.empBirthDate());
        pstmt.setDate(7, employee.empJoiningDate());



        String ADDRESS_INSERT = "INSERT INTO empmanagementsystem.address ("
                + "emp_id, street_name, city, state, pincode, country, door_number"
                + ") VALUES (?, ?, ?, ?, ?, ?, ?)";

        PreparedStatement pstmtAddress = connection.prepareStatement(ADDRESS_INSERT);
        pstmtAddress.setString(1, employee.empId());// foreign key from employee
        pstmtAddress.setString(2, address.streetName());
        pstmtAddress.setString(3, address.city());
        pstmtAddress.setString(4, address.state());
        pstmtAddress.setString(5, address.pincode());
        pstmtAddress.setString(6, address.country());
        pstmtAddress.setString(7, address.doorNumber());

        try{
            //isolation level
    /*
    *
    * Connection.TRANSACTION_NONE
      Connection.TRANSACTION_READ_UNCOMMITTED
      Connection.TRANSACTION_READ_COMMITTED
      Connection.TRANSACTION_REPEATABLE_READ
      Connection.TRANSACTION_SERIALIZABLE*/
            connection.setTransactionIsolation(Connection.TRANSACTION_READ_COMMITTED);
            int empData=pstmt.executeUpdate();
            int add_Data=pstmtAddress.executeUpdate();


            if(empData>0 && add_Data >0){
                System.out.println("insert Success");

            }
            //Durability
            connection.commit();

        }catch (SQLException e){
            connection.rollback();
        }

    }
}

