package festival;

import festival.model.Employee;
import festival.repository.hibernate.EmployeeDBHRepository;
import festival.repository.jdbc.EmployeeDBRepository;
import festival.repository.jdbc.PerformanceDBRepository;
import festival.repository.jdbc.TicketSaleDBRepository;
import festival.service.PerformanceService;
import festival.service.TicketService;
import festival.service.UserService;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import java.io.IOException;
import java.net.ServerSocket;
import java.net.Socket;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
/*
public class Main {

    static void main(String[] args) throws IOException {
        EmployeeDBHRepository employeeRepo = new EmployeeDBHRepository();
        UserService userService = new UserService(employeeRepo);
        PerformanceDBRepository performanceDBRepository = new PerformanceDBRepository();
        PerformanceService performanceService = new PerformanceService(performanceDBRepository);
        TicketSaleDBRepository ticketSaleDBRepository = new TicketSaleDBRepository();
        TicketService ticketService = new TicketService(performanceDBRepository, ticketSaleDBRepository);
        Map<Long, ClientHandler> threadMap = new ConcurrentHashMap<>();
        try(ServerSocket serverSocket = new ServerSocket(8080)){
            while(true){
                Socket socket = serverSocket.accept();
                ClientHandler clientHandler = new ClientHandler(socket, userService, performanceService, ticketService, threadMap);
                Thread currentThread = new Thread(clientHandler);
                currentThread.start();
                threadMap.put(currentThread.threadId(), clientHandler);
            }
        }
    }
}*/