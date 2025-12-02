package management;

import Exception.*;
import customers.Client;
import customers.Gender;
import customers.Person;
import management.Sessions.*;



import java.util.List;
import java.util.Objects;

public class Secretary extends Person{
    private final CalculateTime calculateTime = CalculateTime.getInstance();
    private final Person person;  // The secretary's details
    private int salary;
    private final Gym gym = Gym.getInstance();
    private boolean currentSecretary;


    public Secretary(Person person, int salary) {
        super(person);
        this.person = person;
        this.salary = salary;
        currentSecretary = true;
        gym.addToActionHistory("A new secretary has started working at the gym: " + person.getName());
    }

    // Get the name of the secretary
    public String getName() {
        return person.getName();
    }

    public void registerClientToLesson(Client c1, Session s1) {
        boolean register = true;
        if (!isCurrentSecretary()) throw new NullPointerException();
        if (s1.getRegisteredClients().contains(c1))
            throw new DuplicateClientException("Error: The client is already registered for this lesson");
        if (!gym.getClients().contains(c1))
            throw new ClientNotRegisteredException("Error: The client is not registered with the gym and cannot enroll in lessons");
        if (calculateTime.inTheFuture(s1.getSessionDate())) {
            gym.addToActionHistory("Failed registration: Session is not in the future");
            register = false;
        }
        if (s1.getForumType().equals(ForumType.Seniors) && calculateTime.calculateAge(c1.getdateOfBirth()) < 65) {
            gym.addToActionHistory("Failed registration: Client doesn't meet the age requirements for this session (Seniors)");
            register = false;
        }
        if ((s1.getForumType().equals(ForumType.Female) && c1.getGender().equals(Gender.Male)) ||
                (s1.getForumType().equals(ForumType.Male) && c1.getGender().equals(Gender.Female))) {
            gym.addToActionHistory("Failed registration: Client's gender doesn't match the session's gender requirements");
            register = false;
        }
        if (c1.getMoney() < s1.getPrice()) {
            gym.addToActionHistory("Failed registration: Client doesn't have enough balance");
            register = false;
        }
        if (s1.getNumOfPar() >= s1.getMaxPar()){
            gym.addToActionHistory("Failed registration: No available spots for session");
            register =false;
        }
        if (register) {
            c1.setMoney(c1.getMoney() - s1.getPrice());
            s1.addRegisteredClients(c1);
            gym.addToActionHistory("Registered client: " + c1.getName() + " to session: " + s1.getSessionType() + " on " + calculateTime.convertDateFormat1(s1.getSessionDate()) + " for price: " + s1.getPrice());
        }
    }

    public boolean isCurrentSecretary() {
        return currentSecretary;
    }

    public void setCurrentSecretary(boolean currentSecretary) {
        this.currentSecretary = currentSecretary;
    }

    // Register a new client
    public Client registerClient(Person person) throws InvalidAgeException, DuplicateClientException {
        int age = calculateTime.calculateAge(person.getdateOfBirth());
        // Validate age
        Client client = new Client(person);
        if (age < 18) {
            throw new InvalidAgeException("Error: Client must be at least 18 years old to register");
        }
        // Check for duplicate clients
        if (gym.getClients().contains(client)) {
            throw new DuplicateClientException("Error: The client is already registered");
        }
        // Register the client
        gym.addClients(client);

        // Log the action
        gym.addToActionHistory("Registered new client: " + client.getName());
        return client;
    }

    // Unregister an existing client
    public void unregisterClient(Client client) throws ClientNotRegisteredException {
        if (!gym.getClients().contains(client)) {
            throw new ClientNotRegisteredException("Error: Registration is required before attempting to unregister");
        }
        gym.getClients().remove(client);
        gym.addToActionHistory("Unregistered client: " + client.getName());
    }


    // Print the action history
    public void printActions() {
        for (String action : gym.getActionsHistory()) {
            System.out.println(action);
        }
    }

    public Instructor hireInstructor(Person person, int hourlyRate, List<SessionType> sessionTypes) {
        // Create a new gym.management.Instructor object
        Instructor instructor = new Instructor(person, hourlyRate, sessionTypes);
        gym.addInstructors(instructor);
        // Log the action
        gym.addToActionHistory("Hired new instructor: " + person.getName() + " with salary per hour: " + instructor.getHourlyRate());

        // Return the instructor
        return instructor;
    }


    public Session addSession(SessionType sessionType, String sessionDateTime, ForumType forum, Instructor instructor) {
        if (!instructor.canTeach(sessionType))
            throw new InstructorNotQualifiedException("Error: Instructor is not qualified to conduct this session type.");

        instructor.addSessionsCount();
        Session session = SessionFactory.createSession(sessionType, sessionDateTime, forum, instructor);
        gym.addToActionHistory("Created new session: " + sessionType + " on " + calculateTime.convertDateFormat1(sessionDateTime) + " with instructor: " + instructor.getName());
        gym.addToGymSessions(session);
        return session;
    }

    public int getSalary() {
        return salary;
    }

    public void paySalaries() {
        person.setMoney(person.getMoney() + salary);
        int totalPayment = salary;
        for (Instructor instructor : gym.getInstructors()) {
            instructor.setMoney(instructor.getMoney() + instructor.getHourlyRate()*instructor.getSessionsCount());
            totalPayment += instructor.getHourlyRate()*instructor.getSessionsCount();
        }
        gym.setBalance(gym.getBalance() - totalPayment);
        gym.addToActionHistory("Salaries have been paid to all employees");
    }

    public void notify(Session s4, String message) {
        for (Client client : s4.getRegisteredClients()){
            client.update(message);
        }
        gym.addToActionHistory("A message was sent to everyone registered for session "+s4.getSessionType()+" on "+calculateTime.convertDateFormat1(s4.getSessionDate())+" : "+message);
    }

    public void notify(String date, String message) {


        for (Session session : gym.getSessions()){
            if (Objects.equals(calculateTime.convertDateFormat3(session.getSessionDate()), date)){
                for (Client client : session.getRegisteredClients()){
                    client.update(message);
                }
            }
        }
        gym.addToActionHistory("A message was sent to everyone registered for a session on "+calculateTime.convertDateFormat2(date)+" : "+message);
    }

    public void notify(String message) {
        for (Client client : gym.getClients()){
            client.update(message);
        }
        gym.addToActionHistory("A message was sent to all gym clients: "+message);
    }

    @Override
    public int getID() {
        return person.getID();
    }

    @Override
    public int getMoney() {
        return person.getMoney();
    }

    @Override
    public void setMoney(int money) {
        person.setMoney(money);
    }
}
