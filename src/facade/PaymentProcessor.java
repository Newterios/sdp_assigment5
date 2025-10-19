package facade;

import domain.Course;
import domain.User;

public class PaymentProcessor {
    public boolean processPayment(User user, Course course, String paymentMethod) {
        System.out.println("Processing payment for user: " + user.getName());
        System.out.println("Course: " + course.getTitle());
        System.out.println("Amount: $" + course.getPrice());
        System.out.println("Payment method: " + paymentMethod);

        // Simulate payment processing
        boolean paymentSuccess = simulatePayment();

        if (paymentSuccess) {
            System.out.println("Payment successful!");
            return true;
        } else {
            System.out.println("Payment failed!");
            return false;
        }
    }

    private boolean simulatePayment() {
        // In real implementation, this would integrate with payment gateway
        return Math.random() > 0.1; // 90% success rate for simulation
    }
}