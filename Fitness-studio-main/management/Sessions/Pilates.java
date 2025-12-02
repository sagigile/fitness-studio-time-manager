package management.Sessions;

import customers.Client;
import management.Instructor;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

public class Pilates implements Session {
    public final SessionType sessionType = SessionType.Pilates;
    public String sessionDateTime;
    public final ForumType forum;
    public final Instructor instructor;
    private final List<Client> registeredClients = new ArrayList<>();

    public Pilates(String date, ForumType forum, Instructor instructor) {
        this.sessionDateTime = date;
        this.forum = forum;
        this.instructor = instructor;
    }

    @Override
    public List<Client> getRegisteredClients() {
        return registeredClients;
    }

    @Override
    public void addRegisteredClients(Client client) {
        registeredClients.add(client);
    }

    @Override
    public SessionType getSessionType() {
        return sessionType;
    }

    @Override
    public String getSessionDate() {
        return sessionDateTime;
    }

    @Override
    public int getPrice() {
        return 60;
    }

    @Override
    public int getNumOfPar() {
        return registeredClients.size();
    }

    @Override
    public int getMaxPar() {
        return 30;
    }

    @Override
    public ForumType getForumType() {
        return forum;
    }

    @Override
    public Instructor getInstructor() {
        return instructor;
    }
}
