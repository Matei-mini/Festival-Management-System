using System;
using System.Collections.Generic;
using System.Net.Sockets;
using System.Threading.Tasks;
using Google.Protobuf;
using GUI_MPP.DTO;
using GUI_MPP.info;
using GUI_MPP.Models;

namespace GUI_MPP.Service;

public class FestivalServiceProxy : IFestivalService
{
    private TcpClient? _client;
    private NetworkStream? _stream;
    private TaskCompletionSource<Employee?>? _loginTcs;
    private TaskCompletionSource<List<PerformanceDto>>? _performanceTcs;
    private TaskCompletionSource<PurchaseResponse?>? _purchaseTcs;
    public event Action<List<PerformanceDto>>? UpdateReceived;
    

    public FestivalServiceProxy()
    {
        _client = new TcpClient("127.0.0.1", 8080);
        _stream = _client.GetStream();
        Task.Run(() => Listen());
    }

    private void Listen()
    {
        while (true)
        {
            var response = GenericMessage.Parser.ParseDelimitedFrom(_stream);
            
            if (response == null)
                break;
            
            if (response.Type == MessageType.LoginResponse)
            {
                var user = response.User;
                if (user != null)
                {
                    var employee = new Employee(user.UserId, user.Username, "");
                    _loginTcs?.SetResult(employee);
                }
                else
                {
                    _loginTcs?.SetResult(null);
                }

                _loginTcs = null;
            }

            if (response.Type == MessageType.GetAllResponse)
            {
                if (_performanceTcs != null)
                {
                    List<PerformanceDto> performanceDtos = new List<PerformanceDto>();
                    var performances = response.Performances.Performances;
                    foreach (var p in performances)
                    {
                        var dto = new PerformanceDto(p.Id, p.ArtistName, p.DateTime, p.Location, p.AvailableSeats,
                            p.SoldSeats);
                        performanceDtos.Add(dto);
                    }

                    _performanceTcs?.SetResult(performanceDtos);
                    _performanceTcs = null;
                }
                else
                {
                    List<PerformanceDto> performanceDtos = new List<PerformanceDto>();
                    var performances = response.Performances.Performances;
                    foreach (var p in performances)
                    {
                        var dto = new PerformanceDto(p.Id, p.ArtistName, p.DateTime, p.Location, p.AvailableSeats,
                            p.SoldSeats);
                        performanceDtos.Add(dto);
                    }
                    UpdateReceived?.Invoke(performanceDtos);
                }
            }

            if (response.Type == MessageType.SearchResponse)
            {
                List<PerformanceDto> performanceDtos = new List<PerformanceDto>();
                var performances = response.Performances.Performances;
                foreach (var p in performances)
                {
                    var dto = new PerformanceDto(p.Id, p.ArtistName, p.DateTime, p.Location, p.AvailableSeats, p.SoldSeats);
                    performanceDtos.Add(dto);
                }
                _performanceTcs?.SetResult(performanceDtos);
                _performanceTcs = null;
            }

            if (response.Type == MessageType.PurchaseResponse)
            {
                _purchaseTcs?.SetResult(response.PurchaseResponse);
                _purchaseTcs = null;
            }
            
        }
    }

    public List<PerformanceDto> GetAllPerformances()
    {
        var genericMessage = new GenericMessage
        {
            Type = MessageType.GetAll
        };
        if (_stream == null)
            return new List<PerformanceDto>();
        
        _performanceTcs = new TaskCompletionSource<List<PerformanceDto>>();
        
        genericMessage.WriteDelimitedTo(_stream);
        Console.WriteLine("Sending command for all performances...");
        
        Console.WriteLine("Received response...");
        
        return _performanceTcs.Task.Result;
    }

    public Employee? Login(string username, string password)
    {
        var login = new LoginRequest
        {
            Username = username,
            Password = password
        };
        var genericMessage = new GenericMessage
        {
            Type = MessageType.Login,
            LoginRequest = login
        };
        
        if (_stream == null)
            return null;
        _loginTcs = new TaskCompletionSource<Employee?>();
        
        genericMessage.WriteDelimitedTo(_stream);
        Console.WriteLine("Sending login...");
        
        
        Console.WriteLine("Received response...");
        
        return _loginTcs.Task.Result;
    }

    public void Purchase(int performanceId, string BuyerName, int seats)
    {
        var purchase = new PurchaseRequest
        {
            PerformanceId = performanceId,
            BuyerName = BuyerName,
            Seats = seats
        };
        var genericMessage = new GenericMessage
        {
            Type = MessageType.Purchase,
            PurchaseRequest = purchase
        };
        
         _purchaseTcs = new TaskCompletionSource<PurchaseResponse?>();
         
         if (_stream == null)
                     return;
         
        genericMessage.WriteDelimitedTo(_stream);
        
        Console.WriteLine("Sending purchase...");
        
        Console.WriteLine("Received response...");

        var result = _purchaseTcs.Task.Result;
        
        if (result == null)
            return;
        
        if (result.Success)
            Console.WriteLine("Success!" + result.Message);
        else 
            Console.WriteLine("Failed!" + result.Message);
        
    }

    public List<PerformanceDto> GetPerformancesByDate(string date)
    {
        var search = new SearchRequest
        {
            Date = date
        };
        var genericMessage = new GenericMessage
        {
            Type = MessageType.Search,
            SearchRequest = search
        };
        if (_stream == null)
            return new List<PerformanceDto>();
        
        _performanceTcs = new TaskCompletionSource<List<PerformanceDto>>();
        
        genericMessage.WriteDelimitedTo(_stream);
        Console.WriteLine("Sending search...");
       
        

        Console.WriteLine("Received response...");
        return _performanceTcs.Task.Result;
    }
}