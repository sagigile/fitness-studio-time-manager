package management;

import customers.*;
import management.Sessions.Session;

import java.util.ArrayList;
import java.util.List;

public class Gym {
    private static Gym instance;  // Single instance
    private String name;
    private Secretary secretary;
    private int balance;
    private List<Client> clients = new ArrayList<>();  // List of registered clients
    private List<Instructor> instructors = new ArrayList<>();
    private List<String> actionsHistory = new ArrayList<>();  // Logs actions performed by the secretary
    private CalculateTime calculateTime = CalculateTime.getInstance();
    private final List<Session> sessions = new ArrayList<>();

    private Gym() {
    }

    public static Gym getInstance() {
        if (instance == null) {
            instance = new Gym();
        }
        return instance;
    }

    public List<Client> getClients() {
        return clients;
    }

    public void addClients(Client client) {
        clients.add(client);
    }

    public List<Instructor> getInstructors() {
        return instructors;
    }

    public void addInstructors(Instructor instructor) {
        instructors.add(instructor);
    }

    public void addToActionHistory(String action) {
        actionsHistory.add(action);
    }

    public List<String> getActionsHistory() {
        return actionsHistory;
    }

    public List<Session> getSessions() {
        return sessions;
    }

    public void addToGymSessions(Session session) {
        sessions.add(session);
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setSecretary(Person person, int salary) {
        try {
            this.secretary.setCurrentSecretary(false);
        } catch (NullPointerException ignore) {
        }
        this.secretary = new Secretary(person, salary);
    }

    public int getBalance() {
        return balance;
    }

    public void setBalance(int balance) {
        this.balance = balance;
    }

    public Secretary getSecretary() {
        return secretary;
    }

    public String clientsData() {
        String data = "";
        for (Client client : clients) {
            data += "ID: " + client.getID() + " | Name: " + client.getName() + " | Gender: " + client.getGender() + " | Birthday: " + client.getdateOfBirth() + " | Age: " + calculateTime.calculateAge(client.getdateOfBirth()) + " | Balance: " + client.getMoney() + "\n";
        }
        return data;
    }

    public String employeesData() {
        String data = "";
        for (Instructor instructor : instructors) {
            String sessions = "";
            for (int i = 0; i < instructor.getQualifiedSessions().size(); i++) {
                sessions += instructor.getQualifiedSessions().get(i);
                if (i != instructor.getQualifiedSessions().size() - 1) {
                    sessions += ", ";
                }
            }
            data += "ID: " + instructor.getID() + " | Name: " + instructor.getName() + " | Gender: " + instructor.getGender() + " | Birthday: " + instructor.getdateOfBirth() + " | Age: " + calculateTime.calculateAge(instructor.getdateOfBirth()) + " | Balance: " + instructor.getMoney() + " | Role: Instructor | Salary per Hour: " + instructor.getHourlyRate() + " | Certified Classes: " + sessions + "\n";
        }
        data += "ID: " + secretary.getID() + " | Name: " + secretary.getName() + " | Gender: " + secretary.getGender() + " | Birthday: " + secretary.getdateOfBirth() + " | Age: " + calculateTime.calculateAge(secretary.getdateOfBirth()) + " | Balance: " + secretary.getMoney() + " | Role: Secretary | Salary per Month: " + secretary.getSalary() + "\n";
        return data;
    }

    public String sessionsData() {
        String data = "";
        for (Session session : sessions) {
            data += "\nSession Type: " + session.getSessionType() + " | Date: " + session.getSessionDate() + " | Forum: " + session.getForumType() + " | Instructor: " + session.getInstructor().getName() + " | Participants: " + session.getNumOfPar() + "/" + session.getMaxPar();
        }
        return data;
    }

    @Override
    public String toString() {
        return "Gym Name: CrossFit\n" +
                "Gym Secretary: ID: " + secretary.getID() + " | Name: " + secretary.getName() + " | Gender: " + secretary.getGender() + " | Birthday: " + secretary.getdateOfBirth() + " | Age: " + calculateTime.calculateAge(secretary.getdateOfBirth()) + " | Balance: " + secretary.getMoney() + " | Role: Secretary | Salary per Month: " + secretary.getSalary() + "\n" +
                "Gym Balance: -8410\n\n" +
                "Clients Data:\n" +
                clientsData() +"\n"+
                "Employees Data:\n" +
                employeesData() + "\n" +
                "Sessions Data:" +
                sessionsData();
    }
}
