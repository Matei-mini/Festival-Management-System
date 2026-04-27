using System;
using System.Collections.Generic;
using System.IO;
using System.Net.Sockets;
using Google.Protobuf;
using GUI_MPP.DTO;
using GUI_MPP.info;
using GUI_MPP.Models;
using Performance = GUI_MPP.info.Performance;

namespace GUI_MPP.Service;

public class FestivalServiceProxy : IFestivalService
{
    private TcpClient? _client;
    private NetworkStream? _stream;

    public FestivalServiceProxy()
    {
        _client = new TcpClient("127.0.0.1", 8080);
        _stream = _client.GetStream();
    }

    public List<PerformanceDto> GetAllPerformances()
    {
        var genericMessage = new GenericMessage
        {
            Type = MessageType.GetAll
        };
        if (_stream == null)
            return new List<PerformanceDto>();
        genericMessage.WriteDelimitedTo(_stream);
        Console.WriteLine("Sending command for all performances...");
        var response = GenericMessage.Parser.ParseDelimitedFrom(_stream);
        Console.WriteLine("Received response...");
        if (response == null)
            return new List<PerformanceDto>();
        List<PerformanceDto> performanceDtos = new List<PerformanceDto>();
        if (response.Type == MessageType.GetAllResponse)
        {
            
            var performances = response.Performances.Performances;
            foreach (var p in performances)
            {
                var dto = new PerformanceDto(p.Id, p.ArtistName, p.DateTime, p.Location, p.AvailableSeats, p.SoldSeats);
                performanceDtos.Add(dto);
            }
        }
        return performanceDtos;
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
        genericMessage.WriteDelimitedTo(_stream);
        Console.WriteLine("Sending login...");
        var response = GenericMessage.Parser.ParseDelimitedFrom(_stream);
        Console.WriteLine("Received response...");
        
        if (response == null)
            return null;
        if (response.Type == MessageType.LoginResponse)
        {
            var user = response.User;
            if (user == null) 
                return null;
            return new Employee(user.UserId, user.Username, "");
        }
        return null;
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
        genericMessage.WriteDelimitedTo(_stream);
        if (_stream == null)
            return;
        Console.WriteLine("Sending purchase...");
        var response = GenericMessage.Parser.ParseDelimitedFrom(_stream);
        Console.WriteLine("Received response...");
        if (response == null)
            return;
        if (response.Type == MessageType.PurchaseResponse)
        {
            var result = response.PurchaseResponse;
            if (result.Success)
                Console.WriteLine("Success!" + result.Message);
            else 
                Console.WriteLine("Failed!" + result.Message);
        }
        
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
        genericMessage.WriteDelimitedTo(_stream);
        Console.WriteLine("Sending search...");
        var response = GenericMessage.Parser.ParseDelimitedFrom(_stream);
        Console.WriteLine("Received response...");
        if (response == null)
            return new List<PerformanceDto>();
        List<PerformanceDto> performanceDtos = new List<PerformanceDto>();
        if (response.Type == MessageType.SearchResponse)
        {
            
            var performances = response.Performances.Performances;
            foreach (var p in performances)
            {
                var dto = new PerformanceDto(p.Id, p.ArtistName, p.DateTime, p.Location, p.AvailableSeats, p.SoldSeats);
                performanceDtos.Add(dto);
            }
        }
        return performanceDtos;
    }
}