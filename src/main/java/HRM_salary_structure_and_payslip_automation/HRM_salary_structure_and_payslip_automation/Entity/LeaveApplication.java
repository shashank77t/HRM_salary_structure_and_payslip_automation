package HRM_salary_structure_and_payslip_automation.HRM_salary_structure_and_payslip_automation.Entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import HRM_salary_structure_and_payslip_automation.HRM_salary_structure_and_payslip_automation.Enum.TypeOfLeave;
import HRM_salary_structure_and_payslip_automation.HRM_salary_structure_and_payslip_automation.Enum.LeaveStatus;
import java.time.LocalDate;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
public class LeaveApplication {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @ManyToOne
    private User user;
    @Enumerated(EnumType.STRING)
     private TypeOfLeave typeOfLeave;
    private LocalDate startDate;
    private LocalDate endDate;
    private Integer numberOfDays;
    private String reason;
    @Enumerated(EnumType.STRING)
    private LeaveStatus status;
}
