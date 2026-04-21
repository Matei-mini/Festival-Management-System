package festival.service;

import festival.model.Employee;
import festival.repository.jdbc.EmployeeDBRepository;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;


public class UserService {
    private final EmployeeDBRepository employeeDBRepository;
    private final static Logger logger = LogManager.getLogger(UserService.class);

    public UserService(EmployeeDBRepository employeeDBRepository){
        this.employeeDBRepository = employeeDBRepository;
    }

    public Employee login(String name, String password){
        Employee employee = employeeDBRepository.findByUsername(name);
        logger.info("Login started by client.");
        if(employee == null) {
            logger.warn("Error in login.");
            return null;
        }
        if(!employee.getPassword().equals(password)){
            logger.warn("Error in login.");
            return null;
        }

        return employee;

    }
}
