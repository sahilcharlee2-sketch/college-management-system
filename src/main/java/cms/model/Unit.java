package cms.model;

import java.io.Serializable;

/**
 * Represents a unit (subject) offered by the college.
 */
public class Unit implements Serializable {
    private static final long serialVersionUID = 1L;

    private String code;
    private String name;
    private int credits;
    private String description;
    private String prerequisites;

    public Unit(String code, String name, int credits, String description, String prerequisites) {
        this.code = code;
        this.name = name;
        this.credits = credits;
        this.description = description;
        this.prerequisites = prerequisites;
    }

    public String getCode()          { return code; }
    public String getName()          { return name; }
    public int getCredits()          { return credits; }
    public String getDescription()   { return description; }
    public String getPrerequisites() { return prerequisites; }

    public void setCode(String code)                   { this.code = code; }
    public void setName(String name)                   { this.name = name; }
    public void setCredits(int credits)                { this.credits = credits; }
    public void setDescription(String description)     { this.description = description; }
    public void setPrerequisites(String prerequisites) { this.prerequisites = prerequisites; }

    @Override
    public String toString() {
        return code + " - " + name + " (" + credits + " credits)";
    }
}
