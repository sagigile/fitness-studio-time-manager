package management.Sessions;


import management.Instructor;

public class SessionFactory {
    public static Session createSession(SessionType sessionType, String date, ForumType forum, Instructor instructor) {
        return switch (sessionType) {
            case Ninja -> new Ninja(date, forum, instructor);
            case Pilates -> new Pilates(date, forum, instructor);
            case MachinePilates -> new MachinePilates(date, forum, instructor);
            case ThaiBoxing -> new ThaiBoxing(date, forum, instructor);
        };
    }
}
