namespace GUI_MPP.Models;

public class Artist(int? id, string name) : BaseEntity<int?> (id)
{ 
    public string Name { get; set; } = name;
    
}