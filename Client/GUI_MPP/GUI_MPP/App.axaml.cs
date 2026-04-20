using Avalonia;
using Avalonia.Controls.ApplicationLifetimes;
using Avalonia.Data.Core;
using Avalonia.Data.Core.Plugins;
using System.Linq;
using Avalonia.Markup.Xaml;
using GUI_MPP.Repository;
using GUI_MPP.Service;
using GUI_MPP.ViewModels;
using GUI_MPP.Views;

namespace GUI_MPP;

public partial class App : Application
{
    public override void Initialize()
    {
        AvaloniaXamlLoader.Load(this);
    }

    public override void OnFrameworkInitializationCompleted()
    {
        if (ApplicationLifetime is IClassicDesktopStyleApplicationLifetime desktop)
        {
            DisableAvaloniaDataAnnotationValidation();

            var employeeRepo = new EmployeeRepository();
            var artistRepo = new ArtistRepository();
            var performanceRepo = new PerformanceRepository();
            var ticketSaleRepo = new TicketSaleRepository();
            //var service = new FestivalService(artistRepo, performanceRepo, employeeRepo, ticketSaleRepo);
            var service = new FestivalServiceProxy();
            desktop.MainWindow = new LoginWindow(service);
        }

        base.OnFrameworkInitializationCompleted();
    }

    private void DisableAvaloniaDataAnnotationValidation()
    {
        // Get an array of plugins to remove
        var dataValidationPluginsToRemove =
            BindingPlugins.DataValidators.OfType<DataAnnotationsValidationPlugin>().ToArray();

        // remove each entry found
        foreach (var plugin in dataValidationPluginsToRemove)
        {
            BindingPlugins.DataValidators.Remove(plugin);
        }
    }
}