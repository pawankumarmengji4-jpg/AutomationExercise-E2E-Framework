package utilities;

import net.datafaker.Faker;

public class FakerUtils {

    private static final Faker faker = new Faker();

    public static String getUniqueEmail() {
        return faker.internet().emailAddress().replace("@", System.currentTimeMillis() + "@");
    }
}