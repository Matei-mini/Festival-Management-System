package festival.repository;

import festival.model.Employee;

public interface EmployeeIRepository extends IRepository<Integer, Employee>{
    Employee findByUsername(String name);
}
