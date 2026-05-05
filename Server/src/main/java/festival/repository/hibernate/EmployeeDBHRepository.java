package festival.repository.hibernate;

import festival.model.Employee;
import festival.repository.EmployeeIRepository;
import festival.utils.HibernateUtils;
import jakarta.persistence.criteria.CriteriaBuilder;
import jakarta.persistence.criteria.CriteriaDelete;
import jakarta.persistence.criteria.CriteriaQuery;
import jakarta.persistence.criteria.Root;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.hibernate.Session;
import org.hibernate.Transaction;

import java.util.ArrayList;
import java.util.List;

public class EmployeeDBHRepository implements EmployeeIRepository {
    private static final Logger logger = LogManager.getLogger(EmployeeDBHRepository.class);

    @Override
    public List<Employee> findAll() {
        logger.info("Find all employees. (Hibernate)");
        List<Employee> employeeList = new ArrayList<>();
        try(Session session = HibernateUtils.getSession()) {
            Transaction transaction = session.beginTransaction();
            CriteriaBuilder criteriaBuilder = session.getCriteriaBuilder();
            CriteriaQuery<Employee> criteriaQuery = criteriaBuilder.createQuery(Employee.class);
            Root<Employee> root = criteriaQuery.from(Employee.class);
            List<Employee> list = session.createQuery(criteriaQuery.select(root)).getResultList();
            if (list != null)
                employeeList.addAll(list);
            transaction.commit();
        }catch(Exception e){
            logger.error("Error while finding all employees.", e);
        }

        return employeeList;
    }

    @Override
    public Employee findById(Integer integer) {
        logger.info("Find by Id. (Hibernate)");
        Employee employee = new Employee();
        try(Session session = HibernateUtils.getSession()){
            Transaction transaction = session.beginTransaction();
            CriteriaBuilder criteriaBuilder = session.getCriteriaBuilder();
            CriteriaQuery<Employee> criteriaQuery = criteriaBuilder.createQuery(Employee.class);
            Root<Employee> root = criteriaQuery.from(Employee.class);
            employee = session.createQuery(criteriaQuery.select(root).where(root.get("id").equalTo(integer))).getSingleResult();
            transaction.commit();
        }catch(Exception e){
            logger.error("Error while finding employees by Id.", e);
        }
        return employee;
    }

    @Override
    public Employee save(Employee entity) {
        logger.info("Saving employee. (Hibernate)");
        Transaction transaction = null;
        Employee saved = null;
        try(Session session = HibernateUtils.getSession()){
            transaction = session.beginTransaction();
            saved = session.merge(entity);
            session.flush();
            transaction.commit();
            logger.info("Saved employee {}.", saved);
        }catch(Exception e){
            logger.error("Error while saving employee." ,e);
            if(transaction != null)
                transaction.rollback();
        }

        return saved;
    }

    @Override
    public Employee update(Employee entity) {
        return save(entity);
    }

    @Override
    public void delete(Integer integer) {
        logger.info("Started delete. (Hibernate)");
        try(Session session = HibernateUtils.getSession()){
            Transaction transaction = session.beginTransaction();
            CriteriaBuilder criteriaBuilder = session.getCriteriaBuilder();
            CriteriaDelete<Employee> criteriaDelete = criteriaBuilder.createCriteriaDelete(Employee.class);
            Root<Employee> root = criteriaDelete.from(Employee.class);
            session.createMutationQuery(criteriaDelete.where(root.get("id").equalTo(integer))).executeUpdate();
            session.flush();
            transaction.commit();
        }catch(Exception e){
            logger.error("Error while trying to delete.", e);
        }
        logger.info("Deleted entity with id {}", integer);
    }

    @Override
    public Employee findByUsername(String name) {
        logger.info("Find user by name. (Hibernate)");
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
