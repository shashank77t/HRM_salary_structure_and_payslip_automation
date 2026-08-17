package HRM_salary_structure_and_payslip_automation.HRM_salary_structure_and_payslip_automation.Controller;

import HRM_salary_structure_and_payslip_automation.HRM_salary_structure_and_payslip_automation.Entity.Payroll;
import HRM_salary_structure_and_payslip_automation.HRM_salary_structure_and_payslip_automation.Repository.PayrollRepository;
import HRM_salary_structure_and_payslip_automation.HRM_salary_structure_and_payslip_automation.Service.PaySlipService;
import com.itextpdf.io.source.ByteArrayOutputStream;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.*;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.time.LocalDate;
import java.util.Optional;

@RestController
@RequestMapping("/api/payslip")
public class PayslipController {

    @Autowired
    private PayrollRepository payrollRepository;

    @Autowired
    private PaySlipService payslipService;

    @GetMapping("/generate")
    public ResponseEntity<?> generatePayslip(@RequestParam Long employeeId) {

        LocalDate now = LocalDate.now();
        int month = now.getMonthValue();
        int year = now.getYear();

        Optional<Payroll> payrollOpt = payrollRepository
                .findByEmployeeIdAndMonthAndYear(employeeId, month, year);

        if (payrollOpt.isEmpty()) {
            return ResponseEntity
                    .status(HttpStatus.NOT_FOUND)
                    .body("No payroll found for employee " + employeeId + " for " + month + "/" + year);
        }

        try {
            ByteArrayOutputStream pdfStream = payslipService.generatePayslip(payrollOpt.get());

            HttpHeaders headers = new HttpHeaders();
            headers.setContentType(MediaType.APPLICATION_PDF);
            headers.setContentDisposition(
                    ContentDisposition.inline()
                            .filename("payslip_" + employeeId + "_" + month + "_" + year + ".pdf")
                            .build()
            );

            return ResponseEntity.ok()
                    .headers(headers)
                    .body(pdfStream.toByteArray());

        } catch (Exception e) {
            return ResponseEntity
                    .status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body("Failed to generate payslip: " + e.getMessage());
        }
    }


}
