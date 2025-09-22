    package model;

    import java.sql.Date;

    public record Employee(
            String empId,
            String empName,
            String empOrganisation,
            double empSalary,
            char empGender,
            Date empBirthDate,
            Date empJoiningDate,
            Address empAddress
    ) {}
