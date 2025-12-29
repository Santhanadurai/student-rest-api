package model;

public class Student {

	    private int id;
	    private String name;
	    private String course;
	    private int fees;
	    private int phonenumber;

	    
	    public Student() {
	    }

	   
	    public Student(int id, String name, String course, int fees,int phonenumber) {
	        this.id = id;
	        this.name = name;
	        this.course = course;
	        this.fees =fees;
	        this.phonenumber = phonenumber;
	    }

	   
	    public int getId() {
	        return id;
	    }

	    public void setId(int id) {
	        this.id = id;
	    }

	    public String getName() {
	        return name;
	    }

	    public void setName(String name) {
	        this.name = name;
	    }

	    public String getCourse() {
	        return course;
	    }

	    public void setCourse(String course) {
	        this.course = course;
	    }


		public int getFees() {
			return fees;
		}


		public void setFees(int fees) {
			this.fees = fees;
		}


		public int getPhonenumber() {
			return phonenumber;
		}


		public void setPhonenumber(int phonenumber) {
			this.phonenumber = phonenumber;
		}
	}