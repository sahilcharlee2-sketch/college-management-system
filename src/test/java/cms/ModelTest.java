package cms;

import cms.model.*;
import org.junit.*;
import static org.junit.Assert.*;

/**
 * Unit tests for model classes: Unit, Student, Instructor, UnitOffering, Enrolment.
 */
public class ModelTest {

    // ── Unit model ─────────────────────────────────────────────────────────

    @Test
    public void testUnit_gettersAndSetters() {
        Unit u = new Unit("BN101", "Intro", 3, "Intro course", "None");
        assertEquals("BN101", u.getCode());
        assertEquals("Intro", u.getName());
        assertEquals(3, u.getCredits());
        assertEquals("Intro course", u.getDescription());
        assertEquals("None", u.getPrerequisites());

        u.setCode("BN102");
        u.setName("Advanced");
        u.setCredits(4);
        u.setDescription("Advanced course");
        u.setPrerequisites("BN101");

        assertEquals("BN102", u.getCode());
        assertEquals("Advanced", u.getName());
        assertEquals(4, u.getCredits());
    }

    @Test
    public void testUnit_toString() {
        Unit u = new Unit("BN101", "Intro", 3, "", "");
        String str = u.toString();
        assertTrue(str.contains("BN101"));
        assertTrue(str.contains("Intro"));
        assertTrue(str.contains("3"));
    }

    // ── Student model ──────────────────────────────────────────────────────

    @Test
    public void testStudent_gettersAndSetters() {
        Student s = new Student("S001", "John Doe", "john@example.com");
        assertEquals("S001", s.getId());
        assertEquals("John Doe", s.getName());
        assertEquals("john@example.com", s.getEmail());

        s.setName("Jane Doe");
        s.setEmail("jane@example.com");
        assertEquals("Jane Doe", s.getName());
        assertEquals("jane@example.com", s.getEmail());
    }

    @Test
    public void testStudent_toString() {
        Student s = new Student("S001", "John Doe", "j@e.com");
        String str = s.toString();
        assertTrue(str.contains("S001"));
        assertTrue(str.contains("John Doe"));
    }

    // ── Instructor model ───────────────────────────────────────────────────

    @Test
    public void testInstructor_gettersAndSetters() {
        Instructor i = new Instructor("I001", "Prof Smith", "smith@college.edu", "IT");
        assertEquals("I001", i.getId());
        assertEquals("Prof Smith", i.getName());
        assertEquals("smith@college.edu", i.getEmail());
        assertEquals("IT", i.getDepartment());

        i.setDepartment("CS");
        assertEquals("CS", i.getDepartment());
    }

    // ── UnitOffering model ─────────────────────────────────────────────────

    @Test
    public void testUnitOffering_defaultInstructorIsNull() {
        Unit u = new Unit("BN200", "OOP", 4, "", "");
        UnitOffering off = new UnitOffering("OFF001", u, "S1", "2026");
        assertNull("Instructor should be null until assigned", off.getInstructor());
    }

    @Test
    public void testUnitOffering_assignInstructor() {
        Unit u = new Unit("BN200", "OOP", 4, "", "");
        UnitOffering off = new UnitOffering("OFF001", u, "S1", "2026");
        Instructor inst = new Instructor("I001", "Dr Lee", "lee@c.edu", "IT");
        off.setInstructor(inst);
        assertNotNull(off.getInstructor());
        assertEquals("Dr Lee", off.getInstructor().getName());
    }

    @Test
    public void testUnitOffering_toString_containsFields() {
        Unit u = new Unit("BN200", "OOP", 4, "", "");
        UnitOffering off = new UnitOffering("OFF001", u, "S1", "2026");
        String str = off.toString();
        assertTrue(str.contains("OFF001"));
        assertTrue(str.contains("BN200"));
        assertTrue(str.contains("S1"));
    }

    // ── Enrolment model ────────────────────────────────────────────────────

    @Test
    public void testEnrolment_fieldsSetCorrectly() {
        Student s = new Student("S001", "John", "j@e.com");
        Unit u = new Unit("BN101", "Intro", 3, "", "");
        UnitOffering off = new UnitOffering("OFF001", u, "S1", "2026");
        Enrolment e = new Enrolment("ENR1", s, off);

        assertEquals("ENR1", e.getEnrolmentId());
        assertEquals("S001", e.getStudent().getId());
        assertEquals("OFF001", e.getOffering().getOfferingId());
        assertNotNull("Enrolment date should be set", e.getEnrolmentDate());
    }

    @Test
    public void testEnrolment_toString() {
        Student s = new Student("S001", "John", "j@e.com");
        Unit u = new Unit("BN101", "Intro", 3, "", "");
        UnitOffering off = new UnitOffering("OFF001", u, "S1", "2026");
        Enrolment e = new Enrolment("ENR1", s, off);
        String str = e.toString();
        assertTrue(str.contains("ENR1"));
        assertTrue(str.contains("John"));
        assertTrue(str.contains("OFF001"));
    }
}
