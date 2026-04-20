using System.Collections.Generic;
using GUI_MPP.Models;

namespace GUI_MPP.Repository;

public interface IBaseRepository<in TId, T> where T : BaseEntity<TId>
{
    List<T> FindAll();

    T? FindById(TId id);

    T Save(T entity);

    T? Update(T entity);

    void Delete(TId id);
}