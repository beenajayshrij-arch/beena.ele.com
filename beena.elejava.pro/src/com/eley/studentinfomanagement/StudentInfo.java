package com.eley.studentinfomanagement;

public class StudentInfo {
	private String id;
	private String name;
	private String major;
	private double cgpa;
	private int attendance; // 0–100
	private int internalMarks; // out of 50
	private String feeStatus; // yes/no/fully/partial
	private String club;

	public StudentInfo(String id, String name, String major, double cgpa, int attendance, int internalMarks,
			String feeStatus, String club) {
		this.id = id;
		this.name = name;
		this.major = major;
		this.cgpa = cgpa;
		this.attendance = attendance;
		this.internalMarks = internalMarks;
		this.feeStatus = feeStatus;
		this.club = club;
	}

	// ----- Getters & Setters (Encapsulation) -----
	public String getId() {
		return id;
	}

	public void setId(String id) {
		this.id = id;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public String getMajor() {
		return major;
	}

	public void setMajor(String major) {
		this.major = major;
	}

	public double getCgpa() {
		return cgpa;
	}

	public void setCgpa(double cgpa) {
		this.cgpa = cgpa;
	}

	public int getAttendance() {
		return attendance;
	}

	public void setAttendance(int attendance) {
		this.attendance = attendance;
	}

	public int getInternalMarks() {
		return internalMarks;
	}

	public void setInternalMarks(int internalMarks) {
		this.internalMarks = internalMarks;
	}

	public String getFeeStatus() {
		return feeStatus;
	}

	public void setFeeStatus(String feeStatus) {
		this.feeStatus = feeStatus;
	}

	public String getClub() {
		return club;
	}

	public void setClub(String club) {
		this.club = club;
	}

	// hash + equals (Hashing Topic)
	@Override
	public int hashCode() {
		return id.hashCode();
	}

	@Override
	public boolean equals(Object o) {
		if (o instanceof StudentInfo) {
			return this.id.equals(((StudentInfo) o).id);
		}
		return false;
	}

	@Override
	public String toString() {
		return id + " | " + name + " | " + major + " | CGPA:" + cgpa + " | Att:" + attendance + "% | Internal:"
				+ internalMarks + "/50 | Fee:" + feeStatus + " | Club:" + club;
	}
}
