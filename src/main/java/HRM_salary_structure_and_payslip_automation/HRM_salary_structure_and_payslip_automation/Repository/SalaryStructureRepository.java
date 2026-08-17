package HRM_salary_structure_and_payslip_automation.HRM_salary_structure_and_payslip_automation.Repository;

import HRM_salary_structure_and_payslip_automation.HRM_salary_structure_and_payslip_automation.Entity.SalaryStructure;
import HRM_salary_structure_and_payslip_automation.HRM_salary_structure_and_payslip_automation.Entity.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface SalaryStructureRepository extends JpaRepository<SalaryStructure,Long> {

    Optional<SalaryStructure> findByUserId(Long employeeId);
    Optional<SalaryStructure> findByDesignationAndEffectiveToIsNull(
            String designation);
    Optional<SalaryStructure> findByDesignationAndEffectiveFromIsNull(String designation);
}
