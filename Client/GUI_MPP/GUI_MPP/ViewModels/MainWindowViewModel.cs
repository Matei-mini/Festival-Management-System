using System;
using System.Collections.Generic;
using Avalonia.Threading;
using CommunityToolkit.Mvvm.ComponentModel;
using CommunityToolkit.Mvvm.Input;
using GUI_MPP.DTO;
using GUI_MPP.Models;
using GUI_MPP.Service;

namespace GUI_MPP.ViewModels;

public partial class MainWindowViewModel : ViewModelBase
{
    private readonly FestivalServiceProxy _festivalService;
    
    [ObservableProperty]
    private string? errorMessage;
    
    [ObservableProperty]
    private PerformanceDto? selectedPerformance;

    [ObservableProperty]
    private string? buyerName;
    
    [ObservableProperty]
    private string? nrSeats;
    
    [ObservableProperty]
    private string? searchDate;
    
    [ObservableProperty]
    private List<PerformanceDto>? performances;
    
    [ObservableProperty]
    private List<PerformanceDto>? searchResults;

    public MainWindowViewModel(FestivalServiceProxy festivalService)
    {
        Console.WriteLine("MainWindowViewModel created");
        _festivalService = festivalService;
        LoadAll();
        _festivalService.UpdateReceived += (list) =>
        {
            Dispatcher.UIThread.Post(() =>
            {
                Performances = list;
            });
        };
        
    }

    private void LoadAll()
    {
        Performances = _festivalService.GetAllPerformances();
    }

    [RelayCommand]
    private void Search()
    {
        if (string.IsNullOrEmpty(SearchDate))
            return;
        SearchResults = _festivalService.GetPerformancesByDate(SearchDate);
    }

    [RelayCommand]
    private void Sale()
    {
        ErrorMessage = "";
        if (SelectedPerformance == null)
        {
            ErrorMessage = "Please select a performance";
            return;
        }
        
        if (BuyerName ==  null)
        {
            ErrorMessage = "Please select a buyer";
            return; 
        }
        
        if (NrSeats == null)
        {
            ErrorMessage = "Please select a nr Seats";
            return;
        }

        if (selectedPerformance.AvailableSeats < int.Parse(nrSeats))
        {
            ErrorMessage="Not enough Seats";
            return;
        }

        if (SelectedPerformance.Id == null)
            return;

        int id = SelectedPerformance.Id.Value;
        
        _festivalService.Purchase(id, BuyerName,int.Parse(NrSeats));
        ErrorMessage = "Purchased successfully";
        LoadAll();
    }
    
}