package org.example;

public class Main {
    public static void main(String[] args) {

        // Person testi
        Person person = new Person("John", "Doe", 20);
        System.out.println("İlk ad: " + person.getFirstName());
        System.out.println("Soyadı: " + person.getLastName());
        System.out.println("Yaş: " + person.getAge());
        System.out.println("Teen mi: " + person.isTeen());

        // Birden fazla instance
        Person person2 = new Person("Ayşe", "Yılmaz", 15,
                "ayse@mail.com", "İstanbul", "5551112233");
        System.out.println("İlk ad: " + person2.getFirstName());
        System.out.println("Teen mi: " + person2.isTeen());

        // Wall testi
        Wall wall = new Wall(5, 4);
        System.out.println("alan=" + wall.getArea());
        wall.setHeight(-1.5);
        System.out.println("genişlik=" + wall.getWidth());
        System.out.println("yükseklik=" + wall.getHeight());
        System.out.println("alan=" + wall.getArea());
    }
}