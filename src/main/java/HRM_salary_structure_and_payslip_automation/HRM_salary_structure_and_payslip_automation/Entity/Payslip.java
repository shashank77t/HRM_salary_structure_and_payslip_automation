package HRM_salary_structure_and_payslip_automation.HRM_salary_structure_and_payslip_automation.Entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;
import HRM_salary_structure_and_payslip_automation.HRM_salary_structure_and_payslip_automation.Enum.PayrollStatus;
@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Payslip {


    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @ManyToOne
    private User user;
    private Integer month;

    private Integer year;
    private LocalDateTime processedDate;
    @Enumerated(EnumType.STRING)
    private PayrollStatus status;
    private Integer totalEmployees;
    private Integer processedEmployees;
}
