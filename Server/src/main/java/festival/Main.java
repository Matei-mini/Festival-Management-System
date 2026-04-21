package festival;


import festival.model.Employee;
import festival.repository.jdbc.EmployeeDBRepository;
import festival.service.UserService;

import java.io.IOException;
import java.net.ServerSocket;
import java.net.Socket;


public class Main {

    static void main(String[] args) throws IOException {
        EmployeeDBRepository employeeRepo = new EmployeeDBRepository();
        UserService userService = new UserService(employeeRepo);
        try(ServerSocket serverSocket = new ServerSocket(8080)){
            while(true){
                Socket socket = serverSocket.accept();
                new Thread(new ClientHandler(socket, userService)).start();

            }
        }
    }
}