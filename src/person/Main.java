package person;

public class Main {
  public static void main(String[] args) {
    Person person = new Person();
    person.setFirstname("John");
    person.setLastname("Doe");
    person.setAge(30);
    person.setPhoneNumber("123-456-7890");
    person.setEmail("jdoe@example.com");
    person.setCity("New York");

    System.out.println("First Name: " + person.getFirstname());
    System.out.println("Last Name: " + person.getLastname());
    System.out.println("Age: " + person.getAge());
    System.out.println("Phone Number: " + person.getPhoneNumber());
    System.out.println("Email: " + person.getEmail());
    System.out.println("City: " + person.getCity());
  }

}
