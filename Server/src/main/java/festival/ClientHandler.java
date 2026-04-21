package festival;

import festival.info.GenericMessageWrapper;
import festival.info.LoginMessage;
import festival.info.UserMessage;
import festival.model.Employee;
import festival.service.UserService;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.Socket;

public class ClientHandler implements Runnable{
    private final Socket socket;
    private static final Logger logger = LogManager.getLogger(ClientHandler.class);
    private InputStream input;
    private OutputStream output;
    private final UserService userService;
    private Employee currentEmployee;

    public ClientHandler(Socket socket, UserService userService){
        this.socket = socket;
        this.userService = userService;
    }

    @Override
    public void run() {
        System.out.println("Client connected.");
        logger.info("Client connected to the server.");
        try {
            input = socket.getInputStream();
            output = socket.getOutputStream();
        }
        catch (IOException e){
            logger.error("Error while initializing input/output.", e);
        }
        try {
            while (true) {
                GenericMessageWrapper.GenericMessage request = GenericMessageWrapper.GenericMessage.parseDelimitedFrom(input);
                if (request == null) {
                    socket.close();
                    break;
                }
                GenericMessageWrapper.GenericMessage response;
                if (request.getType() == GenericMessageWrapper.MessageType.LOGIN) {
                    LoginMessage.LoginRequest login = request.getLoginRequest();
                    String username = login.getUsername();
                    String password = login.getPassword();
                    Employee employee = userService.login(username, password);
                    if (employee != null) {
                        currentEmployee = employee;
                        UserMessage.User protoUser = UserMessage.User.newBuilder()
                                .setUserId(employee.getId())
                                .setUsername(employee.getUsername())
                                .build();
                        response = GenericMessageWrapper.GenericMessage.newBuilder().setType(GenericMessageWrapper.MessageType.LOGIN_RESPONSE)
                                .setUser(protoUser)
                                .build();
                    } else
                        response = GenericMessageWrapper.GenericMessage.newBuilder().setType(GenericMessageWrapper.MessageType.LOGIN_RESPONSE)
                                .build();
                    response.writeDelimitedTo(output);
                }
            }
        }
        catch (IOException e){
            logger.error("Error encountered when reading/writing message!", e);
        }

    }
}
