package cms;

import cms.controller.CMSController;
import cms.model.*;
import org.junit.*;
import static org.junit.Assert.*;

/**
 * Unit tests for CMSController.
 * Tests: addUnit, addInstructor, addStudent, enrollStudent,
 *        duplicate prevention, and assign instructor.
 */
public class CMSControllerTest {

    private CMSController controller;

    @Before
    public void setUp() {
        // Use a fresh controller (loads from file; files may be empty in test env)
        controller = new CMSController();
        // Pre-populate for tests
        controller.getUnits().clear();
        controller.getInstructors().clear();
        controller.getStudents().clear();
        controller.getEnrolments().clear();
        controller.getOfferings().clear();
    }

    // ── Unit tests ─────────────────────────────────────────────────────────

    @Test
    public void testAddUnit_success() {
        Unit u = new Unit("BN101", "Intro to Programming", 3, "Basic programming", "None");
        boolean result = controller.addUnit(u);
        assertTrue("Unit should be added successfully", result);
        assertEquals(1, controller.getUnits().size());
    }

    @Test
    public void testAddUnit_duplicateCode() {
        Unit u1 = new Unit("BN101", "Intro to Programming", 3, "Desc", "None");
        Unit u2 = new Unit("BN101", "Another Unit", 3, "Desc", "None");
        controller.addUnit(u1);
        boolean result = controller.addUnit(u2);
        assertFalse("Duplicate unit code should be rejected", result);
        assertEquals(1, controller.getUnits().size());
    }

    @Test
    public void testFindUnitByCode_found() {
        controller.addUnit(new Unit("BN200", "OOP", 4, "OOP concepts", "BN101"));
        Unit found = controller.findUnitByCode("BN200");
        assertNotNull("Should find unit by code", found);
        assertEquals("OOP", found.getName());
    }

    @Test
    public void testFindUnitByCode_notFound() {
        Unit found = controller.findUnitByCode("ZZZZ");
        assertNull("Should return null for unknown code", found);
    }

    // ── Instructor tests ───────────────────────────────────────────────────

    @Test
    public void testAddInstructor_success() {
        Instructor i = new Instructor("I001", "Alice Smith", "alice@college.edu", "IT");
        boolean result = controller.addInstructor(i);
        assertTrue("Instructor should be added", result);
        assertEquals(1, controller.getInstructors().size());
    }

    @Test
    public void testAddInstructor_duplicate() {
        controller.addInstructor(new Instructor("I001", "Alice", "a@b.com", "IT"));
        boolean result = controller.addInstructor(new Instructor("I001", "Bob", "b@b.com", "IT"));
        assertFalse("Duplicate instructor ID should be rejected", result);
    }

    // ── Student tests ──────────────────────────────────────────────────────

    @Test
    public void testAddStudent_success() {
        Student s = new Student("S001", "John Doe", "john@example.com");
        boolean result = controller.addStudent(s);
        assertTrue("Student should be added", result);
        assertEquals(1, controller.getStudents().size());
    }

    @Test
    public void testAddStudent_duplicate() {
        controller.addStudent(new Student("S001", "John", "j@e.com"));
        boolean result = controller.addStudent(new Student("S001", "Jane", "j2@e.com"));
        assertFalse("Duplicate student ID should be rejected", result);
    }

    @Test
    public void testFindStudentById() {
        controller.addStudent(new Student("S010", "Mary Jane", "mary@e.com"));
        Student found = controller.findStudentById("S010");
        assertNotNull(found);
        assertEquals("Mary Jane", found.getName());
    }

    // ── Enrolment tests ────────────────────────────────────────────────────

    @Test
    public void testEnrolStudent_success() {
        controller.addUnit(new Unit("BN101", "Intro", 3, "", ""));
        Unit u = controller.findUnitByCode("BN101");
        controller.addOffering(new UnitOffering("OFF001", u, "S1", "2026"));
        controller.addStudent(new Student("S001", "John", "j@e.com"));

        boolean result = controller.enrollStudent("S001", "OFF001");
        assertTrue("Enrolment should succeed", result);
        assertEquals(1, controller.getEnrolments().size());
    }

    @Test
    public void testEnrolStudent_duplicatePrevented() {
        controller.addUnit(new Unit("BN101", "Intro", 3, "", ""));
        Unit u = controller.findUnitByCode("BN101");
        controller.addOffering(new UnitOffering("OFF001", u, "S1", "2026"));
        controller.addStudent(new Student("S001", "John", "j@e.com"));
        controller.enrollStudent("S001", "OFF001");

        boolean result = controller.enrollStudent("S001", "OFF001");
        assertFalse("Duplicate enrolment should be rejected", result);
    }

    @Test
    public void testEnrolStudent_invalidStudent() {
        controller.addUnit(new Unit("BN101", "Intro", 3, "", ""));
        Unit u = controller.findUnitByCode("BN101");
        controller.addOffering(new UnitOffering("OFF001", u, "S1", "2026"));

        boolean result = controller.enrollStudent("GHOST", "OFF001");
        assertFalse("Enrolment with non-existent student should fail", result);
    }

    // ── Assign instructor test ─────────────────────────────────────────────

    @Test
    public void testAssignInstructorToOffering() {
        controller.addUnit(new Unit("BN300", "Databases", 3, "", ""));
        Unit u = controller.findUnitByCode("BN300");
        controller.addOffering(new UnitOffering("OFF002", u, "S2", "2026"));
        controller.addInstructor(new Instructor("I001", "Prof A", "a@c.edu", "IT"));

        boolean result = controller.assignInstructorToOffering("I001", "OFF002");
        assertTrue("Instructor should be assigned", result);
        assertNotNull(controller.findOfferingById("OFF002").getInstructor());
        assertEquals("Prof A", controller.findOfferingById("OFF002").getInstructor().getName());
    }
}
