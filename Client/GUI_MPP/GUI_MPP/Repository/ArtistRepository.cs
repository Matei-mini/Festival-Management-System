using System.Collections.Generic;
using System.Linq;
using Avalonia.Data;
using GUI_MPP.Models;

namespace GUI_MPP.Repository;

public class ArtistRepository : IBaseRepository<int?, Artist>
{
    private readonly List<Artist> _list = [];

    public List<Artist> FindAll()
    {
        return _list.ToList();
    }

    public Artist? FindById(int? id)
    {
        return _list.FirstOrDefault(a => a.Id == id);
    }

    public Artist Save(Artist entity)
    {
        _list.Add(entity);
        return entity;
    }

    public Artist? Update(Artist entity)
    {
        var existing = _list.FirstOrDefault(a => a.Id == entity.Id);

        if (existing == null)
            return null;
        
        existing.Name = entity.Name;
        return entity;
    }

    public void Delete(int? id)
    {
        _list.RemoveAll(a=>a.Id == id);
    }
}