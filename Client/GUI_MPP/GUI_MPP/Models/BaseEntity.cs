namespace GUI_MPP.Models;

public abstract class BaseEntity<T> (T? id)
{
    public T? Id { get; set; } = id;
}