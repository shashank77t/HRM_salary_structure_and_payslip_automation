package HRM_salary_structure_and_payslip_automation.HRM_salary_structure_and_payslip_automation.Entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import HRM_salary_structure_and_payslip_automation.HRM_salary_structure_and_payslip_automation.Enum.TypeOfLeave;
@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
public class LeaveBalance {
     @Id
     @GeneratedValue(strategy = GenerationType.IDENTITY)
     private Long id;
     @ManyToOne
     private User user;
     @Enumerated(EnumType.STRING)
     private TypeOfLeave typeOfLeave;
     private Integer allocated;
     private Integer used;
     private Integer remaining;

}
