package festival.webSocket;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.jspecify.annotations.NonNull;
import org.springframework.stereotype.Component;
import org.springframework.web.socket.CloseStatus;
import org.springframework.web.socket.TextMessage;
import org.springframework.web.socket.WebSocketSession;
import org.springframework.web.socket.handler.TextWebSocketHandler;

import java.io.IOException;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

@Component
public class MyWebSocketHandler extends TextWebSocketHandler {
    private final List<WebSocketSession> sessions = new CopyOnWriteArrayList<>();
    private final static Logger logger = LogManager.getLogger(MyWebSocketHandler.class);

    @Override
    public void afterConnectionEstablished(@NonNull WebSocketSession session){
        sessions.add(session);
    }

    @Override
    public void afterConnectionClosed(@NonNull WebSocketSession session, CloseStatus status){
        sessions.remove(session);
    }

    public void notifyClients(){
        for (WebSocketSession session : sessions){
            try{
                session.sendMessage(new TextMessage("Performances-updated"));
            }catch (IOException e){
                logger.warn(e);
            }
        }
    }
}
