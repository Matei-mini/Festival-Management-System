package festival.repository;

import festival.model.BaseEntity;

import java.util.List;

public interface IRepository <ID, T extends BaseEntity<ID>>{

    List<T> findAll();

    T findById(ID id);

    T save(T entity);

    T update(T entity);

    void delete(ID id);

}
