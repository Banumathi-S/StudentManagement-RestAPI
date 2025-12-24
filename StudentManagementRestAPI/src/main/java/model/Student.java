package model;

public class Student {
	

	
	    private int id;
	    private String name;
	    private String course;
	    private String college;
	    private String dept;
	    private String city;
	    

	    // Constructors
	    public Student() {}

	    public Student(int id, String name, String course, String dept,String city) {
	        this.id = id;
	        this.name = name;
	        this.course =course;
	        this.college =college;
	        this.dept=dept;
	        this.city=city;
	        
	    }

	    // Getters and Setters
	    public int getId() { return id; }
	    public void setId(int id) { this.id = id; }

	    public String getName() { return name; }
	    public void setName(String name) { this.name = name; }

	    public String getCourse() { return course; }
	    public void setCourse(String course) { this.course = course; }
	    
	    public String getcollege() {return college;}
	    public void setcollege(String college) {this.college=college;}
	    
	    public String getdept() {return dept;}
	    public void setdept(String dept) {this.dept=dept;}
	    
	    public String getcity() {return city;}
	    public void setcity(String city) {this.city=city;}
	    
	   
	    
	}

