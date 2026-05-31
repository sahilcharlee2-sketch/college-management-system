package cms;

import cms.model.*;
import cms.util.SearchSort;
import org.junit.*;
import java.util.ArrayList;
import static org.junit.Assert.*;

/**
 * Unit tests for SearchSort utility class.
 * Tests: linear search (student, unit, enrolment filter) and bubble sort.
 */
public class SearchSortTest {

    private ArrayList<Student>    students;
    private ArrayList<Unit>       units;
    private ArrayList<Enrolment>  enrolments;

    @Before
    public void setUp() {
        students = new ArrayList<>();
        students.add(new Student("S003", "Charlie Brown", "c@e.com"));
        students.add(new Student("S001", "Alice Smith",   "a@e.com"));
        students.add(new Student("S002", "Bob Jones",     "b@e.com"));

        units = new ArrayList<>();
        units.add(new Unit("BN300", "Databases",   3, "", ""));
        units.add(new Unit("BN101", "Intro to CS", 3, "", ""));
        units.add(new Unit("BN200", "OOP",         4, "", ""));

        // Build enrolments for filter tests
        enrolments = new ArrayList<>();
        Unit u1 = new Unit("BN101", "Intro", 3, "", "");
        Unit u2 = new Unit("BN200", "OOP",   4, "", "");
        UnitOffering off1 = new UnitOffering("OFF001", u1, "S1", "2026");
        UnitOffering off2 = new UnitOffering("OFF002", u2, "S1", "2026");
        Student s1 = students.get(0);
        Student s2 = students.get(1);
        enrolments.add(new Enrolment("ENR1", s1, off1));
        enrolments.add(new Enrolment("ENR2", s1, off2));
        enrolments.add(new Enrolment("ENR3", s2, off1));
    }

    // ── Linear search: student ─────────────────────────────────────────────

    @Test
    public void testLinearSearchStudentById_found() {
        Student result = SearchSort.linearSearchStudentById(students, "S002");
        assertNotNull(result);
        assertEquals("Bob Jones", result.getName());
    }

    @Test
    public void testLinearSearchStudentById_notFound() {
        Student result = SearchSort.linearSearchStudentById(students, "S999");
        assertNull(result);
    }

    @Test
    public void testLinearSearchStudentById_caseInsensitive() {
        Student result = SearchSort.linearSearchStudentById(students, "s001");
        assertNotNull("Search should be case-insensitive", result);
    }

    // ── Linear search: unit ────────────────────────────────────────────────

    @Test
    public void testLinearSearchUnitByCode_found() {
        Unit result = SearchSort.linearSearchUnitByCode(units, "BN200");
        assertNotNull(result);
        assertEquals("OOP", result.getName());
    }

    @Test
    public void testLinearSearchUnitByCode_notFound() {
        Unit result = SearchSort.linearSearchUnitByCode(units, "ZZ999");
        assertNull(result);
    }

    // ── Linear search: enrolments by student ──────────────────────────────

    @Test
    public void testSearchEnrolmentsByStudentId_found() {
        ArrayList<Enrolment> result = SearchSort.searchEnrolmentsByStudentId(enrolments, "S003");
        assertEquals("Charlie should have 2 enrolments", 2, result.size());
    }

    @Test
    public void testSearchEnrolmentsByStudentId_notFound() {
        ArrayList<Enrolment> result = SearchSort.searchEnrolmentsByStudentId(enrolments, "S999");
        assertEquals(0, result.size());
    }

    // ── Linear search: enrolments by offering ─────────────────────────────

    @Test
    public void testSearchEnrolmentsByOfferingId() {
        ArrayList<Enrolment> result = SearchSort.searchEnrolmentsByOfferingId(enrolments, "OFF001");
        assertEquals("OFF001 should have 2 students", 2, result.size());
    }

    // ── Bubble sort: students by name ──────────────────────────────────────

    @Test
    public void testBubbleSortStudentsByName_order() {
        SearchSort.bubbleSortStudentsByName(students);
        assertEquals("Alice Smith",   students.get(0).getName());
        assertEquals("Bob Jones",     students.get(1).getName());
        assertEquals("Charlie Brown", students.get(2).getName());
    }

    @Test
    public void testBubbleSortStudentsByName_emptyList() {
        ArrayList<Student> empty = new ArrayList<>();
        SearchSort.bubbleSortStudentsByName(empty); // should not throw
        assertEquals(0, empty.size());
    }

    @Test
    public void testBubbleSortStudentsByName_singleElement() {
        ArrayList<Student> single = new ArrayList<>();
        single.add(new Student("S1", "Zara", "z@e.com"));
        SearchSort.bubbleSortStudentsByName(single);
        assertEquals("Zara", single.get(0).getName());
    }

    // ── Bubble sort: units by code ─────────────────────────────────────────

    @Test
    public void testBubbleSortUnitsByCode_order() {
        SearchSort.bubbleSortUnitsByCode(units);
        assertEquals("BN101", units.get(0).getCode());
        assertEquals("BN200", units.get(1).getCode());
        assertEquals("BN300", units.get(2).getCode());
    }
}
