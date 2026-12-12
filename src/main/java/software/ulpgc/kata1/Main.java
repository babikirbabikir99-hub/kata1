package software.ulpgc.kata1;

import java.time.LocalDate;

public class Main {
    public static void main(String[] args) {
        Person person = new Person("Ana", LocalDate.of(2004, 12, 15));
        LocalDate referenceDate = LocalDate.of(2026, 12, 12);
        int age = person.ageOn(referenceDate);

        System.out.println("Nombre: " + person.name());
        System.out.println("Fecha de nacimiento: " + person.birthDate());
        System.out.println("Edad: " + age + " años");
        LocalDate birthday = LocalDate.of(2026, 12, 15);
        int ageOnBirthday = person.ageOn(birthday);
        System.out.println("Edad el día del cumpleaños: " + ageOnBirthday + " años");
    }
}