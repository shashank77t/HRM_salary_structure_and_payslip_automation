package HRM_salary_structure_and_payslip_automation.HRM_salary_structure_and_payslip_automation.Controller;

import HRM_salary_structure_and_payslip_automation.HRM_salary_structure_and_payslip_automation.Entity.User;
import HRM_salary_structure_and_payslip_automation.HRM_salary_structure_and_payslip_automation.Repository.LeavePolicyRepository;
import HRM_salary_structure_and_payslip_automation.HRM_salary_structure_and_payslip_automation.Repository.UserRepository;
import HRM_salary_structure_and_payslip_automation.HRM_salary_structure_and_payslip_automation.Service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController


@RequestMapping("/users")
public class UserController {

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private UserService userService;

    @PostMapping("/createUser")
    public ResponseEntity<User> createEmployee(@RequestBody User user) {

        User createdUser = userService.createEmployee(user);

        return new ResponseEntity<>(createdUser, HttpStatus.CREATED);
    }

    // GET ALL EMPLOYEES
    @GetMapping("/getAllUsers")
    public ResponseEntity<List<User>> getAllEmployees() {

        return ResponseEntity.ok(
                userService.getAllEmployees()
        );
    }

    // GET EMPLOYEE BY ID
    @GetMapping("/getUserById/{id}")
    public ResponseEntity<User> getEmployeeById(
            @PathVariable Long id) {

        return ResponseEntity.ok(
                userService.getEmployeeById(id)
        );
    }

    // UPDATE EMPLOYEE
    @PutMapping("/updateUserById/{id}")
    public ResponseEntity<User> updateEmployee(
            @PathVariable Long id,
            @RequestBody User user) {

        return ResponseEntity.ok(
                userService.updateEmployee(id, user)
        );
    }

    // DELETE EMPLOYEE
    @DeleteMapping("/deleteUserById/{id}")
    public ResponseEntity<String> deleteEmployee(
            @PathVariable Long id) {

        userService.deleteEmployee(id);

        return ResponseEntity.ok("Employee deleted successfully");
    }

    // GET EMPLOYEE BY EMAIL
    @GetMapping("/getUserByemail/{email}")
    public ResponseEntity<User> getEmployeeByEmail(
            @PathVariable String email) {

        return ResponseEntity.ok(
                userService.getEmployeeByEmail(email)
        );
    }
}
