package controller;

	import org.springframework.web.bind.annotation.*;

	import java.util.ArrayList;
	import java.util.List;

	@RestController
	@RequestMapping("/students") // Base URL
	public class Annotationcontroller {

	    // In-memory list to act as a database
	    private List<model.Student> studentList = new ArrayList<>();

	    // 1. CREATE - Add a new student
	    @PostMapping
	    public String addStudent(@RequestBody model.Student student) {
	        studentList.add(student);
	        return "Student added successfully!";
	    }

	    // 2. READ - Get all students
	    @GetMapping
	    public List<model.Student> getAllStudents() {
	        return studentList;
	    }

	    // 3. UPDATE - Update a student by ID
	    @PutMapping("/{id}")
	    
	    public String updateStudent(@PathVariable int id, @RequestBody model.Student updatedStudent) {
	        for (model.Student s : studentList) {
	            if (s.getId() == id) {
	                // Ella fields-aiyum update seiya vendum
	                s.setName(updatedStudent.getName());
	                s.setCourse(updatedStudent.getCourse());
	                s.setcollege(updatedStudent.getcollege());
	                s.setdept(updatedStudent.getdept());
	                s.setcity(updatedStudent.getcity());
	                
	                
	                return "Student updated successfully!";
	            }
	        }
	        return "Student not found!";
	    }
	    // 4. DELETE - Remove a student by ID
	    @DeleteMapping("/{id}")
	    public String deleteStudent(@PathVariable int id) {
	        studentList.removeIf(s -> s.getId() == id);
	        return "Student deleted successfully!";
	    }
	}

