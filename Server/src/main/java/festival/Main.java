package festival;


import festival.model.Employee;
import festival.model.Performance;
import festival.repository.jdbc.EmployeeDBRepository;
import festival.repository.jdbc.PerformanceDBRepository;
import festival.service.PerformanceService;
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
        try(ServerSocket serverSocket = new ServerSocket(8080)){
            while(true){
                Socket socket = serverSocket.accept();
                new Thread(new ClientHandler(socket, userService, performanceService)).start();

            }
        }
    }
}