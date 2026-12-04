package io.github.jayeshd911.userauthservice.models;

public class Role extends BaseModel{
    private String name; //Mentor, Instructor, Admin, TA
    /*
    allowed permissions for this role
     */

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }
}
