import java.time.LocalDate;

public class MemberClassRegistration {
    private String memberID;
    private String classID;
    private String status;
    private LocalDate registrationDate;

    public MemberClassRegistration(String memberID, String classID, LocalDate date ,String status){
        this.memberID = memberID;
        this.classID = classID;
        this.status = status;
        this.registrationDate = date;
    }

    //Description: Returns the id of the member.
    public String getMemberID(){
        return memberID;
    } 

    // Description: Returns the id of the class.
    public String getClassID(){
        return classID;
    }

    // Description: set status of registration("active" or "cancelled")
    public void setRegitrationStatus(String status){
        if (status.equalsIgnoreCase("active")) {
            this.status = "active";
            return;
        }

        if (status.equalsIgnoreCase("cancelled")) {
            this.status = "cancelled";
            return;
        }

        System.out.println("Invalid status!Failed to change status.");
    }

   //Description returns the date of registration.
    public LocalDate getRegistrationDate () {
        return registrationDate;
    }

    //Description: Returns a concatenated string (memberID + classID) to uniquely identify the class registration.
    public String getSearchKey(){
        return (memberID + classID).replaceAll("\\s+", "");
    } 

    //Description: Returns the class registration information in a comma-separated format
    public String lineRepresentation(){
        return memberID + "," + classID + "," + registrationDate + "," + status;
    } 
    
}
