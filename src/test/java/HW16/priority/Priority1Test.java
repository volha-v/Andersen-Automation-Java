package HW16.priority;

import org.testng.annotations.Test;

import static junit.framework.Assert.assertTrue;

public class Priority1Test {
    /*Task1:
    Create a separate package priority.
    Inside it, create the class Priority1. In this class, create tests named a, b, c, d, e, f, g as follows:
    Make sure that when running this class, the tests execute in reverse alphabetical order.
    Come up with at least two ways to achieve this*/

    @Test(priority = 6)
    public void a() {
        assertTrue(true);
    }

    @Test(priority = 5)
    public void b() {
        assertTrue(true);
    }

    @Test(priority = 4)
    public void c() {
        assertTrue(true);
    }

    @Test(priority = 3)
    public void d() {
        assertTrue(true);
    }

    @Test(priority = 2)
    public void e() {
        assertTrue(true);
    }

    @Test(priority = 1)
    public void f() {
        assertTrue(true);
    }

    @Test
    public void g() {
        assertTrue(true);
    }
}
