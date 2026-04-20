package festival.repository.jdbc;

import festival.model.Artist;
import festival.repository.ArtistIRepository;
import festival.utils.JDBCUtils;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class ArtistDBRepository implements ArtistIRepository {
    private static final Logger logger = LogManager.getLogger(ArtistDBRepository.class);
    private final JDBCUtils jdbcUtils;

    public ArtistDBRepository(){this.jdbcUtils = new JDBCUtils();}

    @Override
    public List<Artist> findAll() {
        logger.info("Find all started.");
        String sql = "SELECT id AS artistId, name AS artistName FROM Artist;";
        List<Artist> artistList = new ArrayList<>();
        try(Connection connection = jdbcUtils.getConnection();
            PreparedStatement preparedStatement = connection.prepareStatement(sql);
            ResultSet resultSet = preparedStatement.executeQuery()) {
            while (resultSet.next()){
                Integer artistId = resultSet.getInt("artistId");
                String artistName = resultSet.getString("artistName");
                artistList.add(new Artist(artistId, artistName));
            }
        }catch (SQLException e){
            logger.error("Error while trying to get all entities!", e);
        }

        return artistList;
    }

    @Override
    public Artist findById(Integer id) {
        logger.info("Find artist by id started.");
        String sql = "SELECT id AS artistId, name AS artistName FROM Artist WHERE id = ?;";
        Artist artist = null;
        try(Connection connection = jdbcUtils.getConnection();
            PreparedStatement preparedStatement = connection.prepareStatement(sql))
        {
            preparedStatement.setInt(1, id);
            try(ResultSet resultSet = preparedStatement.executeQuery()) {
                if(resultSet.next()) {
                    Integer artistId = resultSet.getInt("artistId");
                    String artistName = resultSet.getString("artistName");
                    artist = new Artist(artistId, artistName);
                }
            }
        }catch (SQLException e){
            logger.error("Error while trying to get the entity!", e);
        }
        return artist;
    }

    @Override
    public Artist save(Artist entity) {
        logger.info("Started save.");
        String sql = "INSERT INTO Artist (name) VALUES (?);";
        try(Connection connection = jdbcUtils.getConnection();
            PreparedStatement preparedStatement = connection.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)){
            preparedStatement.setString(1, entity.getName());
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
    public Artist update(Artist entity) {
        logger.info("Started update.");
        String sql  = "UPDATE Artist SET name = ? WHERE id = ?;";
        try(Connection connection = jdbcUtils.getConnection();
            PreparedStatement preparedStatement = connection.prepareStatement(sql)) {
            preparedStatement.setString(1, entity.getName());
            preparedStatement.setInt(2, entity.getId());
            preparedStatement.executeUpdate();
        }catch(SQLException e){
            logger.error("Error while trying to create a new entity!", e);
        }
        logger.info("Updated entity {}", entity);
        return entity;
    }

    @Override
    public void delete(Integer id) {
        logger.info("Started delete.");
        String sql = "DELETE FROM Artist WHERE id = ?;";
        try(Connection connection = jdbcUtils.getConnection();
            PreparedStatement preparedStatement = connection.prepareStatement(sql)){
            preparedStatement.setInt(1, id);
            preparedStatement.executeUpdate();
        }catch (SQLException e){
            logger.error("Error while trying to delete entity with id: {}", id, e);
        }
    }

    @Override
    public Artist findByName(String name) {
        logger.info("Find artist by name started");
        String sql = "SELECT id AS artistId, name AS artistName FROM Artist WHERE name = ?;";
        Artist artist = null;
        try(Connection connection = jdbcUtils.getConnection();
            PreparedStatement preparedStatement = connection.prepareStatement(sql))
        {
            preparedStatement.setString(1, name);
            try(ResultSet resultSet = preparedStatement.executeQuery()) {
                if(resultSet.next()) {
                    Integer artistId = resultSet.getInt("artistId");
                    String artistName = resultSet.getString("artistName");
                    artist = new Artist(artistId, artistName);
                }
            }
        }catch (SQLException e){
            logger.error("Error while trying to get the entity!", e);
        }
        return artist;
    }
}
