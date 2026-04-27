package festival;

import festival.repository.jdbc.EmployeeDBRepository;
import festival.repository.jdbc.PerformanceDBRepository;
import festival.repository.jdbc.TicketSaleDBRepository;
import festival.service.PerformanceService;
import festival.service.TicketService;
import festival.service.UserService;

import java.io.IOException;
import java.net.ServerSocket;
import java.net.Socket;


public class Main {

    static void main(String[] args) throws IOException {
        EmployeeDBRepository employeeRepo = new EmployeeDBRepository();
        UserService userService = new UserService(employeeRepo);
        PerformanceDBRepository performanceDBRepository = new PerformanceDBRepository();
        PerformanceService performanceService = new PerformanceService(performanceDBRepository);
        TicketSaleDBRepository ticketSaleDBRepository = new TicketSaleDBRepository();
        TicketService ticketService = new TicketService(performanceDBRepository, ticketSaleDBRepository);
        try(ServerSocket serverSocket = new ServerSocket(8080)){
            while(true){
                Socket socket = serverSocket.accept();
                new Thread(new ClientHandler(socket, userService, performanceService, ticketService)).start();

            }
        }
    }
}