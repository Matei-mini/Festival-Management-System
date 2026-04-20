using System.Collections.Generic;
using System.Linq;
using GUI_MPP.Models;

namespace GUI_MPP.Repository;

public class EmployeeRepository : IBaseRepository<int?, Employee>
{
    private readonly List<Employee> _list = [];

    public EmployeeRepository()
    {
        _list.Add(new Employee(1, "ana", "1234"));
    }
    

    public Employee? FindByName(string username)
    {
        return _list.FirstOrDefault(e=>e.Username == username);
    }
    
    public List<Employee> FindAll()
    {
        return _list.ToList();
    }

    public Employee? FindById(int? id)
    {
        return _list.FirstOrDefault(e => e.Id == id);
    }

    public Employee Save(Employee entity)
    {
        _list.Add(entity);
        return entity;
    }

    public Employee? Update(Employee entity)
    {
        var existing = _list.FirstOrDefault(e=>e.Id == entity.Id);

        if (existing == null)
            return null;
        existing.Username = entity.Username;
        existing.Password = entity.Password;
        return entity;
    }

    public void Delete(int? id)
    {
        _list.RemoveAll(e=>e.Id == id);
    }
}