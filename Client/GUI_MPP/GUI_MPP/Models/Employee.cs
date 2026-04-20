namespace GUI_MPP.Models;

public class Employee(int? id, string username, string password) : BaseEntity<int?> (id)
{
    public string Username { get; set; } = username;
    public string Password { get; set; } = password;

}