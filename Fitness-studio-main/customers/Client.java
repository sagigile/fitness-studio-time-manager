package customers;

import management.Sender;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

public class Client extends Person implements Sender {

    private final Person person;
    private final List<String> notifications = new ArrayList<>();

    public Client(Person person) {
        super(person.getName(), person.getMoney(), person.getGender(), person.getdateOfBirth());
        this.person = person;
    }


    public String getNotifications() {
        String nots = "[";
        for (int i =0 ; i < notifications.size(); i++){
            nots += notifications.get(i);
            if (i != notifications.size()-1) nots += ", ";
        }
        nots += "]";
        return nots;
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

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Client client = (Client) o;
        return Objects.equals(person, client.person);
    }


    @Override
    public void update(String message) {
        notifications.add(message);
    }
}

