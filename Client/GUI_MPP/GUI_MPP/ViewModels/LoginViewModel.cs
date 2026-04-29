using System;
using System.Windows.Input;
using Avalonia.Controls;
using CommunityToolkit.Mvvm.Input;
using GUI_MPP.Models;
using GUI_MPP.Views;

namespace GUI_MPP.ViewModels;
using GUI_MPP.Service;

public class LoginViewModel : ViewModelBase
{
    private readonly FestivalServiceProxy _service;
    public ICommand LoginCommand { get; }
    public Employee? CurrentUser { get; set; }

    private readonly Window _window;
    

    public string Username { get; set; }
    public string Pass { get; set; }

    public LoginViewModel(FestivalServiceProxy service, Window window)
    {
        _service = service;
        _window = window;
        LoginCommand = new RelayCommand(Login);
    }
    
    private void Login()
    {
        Console.WriteLine(Username);
        Console.WriteLine(Pass); 
        CurrentUser = _service.Login(Username, Pass);
        if (CurrentUser == null)
        {
            Console.WriteLine("Login failed.");
            return;
        }
        Console.WriteLine("Login successful.");
        var main = new MainWindow(_service);
        main.Show();
        _window.Close();

    }
    
}