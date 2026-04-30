import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class GymSystemTest {

    // Constructor test
    @Test
    public void memberIsCreated() {
        Member m1 = new Member("Alex", 101, false);
        assertEquals("Alex (101)", m1.getMember());
    }

    // TO DO (1)
    /* Add a test differentMemberIsCreated() that checks
       a premium member "Jordan", 202 is created correctly.
    */
    @Test
    public void differentMemberIsCreated(){
        Member m1 = new Member("Jordan",202, true);
        assertTrue(m1.isPremium());

    }

    // TO DO (2)
    /* Add a test classIsBooked() that creates a member and a class
       and passes if bookClass() returns true.
    */
    @Test
    public void classIsBooked(){
        Member m1 = new Member("Alex", 101, false);
        GymClass c1 = new GymClass("Spin");
        assertTrue(m1.bookClass(c1));
    }

    // TO DO (3)
    /* Add a test multipleClassesBooked() that books two classes
       and passes if getNumberOfClasses() returns 2.
    */
    @Test
    public void multipleClassesBooked(){
        Member m1 = new Member("Alex", 101, false);
        GymClass c1 = new GymClass("Spin");
        GymClass c2 = new GymClass("Abs");
        m1.bookClass(c1);
        m1.bookClass(c2);
        assertEquals(2, m1.getNumberOfClasses());

    }

    // NOTE: TO DO (4) is in Member.java

    // TO DO (5)
    /* Add a test classCannotBeDoubleBooked() that creates two members
       and one class. The first booking should succeed, the second fail.
    */
    @Test
    public void classCannotBeDoubleBooked(){
        Member m1 = new Member("Alex", 101, false);
        Member m2 = new Member("Jordan", 202, true);
        GymClass c1 = new GymClass("Spin");
        m1.bookClass(c1);
        assertFalse(m2.bookClass(c1));
    }

    // TO DO (6)
    /* Add a test premiumCanBookMoreClasses() that checks:
       - standard member fails on 3rd booking
       - premium member succeeds on 3rd booking
    */
    @Test
    public void premiumCanBookMoreClasses(){
        Member m1 = new Member("Alex", 101, false);
        Member m2 = new Member("Jordan", 202, true);
        GymClass c1 = new GymClass("Spin");
        GymClass c2 = new GymClass("Abs");
        GymClass c3 = new GymClass("Spin");
        GymClass c4 = new GymClass("Abs");
        GymClass c5 = new GymClass("Spin");
        GymClass c6 = new GymClass("Abs");
        m1.bookClass(c1); m1.bookClass(c2);
        m2.bookClass(c4); m2.bookClass(c5);
        assertFalse(m1.bookClass(c3));
        assertTrue(m2.bookClass(c6));

    }

    // TO DO (7)
    /* Add a test cancelClassAllowsRebooking() that checks a class
       can be booked again by another member after cancellation.
    */
    @Test
    public void cancelClassAllowsRebooking(){
        Member m1 = new Member("Alex", 101, false);
        Member m2 = new Member("Jordan", 202, true);
        GymClass c1 = new GymClass("Spin");
        m1.bookClass(c1);
        m1.cancelClass(c1);
        assertTrue(m2.bookClass(c1));

    }

    // NOTE: TO DO (8) is in Member.java

    // TO DO (9)
    /* Add a test allClassesAreCancelled() that books two classes,
       calls cancelAll(), and passes if getNumberOfClasses() is 0.
    */
    @Test
    public void allClassesAreCancelled(){
        Member m1 = new Member("Alex", 101, false);
        GymClass c1 = new GymClass("Spin");
        GymClass c2 = new GymClass("Abs");
        m1.bookClass(c1);
        m1.cancelClass(c1);
        m1.cancelAll();
        assertEquals(0, m1.getNumberOfClasses());

    }

    // NOTE: TO DO (10) is in Member.java

    // TO DO (10 - TEST)
    /* Add a test classesAvailableWorks() that checks:
       - standard with 2 classes → 0 available
       - premium with 3 classes → 2 available
    */
    @Test
    public void classesAvailableWorks(){
        Member m1 = new Member("Alex", 101, false);
        Member m2 = new Member("Jordan", 202, true);
        GymClass c1 = new GymClass("Spin");
        GymClass c2 = new GymClass("Abs");
        GymClass c3 = new GymClass("Spin");
        GymClass c4 = new GymClass("Abs");
        GymClass c5 = new GymClass("Spin");
        m1.bookClass(c1); m1.bookClass(c2);
        m2.bookClass(c3); m2.bookClass(c4); m2.bookClass(c5);
        assertEquals(0, m1.classesAvailable());
        assertEquals(2, m2.classesAvailable());
    }
}
