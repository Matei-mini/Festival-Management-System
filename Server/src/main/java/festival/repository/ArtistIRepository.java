package festival.repository;

import festival.model.Artist;
import festival.model.BaseEntity;

public interface ArtistIRepository extends IRepository<Integer, Artist >{
    Artist findByName(String name);
}
