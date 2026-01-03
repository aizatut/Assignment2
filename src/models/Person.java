package models;

public class Person implements Payable, Comparable<Person> {

    protected static int id_gen = 1;
    protected final int id;
    protected String name;
    protected String surname;

    public Person() {
        id = id_gen++;
    }

    public Person(String name, String surname) {
        this();
        this.name = name;
        this.surname = surname;
    }

    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getSurname() {
        return surname;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setSurname(String surname) {
        this.surname = surname;
    }

    public String getPosition() {
        return "Student";
    }

    @Override
    public double getPaymentAmount() {
        return 0;
    }

    @Override
    public int compareTo(Person another) {
        if (this.getPaymentAmount() > another.getPaymentAmount()) {
            return 1;
        }
        if (this.getPaymentAmount() < another.getPaymentAmount()) {
            return -1;
        }
        return 0;
    }

    @Override
    public String toString() {
        return id + ". " + name + " " + surname;
    }
}

