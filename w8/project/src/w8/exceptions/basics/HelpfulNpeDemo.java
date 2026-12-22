package w8.exceptions.basics;

class Address {
    private final String city;

    Address(String city) {
        this.city = city;
    }

    String getCity() {
        return city;
    }
}

class Person {
    private Address address;                     // may be null

    Address getAddress() {
        return address;
    }
}

public class HelpfulNpeDemo {
    public static void main(String[] args) {
        Person p = new Person();
        String city = p.getAddress().getCity();  // NullPointerException with
        System.out.println(city);                // a precise message (Java 14+)
    }
}
