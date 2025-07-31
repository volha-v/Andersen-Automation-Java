package HW16.grouping;

import org.testng.annotations.Test;

import static junit.framework.Assert.assertTrue;

public class GroupsTest {
/*Task2:
Create a separate package grouping.
Inside it, create the class Groups.
In this class, create tests named one, two, three, four, five, six, seven, eight as follow
Make sure that tests with odd-numbered names belong to the "first" group,
and tests with even-numbered names belong to the "second" group.
Create a separate XML file testngGroupingHome.xml,
which will first execute the tests from the "first" group and then execute the tests from the "second" group.
P.S. Tests in each group should run in ascending order.*/

    @Test(groups = {"first group"}, priority = 1)
    public void one() {
        assertTrue(true);
    }

    @Test(groups = {"second group"}, priority = 1)
    public void two() {
        assertTrue(true);
    }

    @Test(groups = {"first group"}, priority = 2)
    public void three() {
        assertTrue(true);
    }

    @Test(groups = {"second group"}, priority = 2)
    public void four() {
        assertTrue(true);
    }

    @Test(groups = {"first group"}, priority = 3)
    public void five() {
        assertTrue(true);
    }

    @Test(groups = {"second group"}, priority = 3)
    public void six() {
        assertTrue(true);
    }

    @Test(groups = {"first group"}, priority = 4)
    public void seven() {
        assertTrue(true);
    }

    @Test(groups = {"second group"}, priority = 4)
    public void eight() {
        assertTrue(true);
    }
}
