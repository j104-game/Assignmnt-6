public class student{ 
    String name; 
    String year; 
    double gpa; 
    int id; 
    
    public student(String n, String y, double g, int i){ 
    name = n; 
    year = y; 
    gpa = g; 
    id = i; 
    
    } 
    // Checks whether the student qualifies for honor roll
    public boolean isHonorRoll() {
        if (gpa > 3.6) {
            return true;
        }
        else {
            return false;
        }
    }

    // Checks whether the student gets free lunch
    public boolean getsFreeLunch(int randomStudentID) {
        if (id == randomStudentID) {
            return true;
        }
        else {
            return false;
        }
    }
}

/* This was good practice for creating a second java file that the first one reads off of. */
