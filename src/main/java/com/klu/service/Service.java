package com.klu.service;


	
	import com.klu.model.Course;
	

	import java.util.*;

	@org.springframework.stereotype.Service
	public class Service {

	    private List<Course> courseList = new ArrayList<>();

	    public Course addCourse(Course course) {
	        courseList.add(course);
	        return course;
	    }

	    public List<Course> getAllCourses() {
	        return courseList;
	    }

	    public Optional<Course> getCourseById(int id) {
	        return courseList.stream()
	                .filter(c -> c.getCourseId() == id)
	                .findFirst();
	    }

	    public boolean updateCourse(int id, Course updatedCourse) {
	        for (Course c : courseList) {
	            if (c.getCourseId() == id) {
	                c.setTitle(updatedCourse.getTitle());
	                c.setDuration(updatedCourse.getDuration());
	                c.setFee(updatedCourse.getFee());
	                return true;
	            }
	        }
	        return false;
	    }

	    public boolean deleteCourse(int id) {
	        return courseList.removeIf(c -> c.getCourseId() == id);
	    }

	    public List<Course> searchByTitle(String title) {
	        List<Course> result = new ArrayList<>();
	        for (Course c : courseList) {
	            if (c.getTitle().toLowerCase().contains(title.toLowerCase())) {
	                result.add(c);
	            }
	        }
	        return result;
	    }
	}

