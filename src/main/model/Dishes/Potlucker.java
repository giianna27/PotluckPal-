package model.Dishes;

//Represents a potlucker who is an attendee at the potluck. Potluckers have a name. 
public class Potlucker {
    private String potluckerName;
    private boolean attendance; 

    //Creates a potlucker with a name and FALSE to whether or not they are attending the potluck 
    public Potlucker(String potluckerName) {
        this.potluckerName = potluckerName;
        this.attendance = false;
    }

    //EFFECTS: returns the attendee's attendance status; false = not coming, true = coming
    public boolean attendance() {
        return this.attendance;
    }

    //MODIFIES: this 
    //EFFECTS: changes the status of a potluckers to true, indicating that they are coming 
    //         to the potluck 
    public void confirmAttendance() {
        this.attendance = true;
    }

    //MODIFIES: this 
    //EFFECTS: changes the status of a potluckers to false, indicating that they are not coming 
    //         to the potluck 
    public void cancelAttendance() {
        this.attendance = false;
    }

    public String getPotluckerName() {
        return potluckerName;
    }
}
