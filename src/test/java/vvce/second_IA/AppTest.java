
package vvce.second_IA;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class AppTest {

    @Test
    public void testAppExists() {
        App app = new App();
        assertNotNull(app, "App object should be created successfully");
    }
}
