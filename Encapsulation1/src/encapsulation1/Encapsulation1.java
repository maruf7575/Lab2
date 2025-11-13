
package encapsulation1;
class Person {
  private String name;
  private int age;
  private String country;

  public String getName() {
    return name;
  }

  public void setName(String name) {
    this.name = name;
  }

  public int getAge() {
    return age;
  }

  public void setAge(int age) {
    this.age = age;
  }

  public String getCountry() {
    return country;
  }

  public void setCountry(String country) {
    this.country = country;
  }
}

public class Encapsulation1 {

   
    public static void main(String[] args) {
         Person person = new Person();

        // Set values
        person.setName("Arthfael Viktorija");
        person.setAge(25);
        person.setCountry("USA");

        // Print values
        System.out.println("Name: " + person.getName());
        System.out.println("Age: " + person.getAge());
        System.out.println("Country: " + person.getCountry());
    }
    
}
