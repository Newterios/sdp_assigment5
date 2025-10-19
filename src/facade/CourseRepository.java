package facade;

import domain.Course;
import java.util.HashMap;
import java.util.Map;

public class CourseRepository {
    private Map<String, Course> courses;

    public CourseRepository() {
        this.courses = new HashMap<>();
        initializeCourses();
    }

    private void initializeCourses() {
        courses.put("java101", new Course("java101", "Java Programming", "Learn Java from scratch", 99.99));
        courses.put("python101", new Course("python101", "Python Basics", "Introduction to Python", 79.99));
        courses.put("webdev", new Course("webdev", "Web Development", "Full stack web development", 129.99));
    }

    public Course findCourseById(String courseId) {
        return courses.get(courseId);
    }

    public boolean courseExists(String courseId) {
        return courses.containsKey(courseId);
    }
}