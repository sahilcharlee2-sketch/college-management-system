package cms;

import cms.model.*;
import cms.util.SearchSort;
import cms.controller.CMSController;
import java.util.ArrayList;

/**
 * Standalone test runner - runs all tests without JUnit framework.
 * Produces pass/fail output for each test case.
 */
public class StandaloneTestRunner {

    static int passed = 0, failed = 0;

    static void assertTrue(String name, boolean condition) {
        if (condition) { System.out.println("  ✅ PASS: " + name); passed++; }
        else           { System.out.println("  ❌ FAIL: " + name); failed++; }
    }
    static void assertFalse(String name, boolean condition) { assertTrue(name, !condition); }
    static void assertNotNull(String name, Object obj)      { assertTrue(name, obj != null); }
    static void assertNull(String name, Object obj)         { assertTrue(name, obj == null); }
    static void assertEquals(String name, Object expected, Object actual) {
        assertTrue(name, expected != null && expected.equals(actual));
    }

    // ── Model tests ────────────────────────────────────────────────────────

    static void testModels() {
        System.out.println("\n=== ModelTest ===");
        Unit u = new Unit("BN101", "Intro", 3, "Intro course", "None");
        assertEquals("Unit code",   "BN101", u.getCode());
        assertEquals("Unit name",   "Intro", u.getName());
        assertEquals("Unit credits", 3,      u.getCredits());
        u.setCode("BN102"); assertEquals("Unit setCode", "BN102", u.getCode());
        assertTrue("Unit toString contains code", u.toString().contains("BN102"));

        Student s = new Student("S001", "John Doe", "j@e.com");
        assertEquals("Student id",    "S001",     s.getId());
        assertEquals("Student name",  "John Doe", s.getName());
        s.setName("Jane"); assertEquals("Student setName", "Jane", s.getName());
        assertTrue("Student toString", s.toString().contains("S001"));

        Instructor inst = new Instructor("I001", "Prof A", "a@c.edu", "IT");
        assertEquals("Instr dept", "IT", inst.getDepartment());
        inst.setDepartment("CS"); assertEquals("Instr setDept", "CS", inst.getDepartment());

        UnitOffering off = new UnitOffering("OFF1", new Unit("BN200","OOP",4,"",""), "S1","2026");
        assertNull("Offering instructor null by default", off.getInstructor());
        off.setInstructor(inst);
        assertNotNull("Offering instructor set", off.getInstructor());
        assertTrue("Offering toString", off.toString().contains("OFF1"));

        Enrolment e = new Enrolment("ENR1", new Student("S1","Ali","a@b.com"), off);
        assertEquals("Enrolment id", "ENR1", e.getEnrolmentId());
        assertNotNull("Enrolment date set", e.getEnrolmentDate());
        assertTrue("Enrolment toString", e.toString().contains("ENR1"));
    }

    // ── SearchSort tests ───────────────────────────────────────────────────

    static void testSearchSort() {
        System.out.println("\n=== SearchSortTest ===");
        ArrayList<Student> students = new ArrayList<>();
        students.add(new Student("S003","Charlie","c@e.com"));
        students.add(new Student("S001","Alice",  "a@e.com"));
        students.add(new Student("S002","Bob",    "b@e.com"));

        Student found = SearchSort.linearSearchStudentById(students, "S002");
        assertNotNull("Find student S002", found);
        assertEquals("Student name",     "Bob", found.getName());
        assertNull("Find student S999",   SearchSort.linearSearchStudentById(students, "S999"));
        assertNotNull("Case-insensitive", SearchSort.linearSearchStudentById(students, "s001"));

        ArrayList<Unit> units = new ArrayList<>();
        units.add(new Unit("BN300","Databases",3,"",""));
        units.add(new Unit("BN101","Intro",    3,"",""));
        units.add(new Unit("BN200","OOP",      4,"",""));

        assertNotNull("Find BN200", SearchSort.linearSearchUnitByCode(units, "BN200"));
        assertNull("Not found ZZ",  SearchSort.linearSearchUnitByCode(units, "ZZ999"));

        // Enrolment search
        Unit u1 = new Unit("BN101","Intro",3,"","");
        Unit u2 = new Unit("BN200","OOP",  4,"","");
        UnitOffering off1 = new UnitOffering("OFF001", u1, "S1", "2026");
        UnitOffering off2 = new UnitOffering("OFF002", u2, "S1", "2026");
        ArrayList<Enrolment> enrols = new ArrayList<>();
        Student charlie = students.get(0);
        Student alice   = students.get(1);
        enrols.add(new Enrolment("ENR1", charlie, off1));
        enrols.add(new Enrolment("ENR2", charlie, off2));
        enrols.add(new Enrolment("ENR3", alice,   off1));

        ArrayList<Enrolment> charlesEnrols = SearchSort.searchEnrolmentsByStudentId(enrols, "S003");
        assertEquals("Charlie enrolments", 2, charlesEnrols.size());
        assertEquals("OFF001 students", 2,
            SearchSort.searchEnrolmentsByOfferingId(enrols,"OFF001").size());
        assertEquals("S999 no enrols", 0,
            SearchSort.searchEnrolmentsByStudentId(enrols,"S999").size());

        // Bubble sort students
        SearchSort.bubbleSortStudentsByName(students);
        assertEquals("Sort[0]","Alice",   students.get(0).getName());
        assertEquals("Sort[1]","Bob",     students.get(1).getName());
        assertEquals("Sort[2]","Charlie", students.get(2).getName());

        // Bubble sort units
        SearchSort.bubbleSortUnitsByCode(units);
        assertEquals("UnitSort[0]","BN101", units.get(0).getCode());
        assertEquals("UnitSort[2]","BN300", units.get(2).getCode());

        // Edge cases
        ArrayList<Student> empty = new ArrayList<>();
        SearchSort.bubbleSortStudentsByName(empty);
        assertEquals("Empty sort", 0, empty.size());
    }

    // ── Controller tests ───────────────────────────────────────────────────

    static void testController() {
        System.out.println("\n=== CMSControllerTest ===");
        CMSController ctrl = new CMSController();
        ctrl.getUnits().clear();
        ctrl.getInstructors().clear();
        ctrl.getStudents().clear();
        ctrl.getEnrolments().clear();
        ctrl.getOfferings().clear();

        assertTrue("Add unit",         ctrl.addUnit(new Unit("BN101","Intro",3,"","")));
        assertFalse("Dup unit",         ctrl.addUnit(new Unit("BN101","Other",3,"","")));
        assertEquals("Units size", 1,  ctrl.getUnits().size());

        assertNotNull("Find BN101",     ctrl.findUnitByCode("BN101"));
        assertNull("Not found ZZ",      ctrl.findUnitByCode("ZZ"));

        assertTrue("Add instr",         ctrl.addInstructor(new Instructor("I001","A","a@b.com","IT")));
        assertFalse("Dup instr",        ctrl.addInstructor(new Instructor("I001","B","b@b.com","IT")));

        assertTrue("Add student",       ctrl.addStudent(new Student("S001","John","j@e.com")));
        assertFalse("Dup student",      ctrl.addStudent(new Student("S001","Jane","j2@e.com")));
        assertNotNull("Find S001",      ctrl.findStudentById("S001"));

        Unit u = ctrl.findUnitByCode("BN101");
        ctrl.addOffering(new UnitOffering("OFF001",u,"S1","2026"));

        assertTrue("Enrol",             ctrl.enrollStudent("S001","OFF001"));
        assertFalse("Dup enrol",        ctrl.enrollStudent("S001","OFF001"));
        assertFalse("Bad student",      ctrl.enrollStudent("GHOST","OFF001"));

        assertTrue("Assign instr",      ctrl.assignInstructorToOffering("I001","OFF001"));
        assertNotNull("Instr assigned", ctrl.findOfferingById("OFF001").getInstructor());
        assertEquals("Instr name","A",  ctrl.findOfferingById("OFF001").getInstructor().getName());

        ArrayList<Enrolment> byStudent = ctrl.getEnrolmentsByStudent("S001");
        assertEquals("Enrols by student", 1, byStudent.size());

        String report = ctrl.generateEnrolmentReport();
        assertTrue("Report not empty", report.length() > 0);
    }

    public static void main(String[] args) {
        System.out.println("========================================");
        System.out.println("  College Management System - Test Run");
        System.out.println("========================================");

        testModels();
        testSearchSort();
        testController();

        System.out.println("\n========================================");
        System.out.println("  Results: " + passed + " passed, " + failed + " failed");
        System.out.println("========================================");
        System.exit(failed > 0 ? 1 : 0);
    }
}
