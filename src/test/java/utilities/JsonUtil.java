package utilities;

import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;

import api.payload.UserPayload;

public class JsonUtil {

    private static final String TEST_DATA_PATH = "src/test/resources/testdata.json";
    private static JsonNode rootNode;

    static {
        try {
            ObjectMapper mapper = new ObjectMapper();
            rootNode = mapper.readTree(new File(TEST_DATA_PATH));
        } catch (IOException e) {
            throw new RuntimeException("testdata.json load nahi hua: " + e.getMessage());
        }
    }

    public static List<UserPayload> getAllUsers() {
        List<UserPayload> users = new ArrayList<>();
        JsonNode usersNode = rootNode.get("users");
        ObjectMapper mapper = new ObjectMapper();
        try {
            for (JsonNode node : usersNode) {
                users.add(mapper.treeToValue(node, UserPayload.class));
            }
        } catch (Exception e) {
            throw new RuntimeException("Users parse nahi hue: " + e.getMessage());
        }
        return users;
    }

    // Ye naya method hai - iski wajah se error aa raha tha
    public static UserPayload getFirstUser() {
        return getAllUsers().get(0);
    }

    public static String getSearchProduct() {
        return rootNode.get("searchProduct").asText();
    }
    
    public static UserPayload getInvalidLoginUser() {
        JsonNode node = rootNode.get("invalidLogin");
        ObjectMapper mapper = new ObjectMapper();
        try {
            return mapper.treeToValue(node, UserPayload.class);
        } catch (Exception e) {
            throw new RuntimeException("Failed to parse invalid login data: " + e.getMessage());
        }
    }
    public static UserPayload getValidLoginUser() {
        JsonNode node = rootNode.get("validLogin");
        ObjectMapper mapper = new ObjectMapper();
        try {
            return mapper.treeToValue(node, UserPayload.class);
        } catch (Exception e) {
            throw new RuntimeException("Failed to parse valid login data: " + e.getMessage());
        }
    }
    public static UserPayload getUpdateData() {
        JsonNode node = rootNode.get("updateData");
        ObjectMapper mapper = new ObjectMapper();
        try {
            return mapper.treeToValue(node, UserPayload.class);
        } catch (Exception e) {
            throw new RuntimeException("Failed to parse update data: " + e.getMessage());
        }
    }
    
}