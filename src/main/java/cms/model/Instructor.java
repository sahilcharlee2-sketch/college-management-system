package cms.model;

import java.io.Serializable;

/**
 * Represents an instructor at the college.
 */
public class Instructor implements Serializable {
    private static final long serialVersionUID = 1L;

    private String id;
    private String name;
    private String email;
    private String department;

    public Instructor(String id, String name, String email, String department) {
        this.id = id;
        this.name = name;
        this.email = email;
        this.department = department;
    }

    public String getId()         { return id; }
    public String getName()       { return name; }
    public String getEmail()      { return email; }
    public String getDepartment() { return department; }

    public void setId(String id)               { this.id = id; }
    public void setName(String name)           { this.name = name; }
    public void setEmail(String email)         { this.email = email; }
    public void setDepartment(String dept)     { this.department = dept; }

    @Override
    public String toString() {
        return id + " - " + name + " (" + department + ")";
    }
}
