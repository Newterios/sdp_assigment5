package facade;

import decorator.Notification;
import domain.Course;
import domain.User;

public class EducationPlatformFacade {
    private CourseRepository courseRepository;
    private UserRepository userRepository;
    private PaymentProcessor paymentProcessor;
    private EnrollmentManager enrollmentManager;
    private Notification notificationService;

    public EducationPlatformFacade(Notification notificationService) {
        this.courseRepository = new CourseRepository();
        this.userRepository = new UserRepository();
        this.paymentProcessor = new PaymentProcessor();
        this.enrollmentManager = new EnrollmentManager();
        this.notificationService = notificationService;
    }

    public boolean enrollInCourse(String userId, String courseId, String paymentMethod) {
        System.out.println("=== Starting enrollment process ===");

        // Validate user and course
        User user = userRepository.findUserById(userId);
        Course course = courseRepository.findCourseById(courseId);

        if (user == null) {
            System.out.println("Error: User not found");
            return false;
        }

        if (course == null) {
            System.out.println("Error: Course not found");
            return false;
        }

        // Process payment
        boolean paymentSuccess = paymentProcessor.processPayment(user, course, paymentMethod);
        if (!paymentSuccess) {
            return false;
        }

        // Enroll user
        boolean enrollmentSuccess = enrollmentManager.enrollUserInCourse(user, course);
        if (!enrollmentSuccess) {
            return false;
        }

        // Send notification
        String notificationMessage = "You have been successfully enrolled in: " + course.getTitle();
        notificationService.send(notificationMessage);

        System.out.println("=== Enrollment process completed ===");
        return true;
    }

    public void displayAvailableCourses() {
        System.out.println("\n=== Available Courses ===");
        System.out.println("1. java101 - Java Programming - $99.99");
        System.out.println("2. python101 - Python Basics - $79.99");
        System.out.println("3. webdev - Web Development - $129.99");
    }

    public void displayAvailableUsers() {
        System.out.println("\n=== Available Users ===");
        System.out.println("1. user1 - John Doe");
        System.out.println("2. user2 - Jane Smith");
    }
}