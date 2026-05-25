package festival.repository.hibernate;

import festival.model.Artist;
import festival.repository.ArtistIRepository;
import festival.utils.HibernateUtils;
import jakarta.persistence.criteria.CriteriaBuilder;
import jakarta.persistence.criteria.CriteriaQuery;
import jakarta.persistence.criteria.Root;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.hibernate.Session;
import org.hibernate.Transaction;

import java.util.ArrayList;
import java.util.List;

public class ArtistDBHRepository implements ArtistIRepository {
    private static final Logger logger = LogManager.getLogger(ArtistDBHRepository.class);

    @Override
    public List<Artist> findAll() {
        logger.info("Find all started.");
        List<Artist> artistList = new ArrayList<>();
        try(Session session = HibernateUtils.getSession()){
            Transaction transaction = session.beginTransaction();
            CriteriaBuilder criteriaBuilder = session.getCriteriaBuilder();
            CriteriaQuery<Artist> criteriaQuery = criteriaBuilder.createQuery(Artist.class);
            Root<Artist> root = criteriaQuery.from(Artist.class);
            List<Artist> resultList = session.createQuery(criteriaQuery.select(root)).getResultList();
            if (resultList != null)
                artistList.addAll(resultList);
            transaction.commit();
        }catch(Exception e){
            logger.error("Error while trying to get all artists.");
        }
        return artistList;
    }

    @Override
    public Artist findById(Integer integer) {
        return null;
    }

    @Override
    public Artist save(Artist entity) {
        return null;
    }

    @Override
    public Artist update(Artist entity) {
        return null;
    }

    @Override
    public void delete(Integer integer) {

    }

    @Override
    public Artist findByName(String name) {
        return null;
    }
}
