using Avalonia.Controls;
using GUI_MPP.Service;
using GUI_MPP.ViewModels;

namespace GUI_MPP.Views;

public partial class MainWindow : Window
{
    public MainWindow(FestivalServiceProxy festivalService)
    {
        InitializeComponent();
        DataContext = new MainWindowViewModel(festivalService);
    }
}