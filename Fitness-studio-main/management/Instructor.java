package management;

import customers.Person;
import management.Sessions.SessionType;

import java.util.List;

public class Instructor extends Person {
    private final int hourlyRate;  // Hourly rate for the instructor
    private final List<SessionType> qualifiedSessions;  // Sessions the instructor can teach
    private int sessionsCount;
    private Person person;

    public Instructor(Person person, int hourlyRate, List<SessionType> qualifiedSessions) {
        super(person.getName(), person.getMoney(), person.getGender(), person.getdateOfBirth());
        this.hourlyRate = hourlyRate;
        this.qualifiedSessions = qualifiedSessions;
        this.person = person;
    }

    @Override
    public int getID() {
        return person.getID();
    }

    // Getter for hourly rate
    public int getHourlyRate() {
        return hourlyRate;
    }

    // Getter for qualified sessions
    public List<SessionType> getQualifiedSessions() {
        return qualifiedSessions;
    }

    // Check if instructor can teach a particular session type
    public boolean canTeach(SessionType type) {
        return qualifiedSessions.contains(type);
    }

    public int getSessionsCount() {
        return sessionsCount;
    }

    public void addSessionsCount() {
        sessionsCount++;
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
