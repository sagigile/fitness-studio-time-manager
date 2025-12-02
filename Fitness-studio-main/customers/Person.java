package customers;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

public class Person {
    public final String name;
    public int money;
    public String dateOfBirth;
    private final Gender gender; // Ensure customers.Gender is a valid enum or class
    private final int ID;
    private static int nextID = 1111;

    public Person(String name, int money, Gender gender, String dateOfBirth) { // Ensure customers.Gender is a valid enum or class
        this.name = name;
        this.money = money;
        this.dateOfBirth = dateOfBirth;
        this.gender = gender;
        this.ID = nextID++;
    }

    public Person(Person person) {
        this.name = person.getName();
        this.money = person.getMoney();
        this.dateOfBirth = person.getdateOfBirth();
        this.gender = person.getGender();
        this.ID = person.getID();
    }

    public int getID() {
        return ID;
    }

    public void setMoney(int money) {
        this.money = money;
    }

    public String getdateOfBirth() {
        return dateOfBirth;
    }


    public String getName() {
        return name;
    }


    public int getMoney() {
        return money;
    }



    public Gender getGender() { // Ensure customers.Gender is a valid enum or class
        return gender;
    }


}







