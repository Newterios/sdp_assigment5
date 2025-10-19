package main;

import decorator.*;
import facade.EducationPlatformFacade;

public class Main {
    public static void main(String[] args) {
        System.out.println("=== Online Education Platform ===");

        // Demonstrate Decorator Pattern with different notification configurations
        System.out.println("\n--- Testing Notification System (Decorator Pattern) ---");

        // Basic notification only
        Notification basicNotification = new BasicNotification();
        testNotificationSystem(basicNotification, "Basic");

        // Email + SMS notification
        Notification emailSmsNotification = new SMSNotificationDecorator(
                new EmailNotificationDecorator(new BasicNotification())
        );
        testNotificationSystem(emailSmsNotification, "Email + SMS");

        // All notification types
        Notification allNotifications = new PushNotificationDecorator(
                new SMSNotificationDecorator(
                        new EmailNotificationDecorator(new BasicNotification())
                )
        );
        testNotificationSystem(allNotifications, "All Channels");

        // Demonstrate Facade Pattern for course enrollment
        System.out.println("\n--- Testing Course Enrollment (Facade Pattern) ---");

        // Create facade with notification service
        EducationPlatformFacade platform = new EducationPlatformFacade(allNotifications);

        // Display available options
        platform.displayAvailableCourses();
        platform.displayAvailableUsers();

        // Test enrollments
        System.out.println("\n--- Enrollment Test Cases ---");

        // Successful enrollment
        boolean success1 = platform.enrollInCourse("user1", "java101", "Credit Card");
        System.out.println("Enrollment result: " + (success1 ? "SUCCESS" : "FAILED"));

        System.out.println("\n--- Another Enrollment ---");
        // Another enrollment
        boolean success2 = platform.enrollInCourse("user2", "python101", "PayPal");
        System.out.println("Enrollment result: " + (success2 ? "SUCCESS" : "FAILED"));

        // Failed enrollment (non-existent user)
        System.out.println("\n--- Failed Enrollment Test ---");
        boolean success3 = platform.enrollInCourse("user999", "java101", "Credit Card");
        System.out.println("Enrollment result: " + (success3 ? "SUCCESS" : "FAILED"));
    }

    private static void testNotificationSystem(Notification notification, String testName) {
        System.out.println("\nTesting: " + testName);
        System.out.println("Notification type: " + notification.getDescription());
        notification.send("Test message: Welcome to our platform!");
    }
}