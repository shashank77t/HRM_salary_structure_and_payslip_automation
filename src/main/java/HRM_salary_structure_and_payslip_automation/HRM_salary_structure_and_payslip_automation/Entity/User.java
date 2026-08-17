package HRM_salary_structure_and_payslip_automation.HRM_salary_structure_and_payslip_automation.Entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import HRM_salary_structure_and_payslip_automation.HRM_salary_structure_and_payslip_automation.Enum.Role;

import java.util.List;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
public class User {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @Column(unique = true, nullable = false)
    private String employeeId;
    private String name;
    @Column(unique = true, nullable = false)
    private String email;
    private String password;
    private String department;
    private String designation;
    @Enumerated(EnumType.STRING)
    private Role role;
    @OneToMany(cascade = CascadeType.ALL)
    private List<LeaveBalance> leaveBalances;
    @OneToMany(cascade =  CascadeType.ALL)
    private List<SalaryHistory> salaryHistories;
    @OneToMany(cascade = CascadeType.ALL)
    private List<SalaryStructure>salaryStructureList;

    @OneToMany(cascade = CascadeType.ALL)
    private List<Payslip>payslipList;
    @OneToMany(cascade = CascadeType.ALL)
    private List<Payroll>payrollList;
}
