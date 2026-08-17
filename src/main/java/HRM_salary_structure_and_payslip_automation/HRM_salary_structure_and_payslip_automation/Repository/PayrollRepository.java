package HRM_salary_structure_and_payslip_automation.HRM_salary_structure_and_payslip_automation.Repository;

import HRM_salary_structure_and_payslip_automation.HRM_salary_structure_and_payslip_automation.Entity.Payroll;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface PayrollRepository extends JpaRepository<Payroll,Long> {




        Optional<Payroll> findByEmployeeIdAndMonthAndYear(Long employeeId, int month, int year);

}
