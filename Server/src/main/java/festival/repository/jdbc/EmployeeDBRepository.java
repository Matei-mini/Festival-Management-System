package festival.repository.jdbc;

import festival.model.Employee;
import festival.repository.EmployeeIRepository;
import festival.utils.JDBCUtils;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class EmployeeDBRepository implements EmployeeIRepository {
    private final static Logger logger = LogManager.getLogger(EmployeeDBRepository.class);
    private final JDBCUtils jdbcUtils;

    public EmployeeDBRepository(){this.jdbcUtils = new JDBCUtils();}

    @Override
    public Employee findByUsername(String name) {
        logger.info("Find employee by username started.");
        String sql = "SELECT id AS employeeId, username AS username, pass AS password FROM Employee WHERE username = ?;";
        Employee employee = null;
        try(Connection connection = jdbcUtils.getConnection();
            PreparedStatement preparedStatement = connection.prepareStatement(sql))
        {
            preparedStatement.setString(1, name);
            try(ResultSet resultSet = preparedStatement.executeQuery()) {
                if(resultSet.next()) {
                    Integer employeeId = resultSet.getInt("employeeId");
                    String username = resultSet.getString("username");
                    String password = resultSet.getString("password");
                    employee = new Employee(employeeId, username, password);
                }
            }
        }catch (SQLException e){
            logger.error("Error while trying to get the entity!", e);
        }
        return employee;
    }

    @Override
    public List<Employee> findAll() {
        logger.info("Find all started.");
        String sql = "SELECT id AS employeeId, username AS username, pass AS password FROM Employee;";
        List<Employee> employeeList = new ArrayList<>();
        try(Connection connection = jdbcUtils.getConnection();
            PreparedStatement preparedStatement = connection.prepareStatement(sql);
            ResultSet resultSet = preparedStatement.executeQuery()) {
            while (resultSet.next()){
                Integer employeeId = resultSet.getInt("employeeId");
                String username = resultSet.getString("username");
                String password = resultSet.getString("password");
                employeeList.add(new Employee(employeeId, username, password));
            }
        }catch (SQLException e){
            logger.error("Error while trying to get all entities!", e);
        }

        return employeeList;
    }

    @Override
    public Employee findById(Integer id) {
        logger.info("Find employee by id started.");
        String sql = "SELECT id AS employeeId, username AS username, pass AS password FROM Employee WHERE id = ?;";
        Employee employee = null;
        try(Connection connection = jdbcUtils.getConnection();
            PreparedStatement preparedStatement = connection.prepareStatement(sql))
        {
            preparedStatement.setInt(1, id);
            try(ResultSet resultSet = preparedStatement.executeQuery()) {
                if(resultSet.next()) {
                    Integer employeeId = resultSet.getInt("employeeId");
                    String username = resultSet.getString("username");
                    String password = resultSet.getString("password");
                    employee = new Employee(employeeId, username, password);
                }
            }
        }catch (SQLException e){
            logger.error("Error while trying to get the entity!", e);
        }
        return employee;
    }

    @Override
    public Employee save(Employee entity) {
        logger.info("Started save.");
        String sql = "INSERT INTO Employee (username, pass) VALUES (?, ?);";
        try(Connection connection = jdbcUtils.getConnection();
            PreparedStatement preparedStatement = connection.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)){
            preparedStatement.setString(1, entity.getUsername());
            preparedStatement.setString(2, entity.getPassword());
            preparedStatement.executeUpdate();
            try(ResultSet generatedKeys = preparedStatement.getGeneratedKeys()){
                if(generatedKeys.next())
                    entity.setId(generatedKeys.getInt(1));
                else
                    logger.warn("Could not get the generated key!");
            }
        }
        catch (SQLException e){
            logger.error("Error while connecting to the database.", e);
        }
        logger.info("Saved entity {}", entity);
        return entity;
    }

    @Override
    public Employee update(Employee entity) {
        logger.info("Started update.");
        String sql  = "UPDATE Employee SET username = ?, pass = ? WHERE id = ?;";
        try(Connection connection = jdbcUtils.getConnection();
            PreparedStatement preparedStatement = connection.prepareStatement(sql)) {
            preparedStatement.setString(1, entity.getUsername());
            preparedStatement.setString(2, entity.getPassword());
            preparedStatement.setInt(3, entity.getId());
            preparedStatement.executeUpdate();
        }catch(SQLException e){
            logger.error("Error updating employee", e);
        }
        logger.info("Updated entity {}", entity);
        return entity;
    }

    @Override
    public void delete(Integer id) {
        logger.info("Started delete.");
        String sql = "DELETE FROM Employee WHERE id = ?;";
        try(Connection connection = jdbcUtils.getConnection();
            PreparedStatement preparedStatement = connection.prepareStatement(sql)){
            preparedStatement.setInt(1, id);
            preparedStatement.executeUpdate();
        }catch (SQLException e){
            logger.error("Error while trying to delete entity with id: {}", id, e);
        }
    }
}
