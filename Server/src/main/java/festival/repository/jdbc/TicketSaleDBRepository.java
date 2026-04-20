package festival.repository.jdbc;

import festival.model.Artist;
import festival.model.Employee;
import festival.model.Performance;
import festival.model.TicketSale;
import festival.repository.TicketSaleIRepository;
import festival.utils.JDBCUtils;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import java.sql.*;
import java.time.LocalDate;
import java.time.LocalTime;
import java.util.ArrayList;
import java.util.List;


public class TicketSaleDBRepository implements TicketSaleIRepository {
    private final static Logger logger = LogManager.getLogger(TicketSaleDBRepository.class);
    private final JDBCUtils jdbcUtils;

    public TicketSaleDBRepository(){this.jdbcUtils = new JDBCUtils();}


    @Override
    public List<TicketSale> findByPerformanceId(Integer id) {
        logger.info("Find by PerformanceId started.");
        String sql = "SELECT s.id AS saleId, s.buyerName AS buyerName, s.seats AS seats, e.id AS employeeId, e.username AS username, e.pass AS password, p.id AS performanceId," +
                " p.date AS performanceDate, p.time AS performanceTime, p.location AS location, p.totalSeats AS totalSeats, p.soldSeats AS soldSeats, a.id AS artistId, a.name AS artistName FROM Sale s JOIN " +
                "Employee e ON s.employeeId = e.id JOIN Performance p ON s.performanceId = p.id JOIN Artist a ON p.artistId = a.id WHERE s.performanceId = ?;";
        List<TicketSale> ticketSaleList = new ArrayList<>();
        try(Connection connection = jdbcUtils.getConnection();
            PreparedStatement preparedStatement = connection.prepareStatement(sql))
        {
            preparedStatement.setInt(1, id);
            try(ResultSet resultSet = preparedStatement.executeQuery()) {
                while(resultSet.next()) {
                    Artist artist = new Artist(resultSet.getInt("artistId"), resultSet.getString("artistName"));
                    LocalDate date = resultSet.getDate("performanceDate").toLocalDate();
                    LocalTime time = resultSet.getTime("performanceTime").toLocalTime();
                    String location = resultSet.getString("location");
                    int totalSeats = resultSet.getInt("totalSeats");
                    int soldSeats = resultSet.getInt("soldSeats");
                    Integer performanceId = resultSet.getInt("performanceId");
                    Performance performance = new Performance(performanceId, soldSeats, totalSeats, location, time, date, artist);
                    Integer employeeId = resultSet.getInt("employeeId");
                    String username = resultSet.getString("username");
                    String password = resultSet.getString("password");
                    Employee employee = new Employee(employeeId, username, password);
                    Integer saleId = resultSet.getInt("saleId");
                    String buyerName = resultSet.getString("buyerName");
                    int seats = resultSet.getInt("seats");

                    ticketSaleList.add(new TicketSale(saleId, employee, performance, buyerName, seats));
                }
            }
        }catch (SQLException e){
            logger.error("Error while trying to get ticket sales by performance!", e);
        }
        return ticketSaleList;
    }

    @Override
    public List<TicketSale> findAll() {
        logger.info("Find all started.");
        String sql = "SELECT s.id AS saleId, s.buyerName AS buyerName, s.seats AS seats, e.id AS employeeId," +
                " e.username AS username, e.pass AS password, p.id AS performanceId, p.date AS performanceDate," +
                " p.time AS performanceTime, p.location AS location, p.totalSeats AS totalSeats, p.soldSeats AS soldSeats," +
                " a.id AS artistId, a.name AS artistName FROM Sale s JOIN Employee e ON s.employeeId = e.id JOIN Performance p" +
                " ON s.performanceId = p.id JOIN Artist a ON p.artistId = a.id;";
        List<TicketSale> ticketSaleList = new ArrayList<>();
        try(Connection connection = jdbcUtils.getConnection();
            PreparedStatement preparedStatement = connection.prepareStatement(sql);
            ResultSet resultSet = preparedStatement.executeQuery()) {
            while (resultSet.next()){
                Artist artist = new Artist(resultSet.getInt("artistId"), resultSet.getString("artistName"));
                LocalDate date = resultSet.getDate("performanceDate").toLocalDate();
                LocalTime time = resultSet.getTime("performanceTime").toLocalTime();
                String location = resultSet.getString("location");
                int totalSeats = resultSet.getInt("totalSeats");
                int soldSeats = resultSet.getInt("soldSeats");
                Integer performanceId = resultSet.getInt("performanceId");
                Performance performance = new Performance(performanceId, soldSeats, totalSeats, location, time, date, artist);
                Integer employeeId = resultSet.getInt("employeeId");
                String username = resultSet.getString("username");
                String password = resultSet.getString("password");
                Employee employee = new Employee(employeeId, username, password);
                Integer saleId = resultSet.getInt("saleId");
                String buyerName = resultSet.getString("buyerName");
                int seats = resultSet.getInt("seats");

                ticketSaleList.add(new TicketSale(saleId, employee, performance, buyerName, seats));
            }
        }catch (SQLException e){
            logger.error("Error while trying to get ticket sales!", e);
        }

        return ticketSaleList;
    }

    @Override
    public TicketSale findById(Integer id) {
        logger.info("Find by Id started.");
        String sql = "SELECT s.id AS saleId, s.buyerName AS buyerName, s.seats AS seats, e.id AS employeeId," +
                " e.username AS username, e.pass AS password, p.id AS performanceId, p.date AS performanceDate, " +
                "p.time AS performanceTime, p.location AS location, p.totalSeats AS totalSeats, p.soldSeats AS soldSeats," +
                " a.id AS artistId, a.name AS artistName FROM Sale s JOIN Employee e ON s.employeeId = e.id JOIN Performance p " +
                "ON s.performanceId = p.id JOIN Artist a ON p.artistId = a.id WHERE s.id = ?;";
        TicketSale ticketSale = null;
        try(Connection connection = jdbcUtils.getConnection();
            PreparedStatement preparedStatement = connection.prepareStatement(sql))
        {
            preparedStatement.setInt(1, id);
            try(ResultSet resultSet = preparedStatement.executeQuery()) {
                if(resultSet.next()) {
                    Artist artist = new Artist(resultSet.getInt("artistId"), resultSet.getString("artistName"));
                    LocalDate date = resultSet.getDate("performanceDate").toLocalDate();
                    LocalTime time = resultSet.getTime("performanceTime").toLocalTime();
                    String location = resultSet.getString("location");
                    int totalSeats = resultSet.getInt("totalSeats");
                    int soldSeats = resultSet.getInt("soldSeats");
                    Integer performanceId = resultSet.getInt("performanceId");
                    Performance performance = new Performance(performanceId, soldSeats, totalSeats, location, time, date, artist);
                    Integer employeeId = resultSet.getInt("employeeId");
                    String username = resultSet.getString("username");
                    String password = resultSet.getString("password");
                    Employee employee = new Employee(employeeId, username, password);
                    Integer saleId = resultSet.getInt("saleId");
                    String buyerName = resultSet.getString("buyerName");
                    int seats = resultSet.getInt("seats");
                    ticketSale = new TicketSale(saleId, employee, performance, buyerName, seats);
                }
            }
        }catch (SQLException e){
            logger.error("Error while trying to get ticket sales by id!", e);
        }
        return ticketSale;
    }

    @Override
    public TicketSale save(TicketSale entity) {
        logger.info("Started save.");
        String sql = "INSERT INTO Sale (employeeId, performanceId, buyerName, seats) VALUES (?, ?, ?, ?);";
        try(Connection connection = jdbcUtils.getConnection();
            PreparedStatement preparedStatement = connection.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)){
            preparedStatement.setInt(1, entity.getEmployeeId());
            preparedStatement.setInt(2, entity.getPerformanceId());
            preparedStatement.setString(3, entity.getBuyer());
            preparedStatement.setInt(4, entity.getSeats());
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
    public TicketSale update(TicketSale entity) {
        logger.info("Started update.");
        String sql  = "UPDATE Sale SET employeeId = ?, performanceId = ?, buyerName = ?, seats = ? WHERE id = ?;";
        try(Connection connection = jdbcUtils.getConnection();
            PreparedStatement preparedStatement = connection.prepareStatement(sql)){
            preparedStatement.setInt(1, entity.getEmployeeId());
            preparedStatement.setInt(2, entity.getPerformanceId());
            preparedStatement.setString(3, entity.getBuyer());
            preparedStatement.setInt(4, entity.getSeats());
            preparedStatement.setInt(5, entity.getId());
            preparedStatement.executeUpdate();
        }catch(SQLException e){
            logger.error("Error while trying to update ticket sale!", e);
        }
        logger.info("Updated entity {}", entity);
        return entity;
    }

    @Override
    public void delete(Integer id) {
        logger.info("Started delete.");
        String sql = "DELETE FROM Sale WHERE id = ?;";
        try(Connection connection = jdbcUtils.getConnection();
            PreparedStatement preparedStatement = connection.prepareStatement(sql)){
            preparedStatement.setInt(1, id);
            preparedStatement.executeUpdate();
        }catch (SQLException e){
            logger.error("Error while trying to delete entity with id: {}", id, e);
        }
    }
}
