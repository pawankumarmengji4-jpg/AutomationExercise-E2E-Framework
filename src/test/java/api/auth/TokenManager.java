package api.auth;

public class TokenManager {

    private static String token;

    public static void setToken(String newToken) {
        token = newToken;
    }

    public static String getToken() {
        return token;
    }

    public static boolean hasToken() {
        return token != null && !token.isEmpty();
    }

    public static void clearToken() {
        token = null;
    }
}