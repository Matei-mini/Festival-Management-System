using System.Collections.Generic;
using System.IO;
using System.Net.Sockets;
using GUI_MPP.DTO;
using GUI_MPP.Models;

namespace GUI_MPP.Service;

public class FestivalServiceProxy : IFestivalService
{
    private Socket? _socket;
    private StreamReader? _reader;
    private StreamWriter? _writer;

    public FestivalServiceProxy()
    {
        var tcpClient = new TcpClient("127.0.0.1", 8080);
        _reader = new StreamReader(tcpClient.GetStream());
        _writer = new StreamWriter(tcpClient.GetStream()) { AutoFlush = true };
    }

    public List<PerformanceDto> GetAllPerformances()
    {
        throw new System.NotImplementedException();
    }

    public Employee? Login(string username, string password)
    {
        throw new System.NotImplementedException();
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