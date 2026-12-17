```java
package vvce.second_IA;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class AppTest {

    @Test
    public void testAppExists() {
        App app = new App();
        assertNotNull(app);
    }

    @Test
    public void testAddition() {
        App app = new App();
        assertEquals(5.0, app.add(2.0, 3.0), 0.001);
    }

    @Test
    public void testSubtraction() {
        App app = new App();
        assertEquals(2.0, app.subtract(5.0, 3.0), 0.001);
    }
}
```
