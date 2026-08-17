package HRM_salary_structure_and_payslip_automation.HRM_salary_structure_and_payslip_automation.Service;

import HRM_salary_structure_and_payslip_automation.HRM_salary_structure_and_payslip_automation.Entity.SalaryStructure;
import HRM_salary_structure_and_payslip_automation.HRM_salary_structure_and_payslip_automation.Entity.User;
import HRM_salary_structure_and_payslip_automation.HRM_salary_structure_and_payslip_automation.Enum.Role;
import HRM_salary_structure_and_payslip_automation.HRM_salary_structure_and_payslip_automation.Repository.SalaryStructureRepository;
import HRM_salary_structure_and_payslip_automation.HRM_salary_structure_and_payslip_automation.Repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

@Service
public class SalaryStructureService {
    @Autowired
    private SalaryStructureRepository salaryStructureRepository;
    @Autowired
    private UserRepository userRepository;


    public SalaryStructure createSalaryStructure(
            Long hrId,
            SalaryStructure salaryStructure) {

        // 1. Check HR
        User hr = userRepository.findById(hrId)
                .orElseThrow(() ->
                        new RuntimeException(
                                "HR not found with id: " + hrId));

        // 2. Check HR role
        if (hr.getRole() != Role.HR) {
            throw new RuntimeException(
                    "Only HR can create salary structure");
        }

        // 3. Check designation
        Optional<SalaryStructure> existing =
                salaryStructureRepository
                        .findByDesignationAndEffectiveToIsNull(
                                salaryStructure.getDesignation());

        if (existing.isPresent()) {
            throw new RuntimeException(
                    "Active salary structure already exists for designation: "
                            + salaryStructure.getDesignation());
        }

        // 4. Create salary structure
        return salaryStructureRepository.save(salaryStructure);
    }

        public SalaryStructure getCurrentSalaryStructure(
                String designation) {

            return salaryStructureRepository
                    .findByDesignationAndEffectiveToIsNull(
                            designation)
                    .orElseThrow(() ->
                            new RuntimeException(
                                    "Active salary structure not found for designation: "
                                            + designation));
        }


        // =========================================================
        // GET SALARY HISTORY OF DESIGNATION
        // =========================================================




        // =========================================================
        // GET ALL SALARY STRUCTURES
        // =========================================================

        public List<SalaryStructure>
        getAllSalaryStructures() {

            return salaryStructureRepository.findAll();
        }


        // =========================================================
        // UPDATE
        //
        // Don't overwrite old salary.
        // Close old structure and create new structure.
        // =========================================================

        public SalaryStructure updateSalaryStructure(
                Long hrId,
                Long salaryStructureId,
                SalaryStructure newSalaryStructure) {

            // 1. Check HR
            User hr = userRepository.findById(hrId)
                    .orElseThrow(() ->
                            new RuntimeException(
                                    "HR not found with id: " + hrId));


            // 2. Check role
            if (hr.getRole() != Role.HR) {
                throw new RuntimeException(
                        "Only HR can update salary structure");
            }


            // 3. Find existing structure
            SalaryStructure existing =
                    salaryStructureRepository.findById(
                                    salaryStructureId)
                            .orElseThrow(() ->
                                    new RuntimeException(
                                            "Salary structure not found"));


            // 4. Make sure it is active
            if (existing.getEffectiveTo() != null) {
                throw new RuntimeException(
                        "Cannot update an old salary structure");
            }


            // 5. New effective date
            LocalDate newEffectiveFrom =
                    newSalaryStructure.getEffectiveFrom();

            if (newEffectiveFrom == null) {
                throw new RuntimeException(
                        "Effective from date is required");
            }


            // 6. Close old structure
            existing.setEffectiveTo(
                    newEffectiveFrom.minusDays(1));

            salaryStructureRepository.save(existing);


            // 7. Create NEW structure
            newSalaryStructure.setId(null);

            newSalaryStructure.setEffectiveTo(null);

            return salaryStructureRepository
                    .save(newSalaryStructure);
        }


        // =========================================================
        // DELETE / DEACTIVATE
        // =========================================================

        public void deleteSalaryStructure(
                Long hrId,
                Long salaryStructureId) {

            // 1. Check HR
            User hr = userRepository.findById(hrId)
                    .orElseThrow(() ->
                            new RuntimeException(
                                    "HR not found with id: " + hrId));


            // 2. Check role
            if (hr.getRole() != Role.HR) {
                throw new RuntimeException(
                        "Only HR can delete salary structure");
            }


            // 3. Find structure
            SalaryStructure existing =
                    salaryStructureRepository.findById(
                                    salaryStructureId)
                            .orElseThrow(() ->
                                    new RuntimeException(
                                            "Salary structure not found"));


            // 4. Don't physically delete history
            existing.setEffectiveTo(LocalDate.now());

            salaryStructureRepository.save(existing);
        }

    public SalaryStructure assignSalaryStructure(
            Long hrId,
            Long employeeId) {

        // 1. Check HR
        User hr = userRepository.findById(hrId)
                .orElseThrow(() ->
                        new RuntimeException(
                                "HR not found with id: " + hrId));

        // 2. Check HR role
        if (hr.getRole() != Role.HR) {
            throw new RuntimeException(
                    "Only HR can assign salary structure");
        }

        // 3. Check employee
        User employee = userRepository.findById(employeeId)
                .orElseThrow(() ->
                        new RuntimeException(
                                "Employee not found with id: " + employeeId));

        // 4. Check employee role
        if (employee.getRole() != Role.EMPLOYEE) {
            throw new RuntimeException(
                    "Salary structure can only be assigned to an employee");
        }

        // 5. Get employee designation
        String designation = employee.getDesignation();

        if (designation == null || designation.trim().isEmpty()) {
            throw new RuntimeException(
                    "Employee designation is not available");
        }

        // 6. Find active salary structure
        SalaryStructure salaryStructure =
                salaryStructureRepository
                        .findByDesignationAndEffectiveToIsNull(
                                designation)
                        .orElseThrow(() ->
                                new RuntimeException(
                                        "Active salary structure not found for designation: "
                                                + designation));

        // 7. Assign salary structure to employee
        employee.getSalaryStructureList().add(salaryStructure);
        employee.getSalaryStructureList().add(salaryStructure);
        salaryStructure.setUser(employee);
        // 8. Save employee
        userRepository.save(employee);

        return salaryStructure;
    }




}
