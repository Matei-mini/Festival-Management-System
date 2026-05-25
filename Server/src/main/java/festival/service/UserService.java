package festival.service;

import festival.model.Employee;
import festival.repository.hibernate.EmployeeDBHRepository;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;


public class UserService {
    private final EmployeeDBHRepository employeeDBHRepository;
    private final static Logger logger = LogManager.getLogger(UserService.class);

    public UserService(EmployeeDBHRepository employeeDBRepository){
        this.employeeDBHRepository = employeeDBRepository;
    }

    public Employee login(String name, String password){
        Employee employee = employeeDBHRepository.findByUsername(name);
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
