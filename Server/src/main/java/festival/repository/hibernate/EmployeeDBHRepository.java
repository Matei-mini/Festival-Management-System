package festival.repository.hibernate;

import festival.model.Employee;
import festival.repository.EmployeeIRepository;
import festival.utils.HibernateUtils;
import jakarta.persistence.criteria.CriteriaBuilder;
import jakarta.persistence.criteria.CriteriaQuery;
import jakarta.persistence.criteria.Root;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.hibernate.Session;
import org.hibernate.Transaction;

import java.io.IOException;
import java.util.List;

public class EmployeeDBHRepository implements EmployeeIRepository {
    private static final Logger logger = LogManager.getLogger(EmployeeDBHRepository.class);

    @Override
    public List<Employee> findAll() {
        return List.of();
    }

    @Override
    public Employee findById(Integer integer) {
        return null;
    }

    @Override
    public Employee save(Employee entity) {
        return null;
    }

    @Override
    public Employee update(Employee entity) {
        return null;
    }

    @Override
    public void delete(Integer integer) {

    }

    @Override
    public Employee findByUsername(String name) {
        logger.info("Find user by name.(Hibernate)");
        Employee employee = null;
        try(Session session = HibernateUtils.getSession()){
            Transaction transaction = session.beginTransaction();;
            CriteriaBuilder criteriaBuilder = session.getCriteriaBuilder();
            CriteriaQuery<Employee> criteriaQuery = criteriaBuilder.createQuery(Employee.class);
            Root<Employee> root = criteriaQuery.from(Employee.class);
            employee = session.createQuery(criteriaQuery.select(root).where(root.get("username").equalTo(name))).getSingleResult();
            transaction.commit();
            }catch(Exception e){
            logger.error("Error while finding user by name.", e);
        }

        return employee;
    }
}
