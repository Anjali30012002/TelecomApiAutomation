
package com.telecom.api.tests;
import org.testng.annotations.Listeners;
import com.telecom.api.tests.ExtentReportListener;
import io.restassured.RestAssured;
import io.restassured.response.Response;
import org.testng.Assert;
import org.testng.annotations.Test;
@Listeners(ExtentReportListener.class)

public class ContactListApiTest {

    // Application base URL
    private static final String BASE_URL =
            "https://thinking-tester-contact-list.herokuapp.com";

    // Test data
    private static String email;
    private static final String password = "Test@12345";

    // Data shared by the next test cases
    private static String token;
    private static String contactId;

    @Test(priority = 1)
    public void registerUser() {

        // Generate a unique email for every execution
        email = "anjali.qa." + System.currentTimeMillis()
                + "@example.com";

        // Prepare request body
        String requestBody = "{"
                + "\"firstName\":\"Test\","
                + "\"lastName\":\"User\","
                + "\"email\":\"" + email + "\","
                + "\"password\":\"" + password + "\""
                + "}";

        // Send POST request

        Response response =
                RestAssured.given()
                        .baseUri(BASE_URL)
                        .header("Content-Type", "application/json")
                        .body(requestBody)
                        .when()
                        .post("/users");

// Add API details to Extent HTML Report
        logApiDetails("POST", "/users", response);

        System.out.println("TC01 - Register User");
        System.out.println("Status Code: " + response.getStatusCode());


        // Print response information without exposing token
        System.out.println("TC01 - Register User");
        System.out.println("Status Code: "
                + response.getStatusCode());
        System.out.println("Registered Email: " + email);

        // Validate status code
        Assert.assertEquals(
                response.getStatusCode(),
                201,
                "User registration should return 201 Created"
        );

        // Validate response body
        Assert.assertFalse(
                response.asString().isEmpty(),
                "Response body should not be empty"
        );

        // Extract authentication token
        token = response.jsonPath().getString("token");

        // Validate token
        Assert.assertNotNull(
                token,
                "Registration response should contain a token"
        );

        Assert.assertFalse(
                token.trim().isEmpty(),
                "Authentication token should not be empty"
        );

        System.out.println("TC01 Result: Registration successful");
    }
        @Test(priority = 2, dependsOnMethods = "registerUser")
        public void getUserProfile() {

            Response response =
                    RestAssured.given()
                            .baseUri(BASE_URL)
                            .header("Authorization", "Bearer " + token)
                            .header("Content-Type", "application/json")
                            .when()
                            .get("/users/me");
            logApiDetails("GET", "/users/me", response);

            System.out.println("\nTC02 - Get User Profile");
            System.out.println("Status Code: " + response.getStatusCode());
            System.out.println("Response Body: " + response.asString());

            // Validate HTTP status
            Assert.assertEquals(
                    response.getStatusCode(),
                    200,
                    "Get user profile should return 200 OK"
            );

            // Validate profile information
            Assert.assertEquals(
                    response.jsonPath().getString("email"),
                    email,
                    "Registered email should match profile email"
            );

            Assert.assertEquals(
                    response.jsonPath().getString("firstName"),
                    "Test",
                    "First name should match"
            );

            System.out.println("TC02 Result: User profile retrieved successfully");
        }


    @Test(priority = 3, dependsOnMethods = "getUserProfile")
    public void updateUser() {

        String requestBody = "{"
                + "\"firstName\":\"Anjali\","
                + "\"lastName\":\"QAUpdated\""
                + "}";

        Response response =
                RestAssured.given()
                        .baseUri(BASE_URL)
                        .header("Authorization", "Bearer " + token)
                        .header("Content-Type", "application/json")
                        .body(requestBody)
                        .when()
                        .patch("/users/me");
        logApiDetails("PATCH", "/users/me", response);

        System.out.println("\nTC03 - Update User Profile");
        System.out.println("Status Code: " + response.getStatusCode());
        System.out.println("Response Body: " + response.asString());

        Assert.assertEquals(
                response.getStatusCode(),
                200,
                "Update user profile should return 200 OK"
        );

        Assert.assertEquals(
                response.jsonPath().getString("firstName"),
                "Anjali",
                "First name should be updated"
        );

        Assert.assertEquals(
                response.jsonPath().getString("lastName"),
                "QAUpdated",
                "Last name should be updated"
        );

        System.out.println("TC03 Result: User profile updated successfully");
    }

    @Test(priority = 4, dependsOnMethods = "updateUser")
    public void loginUser() {

        String requestBody = "{"
                + "\"email\":\"" + email + "\","
                + "\"password\":\"" + password + "\""
                + "}";

        Response response =
                RestAssured.given()
                        .baseUri(BASE_URL)
                        .header("Content-Type", "application/json")
                        .body(requestBody)
                        .when()
                        .post("/users/login");
        logApiDetails("POST", "/users/login", response);

        System.out.println("\nTC04 - Login User");
        System.out.println("Status Code: " + response.getStatusCode());
        System.out.println("Response Body: " + response.asString());

        Assert.assertEquals(
                response.getStatusCode(),
                200,
                "Login should return 200 OK"
        );

        String loginToken = response.jsonPath().getString("token");

        Assert.assertNotNull(
                loginToken,
                "Login response should contain an authentication token"
        );

        Assert.assertFalse(
                loginToken.trim().isEmpty(),
                "Login token should not be empty"
        );

        token = loginToken;

        System.out.println("TC04 Result: Login successful");
        System.out.println("Authentication token generated successfully");
    }

    @Test(priority = 5, dependsOnMethods = "loginUser")
    public void addContact() {

        String requestBody = "{"
                + "\"firstName\":\"Rahul\","
                + "\"lastName\":\"Sharma\","
                + "\"birthdate\":\"1995-05-15\","
                + "\"email\":\"rahul.sharma@example.com\","
                + "\"phone\":\"8005551234\","
                + "\"street1\":\"123 Main Street\","
                + "\"street2\":\"Apartment 4B\","
                + "\"city\":\"Bengaluru\","
                + "\"stateProvince\":\"Karnataka\","
                + "\"postalCode\":\"560001\","
                + "\"country\":\"India\""
                + "}";

        Response response =
                RestAssured.given()
                        .baseUri(BASE_URL)
                        .header("Authorization", "Bearer " + token)
                        .header("Content-Type", "application/json")
                        .body(requestBody)
                        .when()
                        .post("/contacts");
        logApiDetails("POST", "/contacts", response);

        System.out.println("\nTC05 - Add Contact");
        System.out.println("Status Code: " + response.getStatusCode());
        System.out.println("Response Body: " + response.asString());

        Assert.assertEquals(
                response.getStatusCode(),
                201,
                "Add contact should return 201 Created"
        );

        contactId = response.jsonPath().getString("_id");

        Assert.assertNotNull(
                contactId,
                "Contact ID should be generated"
        );

        Assert.assertFalse(
                contactId.trim().isEmpty(),
                "Contact ID should not be empty"
        );

        Assert.assertEquals(
                response.jsonPath().getString("firstName"),
                "Rahul",
                "Contact first name should match"
        );

        Assert.assertEquals(
                response.jsonPath().getString("lastName"),
                "Sharma",
                "Contact last name should match"
        );

        System.out.println("Generated Contact ID: " + contactId);
        System.out.println("TC05 Result: Contact added successfully");
    }

    @Test(priority = 6, dependsOnMethods = "addContact")
    public void getContactList() {

        Response response =
                RestAssured.given()
                        .baseUri(BASE_URL)
                        .header("Authorization", "Bearer " + token)
                        .header("Content-Type", "application/json")
                        .when()
                        .get("/contacts");
        logApiDetails("GET", "/contacts", response);

        System.out.println("\nTC06 - Get Contact List");
        System.out.println("Status Code: " + response.getStatusCode());
        System.out.println("Response Body: " + response.asString());

        Assert.assertEquals(
                response.getStatusCode(),
                200,
                "Get contact list should return 200 OK"
        );

        Assert.assertNotNull(
                response.jsonPath().getList("_id"),
                "Contact list should be returned"
        );

        Assert.assertTrue(
                response.jsonPath().getList("_id").contains(contactId),
                "Newly created contact should be present in the contact list"
        );

        System.out.println("TC06 Result: Contact list retrieved successfully");
        System.out.println("Verified Contact ID: " + contactId);
    }

    @Test(priority = 7, dependsOnMethods = "getContactList")
    public void getContactById() {

        Assert.assertNotNull(
                contactId,
                "Contact ID must be available from TC05"
        );

        Response response =
                RestAssured.given()
                        .baseUri(BASE_URL)
                        .header("Authorization", "Bearer " + token)
                        .header("Content-Type", "application/json")
                        .when()
                        .get("/contacts/" + contactId);
        logApiDetails("GET", "/contacts/" + contactId, response);

        System.out.println("\nTC07 - Get Contact By ID");
        System.out.println("Contact ID: " + contactId);
        System.out.println("Status Code: " + response.getStatusCode());
        System.out.println("Response Body: " + response.asString());

        Assert.assertEquals(
                response.getStatusCode(),
                200,
                "Get contact by ID should return 200 OK"
        );

        Assert.assertEquals(
                response.jsonPath().getString("_id"),
                contactId,
                "Returned contact ID should match the requested ID"
        );

        Assert.assertEquals(
                response.jsonPath().getString("firstName"),
                "Rahul",
                "Contact first name should match"
        );

        Assert.assertEquals(
                response.jsonPath().getString("lastName"),
                "Sharma",
                "Contact last name should match"
        );

        System.out.println("TC07 Result: Contact retrieved successfully by ID");
    }

    @Test(priority = 8, dependsOnMethods = "getContactById")
    public void updateFullContact() {

        String requestBody = "{"
                + "\"firstName\":\"RahulUpdated\","
                + "\"lastName\":\"SharmaUpdated\","
                + "\"birthdate\":\"1996-08-20\","
                + "\"email\":\"rahul.updated@example.com\","
                + "\"phone\":\"8005556789\","
                + "\"street1\":\"456 Park Street\","
                + "\"street2\":\"Floor 2\","
                + "\"city\":\"Mysuru\","
                + "\"stateProvince\":\"Karnataka\","
                + "\"postalCode\":\"570001\","
                + "\"country\":\"India\""
                + "}";

        Response response =
                RestAssured.given()
                        .baseUri(BASE_URL)
                        .header("Authorization", "Bearer " + token)
                        .header("Content-Type", "application/json")
                        .body(requestBody)
                        .when()
                        .put("/contacts/" + contactId);
        logApiDetails("PUT", "/contacts/" + contactId, response);

        System.out.println("\nTC08 - Update Full Contact");
        System.out.println("Contact ID: " + contactId);
        System.out.println("Status Code: " + response.getStatusCode());
        System.out.println("Response Body: " + response.asString());

        Assert.assertEquals(
                response.getStatusCode(),
                200,
                "Update full contact should return 200 OK"
        );

        Assert.assertEquals(
                response.jsonPath().getString("_id"),
                contactId,
                "Contact ID should remain the same"
        );

        Assert.assertEquals(
                response.jsonPath().getString("firstName"),
                "RahulUpdated",
                "First name should be updated"
        );

        Assert.assertEquals(
                response.jsonPath().getString("lastName"),
                "SharmaUpdated",
                "Last name should be updated"
        );

        Assert.assertEquals(
                response.jsonPath().getString("city"),
                "Mysuru",
                "City should be updated"
        );

        System.out.println("TC08 Result: Full contact updated successfully");
    }

    @Test(priority = 9, dependsOnMethods = "updateFullContact")
    public void updatePartialContact() {

        String requestBody = "{"
                + "\"firstName\":\"RahulPatched\","
                + "\"city\":\"Bengaluru\""
                + "}";

        Response response =
                RestAssured.given()
                        .baseUri(BASE_URL)
                        .header("Authorization", "Bearer " + token)
                        .header("Content-Type", "application/json")
                        .body(requestBody)
                        .when()
                        .patch("/contacts/" + contactId);
        logApiDetails("PATCH", "/contacts/" + contactId, response);

        System.out.println("\nTC09 - Update Partial Contact");
        System.out.println("Contact ID: " + contactId);
        System.out.println("Status Code: " + response.getStatusCode());
        System.out.println("Response Body: " + response.asString());

        Assert.assertEquals(
                response.getStatusCode(),
                200,
                "Update partial contact should return 200 OK"
        );

        Assert.assertEquals(
                response.jsonPath().getString("_id"),
                contactId,
                "Contact ID should remain unchanged"
        );

        Assert.assertEquals(
                response.jsonPath().getString("firstName"),
                "RahulPatched",
                "First name should be updated"
        );

        Assert.assertEquals(
                response.jsonPath().getString("city"),
                "Bengaluru",
                "City should be updated"
        );

        Assert.assertEquals(
                response.jsonPath().getString("lastName"),
                "SharmaUpdated",
                "Last name should remain unchanged"
        );

        System.out.println("TC09 Result: Partial contact updated successfully");
    }

    @Test(priority = 10, dependsOnMethods = "updatePartialContact")
    public void logoutUser() {

        Response response =
                RestAssured.given()
                        .baseUri(BASE_URL)
                        .header("Authorization", "Bearer " + token)
                        .header("Content-Type", "application/json")
                        .when()
                        .post("/users/logout");
        logApiDetails("POST", "/users/logout", response);

        System.out.println("\nTC10 - Logout User");
        System.out.println("Status Code: " + response.getStatusCode());
        System.out.println("Response Body: " + response.asString());

        Assert.assertEquals(
                response.getStatusCode(),
                200,
                "Logout should return 200 OK"
        );

        System.out.println("TC10 Result: User logged out successfully");
    }





    private void logApiDetails(String method, String endpoint, Response response) {

        String responseBody = response.asString();

        // Mask JWT token only when the response contains a token
        if (responseBody != null && !responseBody.trim().isEmpty()) {

            responseBody = responseBody.replaceAll(
                    "(\"token\"\\s*:\\s*\")[^\"]+(\")",
                    "$1[REDACTED]$2"
            );

        } else {
            responseBody = "Empty Response Body";
        }

        ExtentReportListener.log("HTTP Method: " + method);
        ExtentReportListener.log("API Endpoint: " + endpoint);
        ExtentReportListener.log(
                "Response Status Code: " + response.getStatusCode()
        );
        ExtentReportListener.log("Response Body: " + responseBody);
    }





}
