package HRM_salary_structure_and_payslip_automation.HRM_salary_structure_and_payslip_automation.Controller;

import HRM_salary_structure_and_payslip_automation.HRM_salary_structure_and_payslip_automation.Entity.SalaryStructure;
import HRM_salary_structure_and_payslip_automation.HRM_salary_structure_and_payslip_automation.Service.SalaryStructureService;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/salary-structures")
public class SalaryStructureController {

    @Autowired
    private SalaryStructureService salaryStructureService;


    // =========================================================
    // CREATE
    // POST /api/salary-structures/{hrId}
    // =========================================================

    @PostMapping("/{hrId}")
    public ResponseEntity<SalaryStructure> createSalaryStructure(
            @PathVariable Long hrId,
            @RequestBody SalaryStructure salaryStructure) {

        SalaryStructure result =
                salaryStructureService.createSalaryStructure(
                        hrId,
                        salaryStructure);

        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(result);
    }


    // =========================================================
    // GET CURRENT SALARY STRUCTURE BY DESIGNATION
    //
    // GET /api/salary-structures/designation/Software Engineer
    // =========================================================

    @GetMapping("/designation/{designation}")
    public ResponseEntity<SalaryStructure>
    getCurrentSalaryStructure(
            @PathVariable String designation) {

        SalaryStructure salaryStructure =
                salaryStructureService
                        .getCurrentSalaryStructure(designation);

        return ResponseEntity.ok(salaryStructure);
    }


    // =========================================================
    // GET SALARY HISTORY BY DESIGNATION
    //
    // GET /api/salary-structures/designation/Software Engineer/history
    // =========================================================




    // =========================================================
    // GET ALL SALARY STRUCTURES
    //
    // GET /api/salary-structures
    // =========================================================

    @GetMapping("/getAllSalaryStrucutres")
    public ResponseEntity<List<SalaryStructure>>
    getAllSalaryStructures() {

        List<SalaryStructure> salaryStructures =
                salaryStructureService
                        .getAllSalaryStructures();

        return ResponseEntity.ok(salaryStructures);
    }


    // =========================================================
    // UPDATE
    //
    // PUT /api/salary-structures/{hrId}/{salaryStructureId}
    // =========================================================

    @PutMapping("/{hrId}/{salaryStructureId}")
    public ResponseEntity<SalaryStructure>
    updateSalaryStructure(
            @PathVariable Long hrId,
            @PathVariable Long salaryStructureId,
            @RequestBody SalaryStructure newSalaryStructure) {

        SalaryStructure result =
                salaryStructureService
                        .updateSalaryStructure(
                                hrId,
                                salaryStructureId,
                                newSalaryStructure);

        return ResponseEntity.ok(result);
    }


    // =========================================================
    // DELETE / DEACTIVATE
    //
    // DELETE /api/salary-structures/{hrId}/{salaryStructureId}
    // =========================================================

    @DeleteMapping("/{hrId}/{salaryStructureId}")
    public ResponseEntity<String>
    deleteSalaryStructure(
            @PathVariable Long hrId,
            @PathVariable Long salaryStructureId) {

        salaryStructureService
                .deleteSalaryStructure(
                        hrId,
                        salaryStructureId);

        return ResponseEntity.ok(
                "Salary structure deactivated successfully");
    }
    @PostMapping("/assignSalaryS/{hrId}/{employeeId}")
    public ResponseEntity<SalaryStructure> assignSalaryStructure(
            @PathVariable Long hrId,
            @PathVariable Long employeeId) {

        SalaryStructure result =
                salaryStructureService.assignSalaryStructure(
                        hrId,
                        employeeId);

        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(result);
    }

    // =========================================================
    // EMPLOYEE VIEW
    //
    // GET /api/salary-structures/employee/{employeeId}
    // =========================================================


}