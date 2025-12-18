package helpers;

import models.User;

import java.util.UUID;

public class UserGenerator {

    public static User getRandomUser() {
        String email = generateEmail();
        String password = generatePassword();
        String name = generateName();

        return new User(email, password, name);
    }

    // Метод генерации уникального email
    public static String generateEmail() {
        return "test_" + UUID.randomUUID().toString().substring(0, 8) + "@example.com";
    }

    // Метод генерации пароля
    public static String generatePassword() {
        return "password_" + UUID.randomUUID().toString().substring(0, 6);
    }

    // Метод генерации имени
    public static String generateName() {
        return "User_" + UUID.randomUUID().toString().substring(0, 6);
    }
}