package utils;
import com.github.javafaker.Faker;

public class DataFakerUtil {
    private static final Faker faker = new Faker();

    public static String randomAlphaNumeric(int length) {
        return faker.lorem().characters(length);
    }

    public static String firstName() {
        return faker.name().firstName();
    }

    public static String lastName() {
        return faker.name().lastName();
    }

    public static String zipCode() {
        return faker.address().zipCode();
    }
}
