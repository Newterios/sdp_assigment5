package facade;

import domain.Course;
import domain.User;

public class EnrollmentManager {
    public boolean enrollUserInCourse(User user, Course course) {
        System.out.println("Enrolling user " + user.getName() + " in course: " + course.getTitle());

        // Check if user can be enrolled
        if (canEnroll(user, course)) {
            System.out.println("Enrollment successful for " + user.getName() + " in " + course.getTitle());
            return true;
        } else {
            System.out.println("Enrollment failed for " + user.getName() + " in " + course.getTitle());
            return false;
        }
    }

    private boolean canEnroll(User user, Course course) {
        // Add any enrollment logic here (prerequisites, capacity, etc.)
        return true; // Simplified for example
    }
}