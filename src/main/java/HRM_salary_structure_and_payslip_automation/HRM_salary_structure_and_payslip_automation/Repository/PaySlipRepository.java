package HRM_salary_structure_and_payslip_automation.HRM_salary_structure_and_payslip_automation.Repository;

import HRM_salary_structure_and_payslip_automation.HRM_salary_structure_and_payslip_automation.Entity.Payslip;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface PaySlipRepository extends JpaRepository<Payslip,Long> {


}
