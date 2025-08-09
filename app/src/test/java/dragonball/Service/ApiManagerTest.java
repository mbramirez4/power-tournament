package dragonball.Service;

import com.google.gson.JsonObject;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.net.http.HttpResponse;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class ApiManagerTest {

    private ApiManager apiManager;
    private final String testApiUrl = "https://api.example.com/test";

    @Mock
    private HttpResponse<String> mockHttpResponse;

    @BeforeEach
    void setUp() {
        apiManager = new ApiManager(testApiUrl);
    }

    @Test
    void testConstructor() {
        ApiManager manager = new ApiManager(testApiUrl);
        
        assertNotNull(manager);
    }

    @Test
    void testConstructorWithNullUrl() {
        ApiManager manager = new ApiManager(null);
        assertNotNull(manager);
    }

    @Test
    void testConstructorWithEmptyUrl() {
        ApiManager manager = new ApiManager("");
        assertNotNull(manager);
    }

    @Test
    void testParseResponseWithValidJson() {
        String validJson = "{\"name\":\"Goku\",\"ki\":9000}";
        
        when(mockHttpResponse.body()).thenReturn(validJson);
        
        JsonObject result = apiManager.parseResponse(mockHttpResponse);
        
        // Verify the result
        assertNotNull(result);
        assertEquals("Goku", result.get("name").getAsString());
        assertEquals(9000, result.get("ki").getAsInt());
    }

    @Test
    void testParseResponseWithInvalidJson() {
        String invalidJson = "{invalid json}";
        
        when(mockHttpResponse.body()).thenReturn(invalidJson);
        
        JsonObject result = apiManager.parseResponse(mockHttpResponse);
        
        assertNull(result);
    }

    @Test
    void testParseResponseWithEmptyJson() {
        String emptyJson = "";
        
        when(mockHttpResponse.body()).thenReturn(emptyJson);
        
        JsonObject result = apiManager.parseResponse(mockHttpResponse);
        
        assertNull(result);
    }

    @Test
    void testParseResponseWithNullJson() {
        when(mockHttpResponse.body()).thenReturn(null);
        
        JsonObject result = apiManager.parseResponse(mockHttpResponse);
        
        assertNull(result);
    }

    @Test
    void testParseResponseWithComplexJson() {
        // Test parsing a complex JSON response
        String complexJson = """
            {
                "character": {
                    "name": "Vegeta",
                    "ki": 8500,
                    "race": "Saiyan"
                }
            }
            """;
        
        // Mock the HTTP response
        when(mockHttpResponse.body()).thenReturn(complexJson);
        
        // Test the parseResponse method
        JsonObject result = apiManager.parseResponse(mockHttpResponse);
        
        // Verify the result
        assertNotNull(result);
        assertTrue(result.has("character"));
        
        JsonObject character = result.getAsJsonObject("character");
        assertEquals("Vegeta", character.get("name").getAsString());
        assertEquals(8500, character.get("ki").getAsInt());
        assertEquals("Saiyan", character.get("race").getAsString());
    }

    @Test
    void testParseResponseWithArrayJson() {
        // Test parsing a JSON array response
        String arrayJson = "[{\"id\":1,\"name\":\"Goku\"},{\"id\":2,\"name\":\"Vegeta\"}]";
        
        // Mock the HTTP response
        when(mockHttpResponse.body()).thenReturn(arrayJson);
        
        // Test the parseResponse method
        JsonObject result = apiManager.parseResponse(mockHttpResponse);
        
        // Verify that null is returned when JSON is an array (not an object)
        assertNull(result);
    }

    @Test
    void testParseResponseWithNumberJson() {
        // Test parsing a JSON number response
        String numberJson = "42";
        
        // Mock the HTTP response
        when(mockHttpResponse.body()).thenReturn(numberJson);
        
        // Test the parseResponse method
        JsonObject result = apiManager.parseResponse(mockHttpResponse);
        
        // Verify that null is returned when JSON is a number (not an object)
        assertNull(result);
    }

    @Test
    void testParseResponseWithStringJson() {
        // Test parsing a JSON string response
        String stringJson = "\"Hello World\"";
        
        // Mock the HTTP response
        when(mockHttpResponse.body()).thenReturn(stringJson);
        
        // Test the parseResponse method
        JsonObject result = apiManager.parseResponse(mockHttpResponse);
        
        // Verify that null is returned when JSON is a string (not an object)
        assertNull(result);
    }

    @Test
    void testParseResponseWithBooleanJson() {
        // Test parsing a JSON boolean response
        String booleanJson = "true";
        
        // Mock the HTTP response
        when(mockHttpResponse.body()).thenReturn(booleanJson);
        
        // Test the parseResponse method
        JsonObject result = apiManager.parseResponse(mockHttpResponse);
        
        // Verify that null is returned when JSON is a boolean (not an object)
        assertNull(result);
    }

    @Test
    void testParseResponseWithNestedObjects() {
        // Test parsing JSON with deeply nested objects
        String nestedJson = """
            {
                "level1": {
                    "level2": {
                        "level3": {
                            "value": "deep"
                        }
                    }
                }
            }
            """;
        
        // Mock the HTTP response
        when(mockHttpResponse.body()).thenReturn(nestedJson);
        
        // Test the parseResponse method
        JsonObject result = apiManager.parseResponse(mockHttpResponse);
        
        // Verify the result
        assertNotNull(result);
        assertTrue(result.has("level1"));
        
        JsonObject level1 = result.getAsJsonObject("level1");
        JsonObject level2 = level1.getAsJsonObject("level2");
        JsonObject level3 = level2.getAsJsonObject("level3");
        
        assertEquals("deep", level3.get("value").getAsString());
    }

    @Test
    void testParseResponseWithSpecialCharacters() {
        // Test parsing JSON with special characters
        String specialJson = "{\"message\":\"Hello \\\"World\\\" with \\n newlines and \\t tabs\"}";
        
        // Mock the HTTP response
        when(mockHttpResponse.body()).thenReturn(specialJson);
        
        // Test the parseResponse method
        JsonObject result = apiManager.parseResponse(mockHttpResponse);
        
        // Verify the result
        assertNotNull(result);
        assertEquals("Hello \"World\" with \n newlines and \t tabs", 
                     result.get("message").getAsString());
    }
} 