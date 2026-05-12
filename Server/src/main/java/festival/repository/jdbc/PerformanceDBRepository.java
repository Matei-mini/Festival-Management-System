package festival.repository.jdbc;

import festival.model.Artist;
import festival.model.Performance;
import festival.repository.PerformanceIRepository;
import festival.utils.JDBCUtils;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.springframework.stereotype.Repository;

import java.sql.*;
import java.time.LocalDate;
import java.time.LocalTime;
import java.util.ArrayList;
import java.util.List;

@Repository
public class PerformanceDBRepository implements PerformanceIRepository  {
    private static final Logger logger = LogManager.getLogger(PerformanceDBRepository.class);
    private final JDBCUtils jdbcUtils;

    public PerformanceDBRepository(){
        jdbcUtils = new JDBCUtils();
    }

    @Override
    public List<Performance> findAll() {
        logger.info("Find all started.");
        String sql = "SELECT p.id AS performanceId, p.artistId AS artistId, a.name AS artistName, p.date AS performanceDate, p.time AS performanceTime, p.location AS location, p.totalSeats AS totalSeats, p.soldSeats AS soldSeats FROM Performance p INNER JOIN Artist a ON p.artistId = a.id;";
        List<Performance> performances = new ArrayList<>();
        try(Connection connection = jdbcUtils.getConnection();
            PreparedStatement preparedStatement = connection.prepareStatement(sql);
            ResultSet resultSet = preparedStatement.executeQuery()) {
            while (resultSet.next()){
                Artist artist = new Artist(resultSet.getInt("artistId"), resultSet.getString("artistName"));
                LocalDate date = resultSet.getDate("performanceDate").toLocalDate();
                LocalTime time = resultSet.getTime("performanceTime").toLocalTime();
                String location = resultSet.getString("location");
                Integer id = resultSet.getInt("performanceId");
                int totalSeats = resultSet.getInt("totalSeats");
                int soldSeats = resultSet.getInt("soldSeats");

                performances.add(new Performance(id, soldSeats, totalSeats, location, time, date, artist));
            }
        }catch (SQLException e){
            logger.error("Error while trying to get all entities!", e);
        }

        return performances;
    }

    @Override
    public Performance findById(Integer id) {
        logger.info("Find by started.");
        String sql = "SELECT p.id AS performanceId, p.artistId AS artistId, a.name AS artistName," +
                " p.date AS performanceDate, p.time AS performanceTime, p.location AS location, " +
                "p.totalSeats AS totalSeats, p.soldSeats AS soldSeats FROM Performance p INNER JOIN Artist a " +
                "ON p.artistId = a.id WHERE p.id = ?;";
        Performance performance = null;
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
                    performance = new Performance(performanceId, soldSeats, totalSeats, location, time, date, artist);
                }
            }
        }catch (SQLException e){
            logger.error("Error while trying to get the entity!", e);
        }
        return performance;
    }

    @Override
    public Performance save(Performance entity) {
        logger.info("Started save.");
        String sql = "INSERT INTO Performance (artistId, date, time, location, totalSeats, soldSeats) VALUES (?, ?, ?, ?, ?, ?);";
        try(Connection connection = jdbcUtils.getConnection();
        PreparedStatement preparedStatement = connection.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)){
            preparedStatement.setInt(1, entity.getArtistId());
            preparedStatement.setDate(2, Date.valueOf(entity.getDate()));
            preparedStatement.setTime(3, Time.valueOf(entity.getTime()));
            preparedStatement.setString(4, entity.getLocation());
            preparedStatement.setInt(5, entity.getTotalSeats());
            preparedStatement.setInt(6, entity.getSoldSeats());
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
    public void delete(Integer id) {
        logger.info("Started delete.");
        String sql = "DELETE FROM Performance WHERE id = ?;";
        try(Connection connection = jdbcUtils.getConnection();
        PreparedStatement preparedStatement = connection.prepareStatement(sql)){
            preparedStatement.setInt(1, id);
            preparedStatement.executeUpdate();
        }catch (SQLException e){
            logger.error("Error while trying to delete entity with id: {}", id, e);
        }
    }

    @Override
    public Performance update(Performance entity) {
        logger.info("Started update.");
        String sql  = "UPDATE Performance SET artistId = ?, date = ?, time = ?, location = ?," +
                " totalSeats = ?, soldSeats = ? WHERE id = ?;";
        try(Connection connection = jdbcUtils.getConnection();
        PreparedStatement preparedStatement = connection
                .prepareStatement(sql)){
            preparedStatement.setInt(1, entity.getArtistId());
            preparedStatement.setDate(2, Date.valueOf(entity.getDate()));
            preparedStatement.setTime(3, Time.valueOf(entity.getTime()));
            preparedStatement.setString(4, entity.getLocation());
            preparedStatement.setInt(5, entity.getTotalSeats());
            preparedStatement.setInt(6, entity.getSoldSeats());
            preparedStatement.setInt(7, entity.getId());
            preparedStatement.executeUpdate();
        }catch(SQLException e){
            logger.error("Error while trying to update performance!", e);
        }
        logger.info("Updated entity {}", entity);
        return entity;
    }

    @Override
    public List<Performance> findByDate(LocalDate date) {
        logger.info("Started findByDate.");
        String sql = "SELECT p.id AS performanceId, p.artistId AS artistId, a.name AS artistName, p.date AS performanceDate, p.time AS performanceTime, p.location AS location, p.totalSeats AS totalSeats, p.soldSeats AS soldSeats FROM Performance p JOIN Artist a ON p.artistId = a.id WHERE p.date = ?;";
        List<Performance> performanceList = new ArrayList<>();
        try(Connection connection = jdbcUtils.getConnection();
        PreparedStatement preparedStatement = connection.prepareStatement(sql)){
            preparedStatement.setDate(1, Date.valueOf(date));
            try(ResultSet resultSet = preparedStatement.executeQuery()) {
                while (resultSet.next()) {
                    Artist artist = new Artist(resultSet.getInt("artistId"), resultSet.getString("artistName"));
                    LocalDate performanceDate = resultSet.getDate("performanceDate").toLocalDate();
                    LocalTime time = resultSet.getTime("performanceTime").toLocalTime();
                    String location = resultSet.getString("location");
                    Integer id = resultSet.getInt("performanceId");
                    int totalSeats = resultSet.getInt("totalSeats");
                    int soldSeats = resultSet.getInt("soldSeats");

                    performanceList.add(new Performance(id, soldSeats, totalSeats, location, time, performanceDate, artist));
                }
            }
        }catch(SQLException e){
            logger.error("Error while trying to get entities by date.", e);
        }
        return performanceList;
    }

    @Override
    public void updateSoldSeats(Performance performance, Integer seats) {
        logger.info("Started updateSoldSeats.");
        String sql = "UPDATE Performance SET soldSeats = soldSeats + ? WHERE id = ?;";
        try (Connection connection = jdbcUtils.getConnection();
             PreparedStatement preparedStatement = connection.prepareStatement(sql)) {
            preparedStatement.setInt(1, seats);
            preparedStatement.setInt(2, performance.getId());
            preparedStatement.executeUpdate();
        } catch (SQLException e) {
            logger.error("Error while trying to update entity.", e);
        }
    }
}
