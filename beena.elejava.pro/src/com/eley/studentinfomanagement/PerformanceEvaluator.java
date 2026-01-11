package com.eley.studentinfomanagement;

public class PerformanceEvaluator implements PerformanceEvaluation {
	@Override
	public String compareBoth(StudentInfo s1, StudentInfo s2) {
		if (s1.getCgpa() > s2.getCgpa())
			return s1.getName() + " performs better.";
		else if (s2.getCgpa() > s1.getCgpa())
			return s2.getName() + " performs better.";
		return "Both have equal performance.";
	}
}
