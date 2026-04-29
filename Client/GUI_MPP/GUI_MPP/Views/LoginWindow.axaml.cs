using Avalonia.Controls;
using GUI_MPP.Service;
using GUI_MPP.ViewModels;

namespace GUI_MPP.Views;

public partial class LoginWindow : Window
{
    public LoginWindow(FestivalServiceProxy service)
    {
        InitializeComponent();
        DataContext = new LoginViewModel(service, this);
        
    }
}