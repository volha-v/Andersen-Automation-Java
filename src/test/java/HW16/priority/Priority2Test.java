package HW16.priority;

import org.testng.annotations.Test;

import static junit.framework.Assert.assertTrue;

public class Priority2Test {
    /*Task1:
    Create a separate package priority.
    Inside it, create the class Priority1. In this class, create tests named a, b, c, d, e, f, g as follows:
    Make sure that when running this class, the tests execute in reverse alphabetical order.
    Come up with at least two ways to achieve this*/

    @Test(dependsOnMethods = "b", alwaysRun = true)
    public void a() {
        assertTrue(true);
    }

    @Test(dependsOnMethods = "c", alwaysRun = true)
    public void b() {
        assertTrue(true);
    }

    @Test(dependsOnMethods = "d", alwaysRun = true)
    public void c() {
        assertTrue(true);
    }

    @Test(dependsOnMethods = "e", alwaysRun = true)
    public void d() {
        assertTrue(true);
    }

    @Test(dependsOnMethods = "f", alwaysRun = true)
    public void e() {
        assertTrue(true);
    }

    @Test(dependsOnMethods = "g", alwaysRun = true)
    public void f() {
        assertTrue(true);
    }

    @Test
    public void g() {
        assertTrue(true);
    }
}
