package HRM_salary_structure_and_payslip_automation.HRM_salary_structure_and_payslip_automation.Controller;

import HRM_salary_structure_and_payslip_automation.HRM_salary_structure_and_payslip_automation.Entity.Payroll;
import HRM_salary_structure_and_payslip_automation.HRM_salary_structure_and_payslip_automation.Service.PayrollService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/payroll")
public class PayrollController {

    @Autowired
    private PayrollService payrollService;

    // =========================================================
    // CREATE PAYROLL
    // =========================================================
    @PostMapping("/create")
    public ResponseEntity<?> createPayroll(
            @RequestParam Long hrId,
            @RequestParam Long employeeId,
            @RequestParam Integer month,
            @RequestParam Integer year) {

        try {
            Payroll payroll = payrollService
                    .createPayroll(hrId, employeeId, month, year);
            return ResponseEntity.status(HttpStatus.CREATED).body(payroll);
        } catch (RuntimeException e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }
}
