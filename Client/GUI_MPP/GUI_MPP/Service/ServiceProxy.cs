using System;
using System.Collections.Generic;
using System.IO;
using System.Net.Sockets;
using Google.Protobuf;
using GUI_MPP.DTO;
using GUI_MPP.info;
using GUI_MPP.Models;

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
        throw new System.NotImplementedException();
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
        Console.WriteLine("Sending login...");
        genericMessage.WriteDelimitedTo(_stream);
        Console.WriteLine("Received response...");
        var response = GenericMessage.Parser.ParseDelimitedFrom(_stream);
        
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

    public void Purchase(int? performanceId, string BuyerId, int seats)
    {
        throw new System.NotImplementedException();
    }

    public List<PerformanceDto> GetPerformancesByDate(string date)
    {
        throw new System.NotImplementedException();
    }
}