import java.util.Random;

public class students {
    
    public static void main(String[] args) {

        // Create five students
        student student1 = new student("Alex", "Freshman", 3.8, 101);
        student student2 = new student("Sam", "Sophomore", 3.2, 102);
        student student3 = new student("Jordan", "Junior", 3.9, 103);
        student student4 = new student("Taylor", "Senior", 3.5, 104);
        student student5 = new student("Morgan", "Freshman", 3.7, 105);

        // Put students into an array
        student[] students = {student1, student2, student3, student4, student5};

        // Check honor roll for each student
        System.out.println("HONOR ROLL RESULTS");

        for (int i = 0; i < students.length; i++) {
            if (students[i].isHonorRoll()) {
                System.out.println(students[i].name + " made honor roll!");
            }
            else {
                System.out.println(students[i].name + " did not make honor roll.");
            }
        }

        // Generate a random student ID
        Random random = new Random();
        int randomStudentID = random.nextInt(5) + 101;

        System.out.println("");
        System.out.println("FREE LUNCH RESULTS");
        System.out.println("Today's randomly selected ID: " + randomStudentID);

        // Check each student against the random ID
        for (int i = 0; i < students.length; i++) {
            if (students[i].getsFreeLunch(randomStudentID)) {
                System.out.println(students[i].name + " gets free lunch today! Yay!");
            }
            else {
                System.out.println(students[i].name + " does not get free lunch today.");
            }
        }
    }

}
