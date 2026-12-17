
package vvce.second_IA;

import junit.framework.Test;
import junit.framework.TestCase;
import junit.framework.TestSuite;

public class AppTest extends TestCase {

    private App obj;

    public AppTest(String testName) {
        super(testName);
        obj = new App();
    }

    public static Test suite() {
        return new TestSuite(AppTest.class);
    }

    // Test Hello World application
    public void testApp() {
        assertNotNull(obj);
    }

    // Test area of circle
    public void testCircle() {
        assertEquals(78.5, obj.circle(5), 0.001);
    }

    // Test area of square
    public void testSquare() {
        assertEquals(16.0, obj.square(4), 0.001);
    }
}
