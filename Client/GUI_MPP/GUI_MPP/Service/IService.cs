using System;
using System.Collections.Generic;
using GUI_MPP.DTO;
using GUI_MPP.Models;

namespace GUI_MPP.Service;

public interface IFestivalService
{
     Employee? Login(string username, string password);
     List<PerformanceDto> GetAllPerformances();
     List<PerformanceDto> GetPerformancesByDate(string date);
     void Purchase(int? performanceId, string BuyerId, int seats);
}