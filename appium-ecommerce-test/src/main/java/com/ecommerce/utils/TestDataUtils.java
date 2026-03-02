package com.ecommerce.utils;

import com.google.gson.Gson;
import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;

import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;

/**
 * Test Data Utility class for managing test data
 * Loads data from JSON files and provides helper methods
 */
public class TestDataUtils {

    private static final String TEST_DATA_PATH = "src/test/resources/testdata/";
    private static final Gson gson = new Gson();
    private static final Random random = new Random();

    /**
     * Load JSON data from file
     * 
     * @param fileName Name of JSON file (without path)
     * @return JsonObject with data
     */
    public static JsonObject loadTestData(String fileName) {
        try (FileReader reader = new FileReader(TEST_DATA_PATH + fileName)) {
            return gson.fromJson(reader, JsonObject.class);
        } catch (IOException e) {
            System.err.println("Failed to load test data: " + e.getMessage());
            return new JsonObject();
        }
    }

    /**
     * Get string value from JSON object
     * 
     * @param data JsonObject
     * @param key  Key to retrieve
     * @return String value or empty string
     */
    public static String getString(JsonObject data, String key) {
        JsonElement element = data.get(key);
        return element != null ? element.getAsString() : "";
    }

    /**
     * Get nested string value from JSON object
     * 
     * @param data JsonObject
     * @param path Dot-separated path (e.g., "user.credentials.email")
     * @return String value or empty string
     */
    public static String getNestedString(JsonObject data, String path) {
        String[] keys = path.split("\\.");
        JsonObject current = data;

        for (int i = 0; i < keys.length - 1; i++) {
            JsonElement element = current.get(keys[i]);
            if (element == null || !element.isJsonObject()) {
                return "";
            }
            current = element.getAsJsonObject();
        }

        return getString(current, keys[keys.length - 1]);
    }

    /**
     * Generate random email
     * 
     * @return Random email address
     */
    public static String generateRandomEmail() {
        String timestamp = String.valueOf(System.currentTimeMillis());
        return "testuser_" + timestamp + "@test.com";
    }

    /**
     * Generate random string
     * 
     * @param length Length of string
     * @return Random string
     */
    public static String generateRandomString(int length) {
        String chars = "ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789";
        StringBuilder sb = new StringBuilder(length);
        for (int i = 0; i < length; i++) {
            sb.append(chars.charAt(random.nextInt(chars.length())));
        }
        return sb.toString();
    }

    /**
     * Generate random number within range
     * 
     * @param min Minimum value
     * @param max Maximum value
     * @return Random number
     */
    public static int generateRandomNumber(int min, int max) {
        return random.nextInt(max - min + 1) + min;
    }

    /**
     * Generate random price
     * 
     * @return Random price string
     */
    public static String generateRandomPrice() {
        int price = generateRandomNumber(10000, 1000000);
        return String.valueOf(price);
    }

    /**
     * Generate random product title
     * 
     * @return Random product title
     */
    public static String generateRandomProductTitle() {
        String[] prefixes = { "Premium", "Basic", "Pro", "Deluxe", "Standard" };
        String[] products = { "Widget", "Gadget", "Device", "Item", "Product" };
        return prefixes[random.nextInt(prefixes.length)] + " " +
                products[random.nextInt(products.length)] + " " +
                generateRandomString(5);
    }

    /**
     * Get test data for login
     * 
     * @return Object array for TestNG DataProvider
     */
    public static Object[][] getLoginTestData() {
        JsonObject data = loadTestData("login_data.json");
        JsonArray testCases = data.getAsJsonArray("testCases");

        List<Object[]> dataList = new ArrayList<>();
        for (JsonElement element : testCases) {
            JsonObject testCase = element.getAsJsonObject();
            dataList.add(new Object[] {
                    getString(testCase, "email"),
                    getString(testCase, "password"),
                    getString(testCase, "expectedResult"),
                    getString(testCase, "description")
            });
        }

        return dataList.toArray(new Object[0][]);
    }

    /**
     * Get valid user credentials
     * 
     * @return JsonObject with email and password
     */
    public static JsonObject getValidUserCredentials() {
        JsonObject data = loadTestData("login_data.json");
        return data.getAsJsonObject("validUser");
    }

    /**
     * Get valid seller credentials
     * 
     * @return JsonObject with email and password
     */
    public static JsonObject getValidSellerCredentials() {
        JsonObject data = loadTestData("login_data.json");
        return data.getAsJsonObject("validSeller");
    }

    /**
     * Get product test data
     * 
     * @return Object array for TestNG DataProvider
     */
    public static Object[][] getProductTestData() {
        JsonObject data = loadTestData("product_data.json");
        JsonArray products = data.getAsJsonArray("products");

        List<Object[]> dataList = new ArrayList<>();
        for (JsonElement element : products) {
            JsonObject product = element.getAsJsonObject();
            dataList.add(new Object[] {
                    getString(product, "title"),
                    getString(product, "description"),
                    getString(product, "price"),
                    getString(product, "stock"),
                    getString(product, "discount")
            });
        }

        return dataList.toArray(new Object[0][]);
    }
}
