package utils;

public class TestDataGenerator {

    public static String generateUsername() {
        return generateUsername("user_", 20);
    }

    public static String generateUpdatedUsername() {
        return generateUsername("upd_user_", 20);
    }

    public static String generateEmail() {
        return "test_user_" + System.currentTimeMillis() + "@mail.com";
    }

    public static String generateUpdatedEmail() {
        return "updated_user_" + System.currentTimeMillis() + "@mail.com";
    }

    private static String generateUsername(String prefix, int maxTotalLength) {
        int maxSuffixLength = maxTotalLength - prefix.length();
        String chars = "abcdefghijklmnopqrstuvwxyz0123456789_";
        StringBuilder suffix = new StringBuilder(Long.toString(System.currentTimeMillis(), 36));

        while (suffix.length() < maxSuffixLength) {
            int index = (int) (Math.random() * chars.length());
            suffix.append(chars.charAt(index));
        }

        return prefix + suffix.substring(0, maxSuffixLength);
    }
}
