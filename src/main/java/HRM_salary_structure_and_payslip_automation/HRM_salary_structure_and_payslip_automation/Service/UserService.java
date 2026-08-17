package HRM_salary_structure_and_payslip_automation.HRM_salary_structure_and_payslip_automation.Service;

import HRM_salary_structure_and_payslip_automation.HRM_salary_structure_and_payslip_automation.Entity.LeaveBalance;
import HRM_salary_structure_and_payslip_automation.HRM_salary_structure_and_payslip_automation.Entity.LeavePolicy;
import HRM_salary_structure_and_payslip_automation.HRM_salary_structure_and_payslip_automation.Entity.User;
import HRM_salary_structure_and_payslip_automation.HRM_salary_structure_and_payslip_automation.Enum.TypeOfLeave;
import HRM_salary_structure_and_payslip_automation.HRM_salary_structure_and_payslip_automation.Repository.LeavePolicyRepository;
import HRM_salary_structure_and_payslip_automation.HRM_salary_structure_and_payslip_automation.Repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class UserService {
    @Autowired
    private UserRepository userRepository;
    @Autowired
    private LeavePolicyRepository leavePolicyRepository;
    public User createEmployee(User user) {

        if (userRepository.existsByEmail(user.getEmail())) {
            throw new RuntimeException("Email already exists");
        }

        if (userRepository.existsByEmployeeId(user.getEmployeeId())) {
            throw new RuntimeException("Employee ID already exists");
        }
        List<LeavePolicy>leavePolicyList = leavePolicyRepository.findAll();
        if(!leavePolicyList.isEmpty()){

                List<LeaveBalance>list=new ArrayList<>();
                for(int i=0;i<3;i++){
                    LeaveBalance leaveBalance=new LeaveBalance();
                    leaveBalance.setUser(user);
                    if(i==0) {
                        leaveBalance.setTypeOfLeave(TypeOfLeave.CASUAL_LEAVE);

                    }
                    else if(i==1) {
                        leaveBalance.setTypeOfLeave(TypeOfLeave.SICK_LEAVE);

                    }
                    else{
                        leaveBalance.setTypeOfLeave(TypeOfLeave.EARNED_LEAVE);
                        leaveBalance.setRemaining(15);
                        leaveBalance.setAllocated(15);
                    }
                    if(i==0||i==1){
                        leaveBalance.setRemaining(12);
                        leaveBalance.setAllocated(12);
                    }
                    leaveBalance.setUsed(0);
                     user.getLeaveBalances().add(leaveBalance);
                     leaveBalance.setUser(user);
                }

            }

        return userRepository.save(user);
    }

    // GET ALL
    public List<User> getAllEmployees() {
        return userRepository.findAll();
    }

    // GET BY ID
    public User getEmployeeById(Long id) {

        return userRepository.findById(id)
                .orElseThrow(() ->
                        new RuntimeException("Employee not found with id: " + id));
    }

    // UPDATE
    public User updateEmployee(Long id, User updatedEmployee) {

        User existingEmployee = userRepository.findById(id)
                .orElseThrow(() ->
                        new RuntimeException("Employee not found with id: " + id));

        existingEmployee.setName(updatedEmployee.getName());
        existingEmployee.setEmail(updatedEmployee.getEmail());
        existingEmployee.setDepartment(updatedEmployee.getDepartment());
        existingEmployee.setDesignation(updatedEmployee.getDesignation());
        existingEmployee.setRole(updatedEmployee.getRole());

        return userRepository.save(existingEmployee);
    }

    // DELETE
    public void deleteEmployee(Long id) {

        User employee = userRepository.findById(id)
                .orElseThrow(() ->
                        new RuntimeException("Employee not found with id: " + id));

        userRepository.delete(employee);
    }

    // FIND BY EMAIL
    public User getEmployeeByEmail(String email) {

        return userRepository.findByEmail(email)
                .orElseThrow(() ->
                        new RuntimeException("Employee not found with email: " + email));
    }
}
