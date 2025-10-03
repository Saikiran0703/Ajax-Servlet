package model;

public class Student {
	
	private int sid;
	private String sname;
	private String scourse;
	private double sfees;
	public int getSid() {
		return sid;
	}
	public void setSid(int sid) {
		this.sid = sid;
	}
	public String getSname() {
		return sname;
	}
	public void setSname(String sname) {
		this.sname = sname;
	}
	public String getScourse() {
		return scourse;
	}
	public void setScourse(String scourse) {
		this.scourse = scourse;
	}
	public double getSfees() {
		return sfees;
	}
	public void setSfees(double sfees) {
		this.sfees = sfees;
	}
	public Student( String sname, String scourse, double sfees) {
		super();
		
		this.sname = sname;
		this.scourse = scourse;
		this.sfees = sfees;
	}
	
	
	 public Student(int sid, String sname, String scourse, double sfees) {
	        super();
	        this.sid = sid;
	        this.sname = sname;
	        this.scourse = scourse;
	        this.sfees = sfees;
	    }
	public Student() {
		super();
		// TODO Auto-generated constructor stub
	}
	

}
