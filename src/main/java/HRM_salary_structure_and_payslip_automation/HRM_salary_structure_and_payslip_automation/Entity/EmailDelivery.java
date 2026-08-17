package HRM_salary_structure_and_payslip_automation.HRM_salary_structure_and_payslip_automation.Entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import HRM_salary_structure_and_payslip_automation.HRM_salary_structure_and_payslip_automation.Enum.EmailStatus;
import java.time.LocalDateTime;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
public class EmailDelivery {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    private User user;
    @ManyToOne
    private Payslip payslip;
    private String email;
    @Enumerated(EnumType.STRING)
    private EmailStatus status;
    private LocalDateTime sentAt;
    private String errorMessage;

}
