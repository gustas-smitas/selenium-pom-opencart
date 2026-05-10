package utils;

import net.datafaker.Faker;
import net.datafaker.providers.base.Internet;

public class Fakers {

    private Fakers() {}

    public static String createFakeEmail() {
        return new Faker().internet().emailAddress();
    }

    public static String createFakeFirstName() {
        return new Faker().name().firstName();
    }

    public static String createFakeLastName() {
        return new Faker().name().lastName();
    }
}
