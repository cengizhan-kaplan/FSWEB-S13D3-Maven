package org.example;

public class Person {

    // Zorunlu instance variable'lar
    private String firstName;
    private String lastName;
    private int age;

    // Kendi eklediğimiz 3 instance variable
    private String email;
    private String city;
    private String phone;

    // Constructor 1: ad, soyad, yaş
    public Person(String firstName, String lastName, int age) {
        this.firstName = firstName;
        this.lastName = lastName;
        this.age = age;
    }

    // Constructor 2 (overloading + constructor chaining):
    // this(...) ile yukarıdaki constructor'ı çağırır
    public Person(String firstName, String lastName, int age,
                  String email, String city, String phone) {
        this(firstName, lastName, age);
        this.email = email;
        this.city = city;
        this.phone = phone;
    }

    public String getFirstName() {
        return firstName;
    }

    public String getLastName() {
        return lastName;
    }

    public int getAge() {
        return age;
    }

    // 13-19 yaş arası (13 ve 19 dahil) true, diğer durumlarda false
    public boolean isTeen() {
        return age >= 13 && age <= 19;
    }

    public String getEmail() {
        return email;
    }

    public String getCity() {
        return city;
    }

    public String getPhone() {
        return phone;
    }
}