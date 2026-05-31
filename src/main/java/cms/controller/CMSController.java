package cms.controller;

import cms.model.*;
import cms.util.FileManager;
import cms.util.SearchSort;

import java.util.ArrayList;

/**
 * Central controller for the College Management System.
 * Manages all in-memory ArrayLists and persists data via FileManager.
 * Follows MVC: View calls controller methods; controller updates model and notifies views.
 */
public class CMSController {

    // ── In-memory data stores ──────────────────────────────────────────────
    private ArrayList<Unit>         units;
    private ArrayList<UnitOffering> offerings;
    private ArrayList<Instructor>   instructors;
    private ArrayList<Student>      students;
    private ArrayList<Enrolment>    enrolments;

    // ── File names ─────────────────────────────────────────────────────────
    private static final String F_UNITS       = "units.dat";
    private static final String F_OFFERINGS   = "offerings.dat";
    private static final String F_INSTRUCTORS = "instructors.dat";
    private static final String F_STUDENTS    = "students.dat";
    private static final String F_ENROLMENTS  = "enrolments.dat";

    public CMSController() {
        loadAll();
    }

    // ── Persistence ────────────────────────────────────────────────────────

    private void loadAll() {
        units       = FileManager.load(F_UNITS);
        offerings   = FileManager.load(F_OFFERINGS);
        instructors = FileManager.load(F_INSTRUCTORS);
        students    = FileManager.load(F_STUDENTS);
        enrolments  = FileManager.load(F_ENROLMENTS);
    }

    public void saveAll() {
        FileManager.save(F_UNITS,       units);
        FileManager.save(F_OFFERINGS,   offerings);
        FileManager.save(F_INSTRUCTORS, instructors);
        FileManager.save(F_STUDENTS,    students);
        FileManager.save(F_ENROLMENTS,  enrolments);
    }

    // ── Unit management ────────────────────────────────────────────────────

    public boolean addUnit(Unit unit) {
        for (Unit u : units) {
            if (u.getCode().equalsIgnoreCase(unit.getCode())) return false; // duplicate
        }
        units.add(unit);
        saveAll();
        return true;
    }

    public ArrayList<Unit> getUnits() { return units; }

    public Unit findUnitByCode(String code) {
        return SearchSort.linearSearchUnitByCode(units, code);
    }

    // ── Unit Offering management ───────────────────────────────────────────

    public boolean addOffering(UnitOffering offering) {
        for (UnitOffering o : offerings) {
            if (o.getOfferingId().equalsIgnoreCase(offering.getOfferingId())) return false;
        }
        offerings.add(offering);
        saveAll();
        return true;
    }

    public ArrayList<UnitOffering> getOfferings() { return offerings; }

    public UnitOffering findOfferingById(String id) {
        for (UnitOffering o : offerings) {
            if (o.getOfferingId().equalsIgnoreCase(id)) return o;
        }
        return null;
    }

    // ── Instructor management ──────────────────────────────────────────────

    public boolean addInstructor(Instructor instructor) {
        for (Instructor i : instructors) {
            if (i.getId().equalsIgnoreCase(instructor.getId())) return false;
        }
        instructors.add(instructor);
        saveAll();
        return true;
    }

    public ArrayList<Instructor> getInstructors() { return instructors; }

    public boolean assignInstructorToOffering(String instructorId, String offeringId) {
        Instructor inst = null;
        for (Instructor i : instructors) {
            if (i.getId().equalsIgnoreCase(instructorId)) { inst = i; break; }
        }
        UnitOffering off = findOfferingById(offeringId);
        if (inst == null || off == null) return false;
        off.setInstructor(inst);
        saveAll();
        return true;
    }

    // ── Student management ─────────────────────────────────────────────────

    public boolean addStudent(Student student) {
        for (Student s : students) {
            if (s.getId().equalsIgnoreCase(student.getId())) return false;
        }
        students.add(student);
        saveAll();
        return true;
    }

    public ArrayList<Student> getStudents() { return students; }

    public Student findStudentById(String id) {
        return SearchSort.linearSearchStudentById(students, id);
    }

    // ── Enrolment management ───────────────────────────────────────────────

    public boolean enrollStudent(String studentId, String offeringId) {
        Student student = findStudentById(studentId);
        UnitOffering offering = findOfferingById(offeringId);
        if (student == null || offering == null) return false;

        // Prevent duplicate enrolment
        for (Enrolment e : enrolments) {
            if (e.getStudent().getId().equalsIgnoreCase(studentId)
                    && e.getOffering().getOfferingId().equalsIgnoreCase(offeringId)) {
                return false;
            }
        }

        String id = "ENR" + (enrolments.size() + 1);
        enrolments.add(new Enrolment(id, student, offering));
        saveAll();
        return true;
    }

    public ArrayList<Enrolment> getEnrolments() { return enrolments; }

    public ArrayList<Enrolment> getEnrolmentsByStudent(String studentId) {
        return SearchSort.searchEnrolmentsByStudentId(enrolments, studentId);
    }

    public ArrayList<Enrolment> getEnrolmentsByOffering(String offeringId) {
        return SearchSort.searchEnrolmentsByOfferingId(enrolments, offeringId);
    }

    // ── Reporting ──────────────────────────────────────────────────────────

    public String generateEnrolmentReport() {
        StringBuilder sb = new StringBuilder();
        sb.append("=== Student Enrolment Report ===\n\n");
        for (UnitOffering off : offerings) {
            sb.append("Offering: ").append(off).append("\n");
            ArrayList<Enrolment> list = getEnrolmentsByOffering(off.getOfferingId());
            if (list.isEmpty()) {
                sb.append("  No students enrolled.\n");
            } else {
                for (Enrolment e : list) {
                    sb.append("  ").append(e.getStudent()).append("  (Enrolled: ").append(e.getEnrolmentDate()).append(")\n");
                }
            }
            sb.append("\n");
        }
        return sb.toString();
    }

    public String generateClassAllocationReport() {
        StringBuilder sb = new StringBuilder();
        sb.append("=== Class Allocation Report ===\n\n");
        for (UnitOffering off : offerings) {
            sb.append("Offering: ").append(off.getOfferingId())
              .append(" | Unit: ").append(off.getUnit().getCode())
              .append(" | Instructor: ")
              .append(off.getInstructor() != null ? off.getInstructor().getName() : "Unassigned")
              .append(" | Students: ")
              .append(getEnrolmentsByOffering(off.getOfferingId()).size())
              .append("\n");
        }
        return sb.toString();
    }

    // ── Sort helpers ───────────────────────────────────────────────────────

    public void sortStudentsByName() {
        SearchSort.bubbleSortStudentsByName(students);
    }

    public void sortUnitsByCode() {
        SearchSort.bubbleSortUnitsByCode(units);
    }
}
