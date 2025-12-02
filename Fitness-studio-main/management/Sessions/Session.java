package management.Sessions;

import customers.Client;
import management.Instructor;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.List;

public interface Session {

    List<Client> getRegisteredClients();

    void addRegisteredClients(Client client);

    SessionType getSessionType();

    String getSessionDate();

    int getPrice();

    int getNumOfPar();

    int getMaxPar();

    ForumType getForumType();

    Instructor getInstructor();

}
