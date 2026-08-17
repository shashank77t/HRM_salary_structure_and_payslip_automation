package HRM_salary_structure_and_payslip_automation.HRM_salary_structure_and_payslip_automation.Controller;

import HRM_salary_structure_and_payslip_automation.HRM_salary_structure_and_payslip_automation.Entity.LeavePolicy;
import HRM_salary_structure_and_payslip_automation.HRM_salary_structure_and_payslip_automation.Service.LeavePolicyService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/leavePolicy")
public class LeavePolicyController {
    @Autowired
    private LeavePolicyService leavePolicyService;

    @PostMapping("/createLp")
    public ResponseEntity<LeavePolicy> createLeavePolicy(@RequestParam Long userId,
            @RequestBody LeavePolicy leavePolicy) {

        return new ResponseEntity<>(
                leavePolicyService.createLeavePolicy(userId,leavePolicy),
                HttpStatus.CREATED
        );
    }

    // READ - Get all
    @GetMapping("/getLps")
    public ResponseEntity<List<LeavePolicy>> getAllLeavePolicies(Long userId) {

        return ResponseEntity.ok(
                leavePolicyService.getAllLeavePolicies(userId)
        );
    }

    // READ - Get by ID
    @GetMapping("/getLpById/{id}")
    public ResponseEntity<LeavePolicy> getLeavePolicyById(Long userId,
            @PathVariable Long id) {

        return ResponseEntity.ok(
                leavePolicyService.getLeavePolicyById(userId,id)
        );
    }

    // UPDATE
    @PutMapping("/updateLpById/{id}")
    public ResponseEntity<LeavePolicy> updateLeavePolicy(@RequestParam Long userId,
            @PathVariable Long id,
            @RequestBody LeavePolicy leavePolicy) {

        return ResponseEntity.ok(
                leavePolicyService.updateLeavePolicy(userId,id, leavePolicy)
        );
    }

    // DELETE
    @DeleteMapping("/deleteLpByIds/{id}")
    public ResponseEntity<String> deleteLeavePolicy(@RequestParam Long userId,@PathVariable Long id) {

        leavePolicyService.deleteLeavePolicy(userId,id);

        return ResponseEntity.ok("Leave Policy deleted successfully");
    }
}
