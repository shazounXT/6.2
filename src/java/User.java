

import java.io.Serializable;


public class User implements Serializable {
    private String email;
    private String firstName;
    private String lastName;
    private String dateOfBirth;
    private String heardFrom;
    private String announcement;
    private String emailAnnouncement;
    private String contact;
    
    public User() {
        email = "";
        firstName = "";
        lastName = "";
        dateOfBirth="";
        heardFrom="";
        announcement="";
        emailAnnouncement="";
        contact="";
    }
    
    public User(String email, String firstName, String lastName,String dateOfBirth,String hearFrom,String announcement,String emailAnnouncement,String contact) {
        this.email = email;
        this.firstName = firstName;
        this.lastName = lastName;
        this.dateOfBirth = dateOfBirth;
        this.heardFrom = hearFrom;
        this.announcement = announcement;
        this.emailAnnouncement = emailAnnouncement;
        this.contact = contact;
    }
    
    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getFirstName() {
        return firstName;
    }

    public void setFirstName(String firstName) {
        this.firstName = firstName;
    }

    public String getLastName() {
        return lastName;
    }

    public void setLastName(String lastName) {
        this.lastName = lastName;
    }
    
    public String getDateOfBirth(){
        return dateOfBirth;
    }
    public void setDateOfBirth(String dateOfBirth) {
        this.dateOfBirth = dateOfBirth;
    }
    
    public String getHeardFrom(){
        return heardFrom;
    }
    public void setHeardFrom(String heardFrom) {
        this.heardFrom = heardFrom;
    }
    
    public String getAnnouncement(){
        return announcement;
    }
    public void setAnnouncement(String announcement) {
        this.announcement = announcement;
    }
    
    public String getEmailAnnouncement(){
        return emailAnnouncement;
    }
    public void setEmailAnnouncement(String emailAnnouncement) {
        this.emailAnnouncement = emailAnnouncement;
    }
    
    public String getContact(){
        return contact;
    }
    public void setContact(String contact) {
        this.contact = contact;
    }
}