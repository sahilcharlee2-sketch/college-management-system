package cms.util;

import cms.model.*;

import java.util.ArrayList;

/**
 * Provides searching and sorting algorithms for CMS data structures.
 * Implements linear search and bubble sort as required by Q9.
 */
public class SearchSort {

    // ── LINEAR SEARCH ──────────────────────────────────────────────────────

    /** Linear search: find a Student by ID. Returns null if not found. */
    public static Student linearSearchStudentById(ArrayList<Student> students, String id) {
        for (Student s : students) {
            if (s.getId().equalsIgnoreCase(id)) return s;
        }
        return null;
    }

    /** Linear search: find a Unit by code. Returns null if not found. */
    public static Unit linearSearchUnitByCode(ArrayList<Unit> units, String code) {
        for (Unit u : units) {
            if (u.getCode().equalsIgnoreCase(code)) return u;
        }
        return null;
    }

    /** Linear search: find all enrolments for a given student ID. */
    public static ArrayList<Enrolment> searchEnrolmentsByStudentId(
            ArrayList<Enrolment> enrolments, String studentId) {
        ArrayList<Enrolment> result = new ArrayList<>();
        for (Enrolment e : enrolments) {
            if (e.getStudent().getId().equalsIgnoreCase(studentId)) {
                result.add(e);
            }
        }
        return result;
    }

    /** Linear search: find all enrolments for a given offering ID. */
    public static ArrayList<Enrolment> searchEnrolmentsByOfferingId(
            ArrayList<Enrolment> enrolments, String offeringId) {
        ArrayList<Enrolment> result = new ArrayList<>();
        for (Enrolment e : enrolments) {
            if (e.getOffering().getOfferingId().equalsIgnoreCase(offeringId)) {
                result.add(e);
            }
        }
        return result;
    }

    // ── BUBBLE SORT ────────────────────────────────────────────────────────

    /** Bubble sort students alphabetically by name (ascending). */
    public static void bubbleSortStudentsByName(ArrayList<Student> students) {
        int n = students.size();
        for (int i = 0; i < n - 1; i++) {
            for (int j = 0; j < n - i - 1; j++) {
                if (students.get(j).getName().compareToIgnoreCase(students.get(j + 1).getName()) > 0) {
                    Student temp = students.get(j);
                    students.set(j, students.get(j + 1));
                    students.set(j + 1, temp);
                }
            }
        }
    }

    /** Bubble sort units alphabetically by code (ascending). */
    public static void bubbleSortUnitsByCode(ArrayList<Unit> units) {
        int n = units.size();
        for (int i = 0; i < n - 1; i++) {
            for (int j = 0; j < n - i - 1; j++) {
                if (units.get(j).getCode().compareToIgnoreCase(units.get(j + 1).getCode()) > 0) {
                    Unit temp = units.get(j);
                    units.set(j, units.get(j + 1));
                    units.set(j + 1, temp);
                }
            }
        }
    }
}
