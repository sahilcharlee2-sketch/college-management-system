package cms.model;

import java.io.Serializable;

/**
 * Represents a specific offering (instance) of a Unit in a given semester/year,
 * assigned to an instructor.
 */
public class UnitOffering implements Serializable {
    private static final long serialVersionUID = 1L;

    private String offeringId;
    private Unit unit;
    private String semester;
    private String year;
    private Instructor instructor;

    public UnitOffering(String offeringId, Unit unit, String semester, String year) {
        this.offeringId = offeringId;
        this.unit = unit;
        this.semester = semester;
        this.year = year;
        this.instructor = null;
    }

    public String getOfferingId()        { return offeringId; }
    public Unit getUnit()                { return unit; }
    public String getSemester()          { return semester; }
    public String getYear()              { return year; }
    public Instructor getInstructor()    { return instructor; }

    public void setOfferingId(String id)        { this.offeringId = id; }
    public void setUnit(Unit unit)              { this.unit = unit; }
    public void setSemester(String semester)    { this.semester = semester; }
    public void setYear(String year)            { this.year = year; }
    public void setInstructor(Instructor inst)  { this.instructor = inst; }

    @Override
    public String toString() {
        String instrName = (instructor != null) ? instructor.getName() : "Unassigned";
        return offeringId + " | " + unit.getCode() + " | " + semester + " " + year + " | " + instrName;
    }
}
