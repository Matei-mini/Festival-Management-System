package festival;

import festival.info.*;
import festival.model.Employee;
import festival.model.Performance;
import festival.service.PerformanceService;
import festival.service.TicketService;
import festival.service.UserService;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.Socket;
import java.util.List;

public class ClientHandler implements Runnable{
    private final Socket socket;
    private static final Logger logger = LogManager.getLogger(ClientHandler.class);
    private InputStream input;
    private OutputStream output;
    private final UserService userService;
    private final PerformanceService performanceService;
    private final TicketService ticketService;
    private Employee currentEmployee;

    public ClientHandler(Socket socket, UserService userService, PerformanceService performanceService, TicketService ticketService){
        this.socket = socket;
        this.userService = userService;
        this.performanceService = performanceService;
        this.ticketService = ticketService;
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
                else
                    if(request.getType() == GenericMessageWrapper.MessageType.GET_ALL){
                        List<Performance> performances = performanceService.getAllPerformances();
                        PerformanceListMessage.PerformanceList.Builder performanceListProto = PerformanceListMessage.PerformanceList.newBuilder();
                        for(Performance p : performances){
                            PerformanceMessage.Performance performance = PerformanceMessage.Performance.newBuilder()
                                    .setId(p.getId())
                                    .setArtistName(p.getArtist().getName())
                                    .setDateTime(p.getDate().toString())
                                    .setLocation(p.getLocation())
                                    .setAvailableSeats(p.getTotalSeats()-p.getSoldSeats())
                                    .setSoldSeats(p.getSoldSeats())
                                    .build();

                            performanceListProto.addPerformances(performance);
                        }
                        response = GenericMessageWrapper.GenericMessage.newBuilder()
                                .setType(GenericMessageWrapper.MessageType.GET_ALL_RESPONSE)
                                .setPerformances(performanceListProto)
                                .build();
                        response.writeDelimitedTo(output);
                    }
                    else
                        if(request.getType() == GenericMessageWrapper.MessageType.SEARCH){
                            SearchMessage.SearchRequest searchRequest = request.getSearchRequest();
                            String date = searchRequest.getDate();
                            List<Performance> performances = performanceService.getPerformancesByDate(date);
                            PerformanceListMessage.PerformanceList.Builder performanceListProto = PerformanceListMessage.PerformanceList.newBuilder();
                            for(Performance p : performances){
                                PerformanceMessage.Performance performance = PerformanceMessage.Performance.newBuilder()
                                        .setId(p.getId())
                                        .setArtistName(p.getArtist().getName())
                                        .setDateTime(p.getTime().toString())
                                        .setLocation(p.getLocation())
                                        .setAvailableSeats(p.getTotalSeats()-p.getSoldSeats())
                                        .setSoldSeats(p.getSoldSeats())
                                        .build();

                                performanceListProto.addPerformances(performance);
                            }
                            response = GenericMessageWrapper.GenericMessage.newBuilder()
                                    .setType(GenericMessageWrapper.MessageType.SEARCH_RESPONSE)
                                    .setPerformances(performanceListProto)
                                    .build();
                            response.writeDelimitedTo(output);
                        }
                        else
                            if(request.getType() == GenericMessageWrapper.MessageType.PURCHASE){
                                PurchaseMessage.PurchaseRequest purchaseRequest = request.getPurchaseRequest();
                                int performanceId = purchaseRequest.getPerformanceId();
                                String buyerName = purchaseRequest.getBuyerName();
                                int seats = purchaseRequest.getSeats();
                                boolean success = ticketService.purchase(currentEmployee, performanceId, buyerName, seats);
                                PurchaseResponseMessage.PurchaseResponse purchaseResponse = PurchaseResponseMessage.PurchaseResponse.newBuilder()
                                        .setSuccess(success)
                                        .setMessage(success ? "Purchase successful" : "Not enough seats or performance not found.")
                                        .build();
                                response = GenericMessageWrapper.GenericMessage.newBuilder()
                                        .setType(GenericMessageWrapper.MessageType.PURCHASE_RESPONSE)
                                        .setPurchaseResponse(purchaseResponse)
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
