package HRM_salary_structure_and_payslip_automation.HRM_salary_structure_and_payslip_automation.Service;

import HRM_salary_structure_and_payslip_automation.HRM_salary_structure_and_payslip_automation.Entity.Payroll;
import HRM_salary_structure_and_payslip_automation.HRM_salary_structure_and_payslip_automation.Entity.SalaryStructure;
import HRM_salary_structure_and_payslip_automation.HRM_salary_structure_and_payslip_automation.Entity.User;
import HRM_salary_structure_and_payslip_automation.HRM_salary_structure_and_payslip_automation.Enum.Role;
import HRM_salary_structure_and_payslip_automation.HRM_salary_structure_and_payslip_automation.Repository.PayrollRepository;
import HRM_salary_structure_and_payslip_automation.HRM_salary_structure_and_payslip_automation.Repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.temporal.TemporalAdjusters;

@Service
public class PayrollService {
    @Autowired
    private PayrollRepository payrollRepository;
    @Autowired
    private UserRepository userRepository;

    public Payroll createPayroll(
            Long hrId,
            Long employeeId,
            Integer month,
            Integer year) {

        // 1. Check HR
        User hr = userRepository.findById(hrId)
                .orElseThrow(() ->
                        new RuntimeException(
                                "HR not found with id: " + hrId));

        if (hr.getRole() != Role.HR) {
            throw new RuntimeException(
                    "Only HR can create payroll");
        }

        // 2. Check employee
        User employee = userRepository.findById(employeeId)
                .orElseThrow(() ->
                        new RuntimeException(
                                "Employee not found with id: " + employeeId));

        if (employee.getRole() != Role.EMPLOYEE) {
            throw new RuntimeException(
                    "Invalid employee");
        }

        // 3. Get employee salary structure
        SalaryStructure salaryStructure;
        if(employee.getSalaryStructureList().size()==1)
             salaryStructure =employee.getSalaryStructureList().get(0);

           salaryStructure =
                 employee.getSalaryStructureList().get(employee.getSalaryStructureList().size()-1);

        if (salaryStructure == null) {
            throw new RuntimeException(
                    "Salary structure is not assigned to employee");
        }

        // 4. Check duplicate payroll
        if (payrollRepository
                .findByEmployeeIdAndMonthAndYear(
                        employeeId,
                        month,
                        year)
                .isPresent()) {

            throw new RuntimeException(
                    "Payroll already exists for this month");
        }

        // 5. Create payroll
        Payroll payroll = new Payroll();

        payroll.setEmployee(employee);
        payroll.setMonth(BigDecimal.valueOf(month));
        payroll.setYear(year);

        // 6. Copy salary structure
        payroll.setBasicSalary(
                salaryStructure.getBasicSalary());






        // 9. Total deductions
        BigDecimal totalDeductions =
                salaryStructure.getPf()
                        .add(salaryStructure.getEsi())
                        .add(salaryStructure.getProfessionalTax());

      payroll.setDeductions(totalDeductions);

        // 10. Net salary
        BigDecimal netSalary =
                salaryStructure.getGrossSalary()
                        .subtract(totalDeductions);

        payroll.setNetSalary(netSalary);

        payroll.setPaymentDate(LocalDate.now().with(TemporalAdjusters.lastDayOfMonth()));

        // 12. Save payroll
        return payrollRepository.save(payroll);
    }
}
