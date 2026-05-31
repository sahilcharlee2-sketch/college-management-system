package cms.model;

import java.io.Serializable;
import java.time.LocalDate;

/**
 * Represents the enrolment of a student in a unit offering.
 */
public class Enrolment implements Serializable {
    private static final long serialVersionUID = 1L;

    private String enrolmentId;
    private Student student;
    private UnitOffering offering;
    private String enrolmentDate;

    public Enrolment(String enrolmentId, Student student, UnitOffering offering) {
        this.enrolmentId = enrolmentId;
        this.student = student;
        this.offering = offering;
        this.enrolmentDate = LocalDate.now().toString();
    }

    public String getEnrolmentId()   { return enrolmentId; }
    public Student getStudent()      { return student; }
    public UnitOffering getOffering() { return offering; }
    public String getEnrolmentDate() { return enrolmentDate; }

    public void setEnrolmentId(String id)        { this.enrolmentId = id; }
    public void setStudent(Student student)      { this.student = student; }
    public void setOffering(UnitOffering off)    { this.offering = off; }
    public void setEnrolmentDate(String date)    { this.enrolmentDate = date; }

    @Override
    public String toString() {
        return enrolmentId + " | " + student.getName() + " | " + offering.getOfferingId() + " | " + enrolmentDate;
    }
}
