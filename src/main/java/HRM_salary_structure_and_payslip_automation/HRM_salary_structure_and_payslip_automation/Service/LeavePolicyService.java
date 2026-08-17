package HRM_salary_structure_and_payslip_automation.HRM_salary_structure_and_payslip_automation.Service;

import HRM_salary_structure_and_payslip_automation.HRM_salary_structure_and_payslip_automation.Entity.LeavePolicy;
import HRM_salary_structure_and_payslip_automation.HRM_salary_structure_and_payslip_automation.Enum.Role;
import HRM_salary_structure_and_payslip_automation.HRM_salary_structure_and_payslip_automation.Repository.LeavePolicyRepository;

import HRM_salary_structure_and_payslip_automation.HRM_salary_structure_and_payslip_automation.Repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import HRM_salary_structure_and_payslip_automation.HRM_salary_structure_and_payslip_automation.Entity.User;

@Service
public class LeavePolicyService {
    @Autowired
    private LeavePolicyRepository leavePolicyRepository;
    @Autowired
    private UserRepository userRepository;

    public LeavePolicy createLeavePolicy(Long userId,LeavePolicy leavePolicy) {

        User user=userRepository.findById(userId).orElse(null);
        if(user==null){
            throw new RuntimeException("User not found");
        }
        if(user.getRole()!= Role.HR){
            throw new RuntimeException("User is not a HR role");
        }
        return leavePolicyRepository.save(leavePolicy);
    }

    // READ - Get all
    public List<LeavePolicy> getAllLeavePolicies(Long userId) {
        User user=userRepository.findById(userId).orElse(null);
        if(user==null){
            throw new RuntimeException("User not found");
        }
        if(user.getRole()!= Role.HR){
            throw new RuntimeException("User is not a HR role");
        }
        return leavePolicyRepository.findAll();
    }

    // READ - Get by ID
    public LeavePolicy getLeavePolicyById(Long userId,Long id) {
        User user=userRepository.findById(userId).orElse(null);
        if(user==null){
            throw new RuntimeException("User not found");
        }
        if(user.getRole()!= Role.HR){
            throw new RuntimeException("User is not a HR role");
        }
        return leavePolicyRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Leave Policy not found with id: " + id));
    }

    // UPDATE
    public LeavePolicy updateLeavePolicy(Long userId,Long id, LeavePolicy updatedLeavePolicy) {

        User user=userRepository.findById(userId).orElse(null);
        if(user==null){
            throw new RuntimeException("User not found");
        }
        if(user.getRole()!= Role.HR){
            throw new RuntimeException("User is not a HR role");
        }

        LeavePolicy existingLeavePolicy = leavePolicyRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Leave Policy not found with id: " + id));

        existingLeavePolicy.setTypeOfLeave(updatedLeavePolicy.getTypeOfLeave());
        existingLeavePolicy.setAnnualAllocation(updatedLeavePolicy.getAnnualAllocation());

        return leavePolicyRepository.save(existingLeavePolicy);
    }

    // DELETE
    public void deleteLeavePolicy(Long userId,Long id) {

        User user=userRepository.findById(userId).orElse(null);
        if(user==null){
            throw new RuntimeException("User not found");
        }
        if(user.getRole()!= Role.HR){
            throw new RuntimeException("User is not a HR role");
        }

        LeavePolicy existingLeavePolicy = leavePolicyRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Leave Policy not found with id: " + id));

        leavePolicyRepository.delete(existingLeavePolicy);
    }
}
