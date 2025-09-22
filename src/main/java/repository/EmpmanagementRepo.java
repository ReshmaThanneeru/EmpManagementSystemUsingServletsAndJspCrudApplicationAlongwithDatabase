package repository;


import model.Employee;

import java.util.List;

public interface EmpmanagementRepo {

    public String insertEmpDetails(Employee empObject)throws Exception;

    public boolean checkEmpIdExistsOrNot(Employee empObject)throws Exception;

    public boolean updateEmpDetails(Employee empObject)throws Exception;

    public boolean deleteEmpDetails(Employee empObject)throws Exception;

    public List<Employee> findAllEmpDetails(Employee empObject)throws Exception;

}