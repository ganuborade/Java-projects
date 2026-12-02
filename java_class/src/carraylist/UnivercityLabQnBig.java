package carraylist;

import java.util.*;
public class UnivercityLabQnBig 
{
	public static void main(String[] args)
	{
		Univercity u=new Univercity();
		Student s1=new Student(401,"ram","cs");
		Student s2=new Student(402,"syam","it");
		Student s3=new Student(403,"vijay","el");
		Student s4=new Student(404,"arun","me");
		Student s5=new Student(405,"tanu","ds");
		
		u.addStudent(s1);
		u.addStudent(s2);
		u.addStudent(s3);
		u.addStudent(s4);
		u.addStudent(s5);
		
		Course c1=new Course(101,"java",2);
		Course c2=new Course(102,".net",27);
		Course c3=new Course(103,"python",42);
		
		u.addCourse(c1);
		u.addCourse(c2);
		u.addCourse(c3);
		
		
		u.enrollStudent(401, 102, 91.0);
		u.enrollStudent(402, 102, 95.0);
		u.enrollStudent(403, 101, 79.0);
		u.enrollStudent(404, 101, 80.0);
		u.enrollStudent(406, 103, 79.0);
		
		
	}

}
class Univercity
{
	Vector<Student> students;
	Vector<Course> courses;
	Vector<Enrollment> enrollments;
	
	public Univercity() 
	{
		
		this.students = new Vector<Student>();
		this.courses = new Vector<Course>();
		this.enrollments = new Vector<Enrollment>();
	}
	
	public void addStudent(Student s)
	{
		boolean exist=false;
		for(int i=0;i<students.size();i++)
		{
			if(s.equals(students.get(i)))
			{
				exist=true;
				break;
				
			}
			
		}
		if(exist==true) 
		{
			System.out.println("This student allready present in univercity data");
		}
		else
		{
			students.add(s);
			
		}
	}
	
	public void addCourse(Course c)
	{
		boolean exist=false;
		for(int i=0;i<courses.size();i++)
		{
			if(c.equals(courses.get(i)))
			{
				exist=true;
				break;
				 
			}
			
		}
		if(exist==true) 
		{
			System.out.println("This course allready present in univercity data");
		}
		else
		{
			
			courses.add(c);
			
		}
	}
	
	public void enrollStudent(int studentId,int courseId,double grade)
	{
		Student s=null;
		boolean isStudentExist=false;
		for(int i=0;i<students.size();i++)
		{
			if(students.get(i).studentId==studentId)
			{
				s = students.get(i);
				isStudentExist=true;
				break;
			}
		}
		if(isStudentExist==false)
		{
			System.out.println("Student not found.");
			return;
		}
		
		
		Course c=null;
		boolean isCourseExist=false;
		for(int i=0;i<courses.size();i++)
		{
			if(courses.get(i).courseId==courseId)
			{
				c=courses.get(i);
				isCourseExist=true;
				break;
			}
		}
		if(isCourseExist==false)
		{
			System.out.println("Course not found.");
			return;
		}
		
		
		Vector<Enrollment> v =c.enrollments;
		for(int i=0;i<v.size();i++)
		{
			if(v.get(i).student.studentId==s.studentId &&v.get(i).course.courseId==c.courseId)
			{
				System.out.println("Student allredy selected course");
				v.get(i).setGrade(grade);
				return;
			}
		}
		if(c.enrollments.size()<c.maxStudent)
		{
			Enrollment e=new Enrollment(c.enrollments.size(),s,c,grade);
			this.enrollments.add(e);
			c.enrollments.add(e);
		}
		else
		{
			System.out.println("course size reached the limit");
		}
	}
	
	public void dropEnrollment(int enrollmetId)
	{
		boolean isEnrollExist=false;
		for(int i=0;i<enrollments.size();i++)
		{
			if(enrollments.get(i).enrollmentId==enrollmetId)
			{
				isEnrollExist=true;
				enrollments.remove(i);
				for(int j=0;j<courses.size();j++)
				{
					Course c=courses.get(i);
					for(int k=0;k<enrollments.size();k++)
					{
						if(c.enrollments.get(k).enrollmentId==enrollmetId)
						{
							c.enrollments.remove(k);
							return;
						}
					}
				}
			}
		}
		if(isEnrollExist==false)
		{
			System.out.println("Enrollment not found");
		}
	}
	
	public void displayCourse()
	{
		for(int i=0;i<courses.size();i++)
		{
			Course c=courses.get(i);
			System.out.println("Course Id: "+c.courseId);
			System.out.println("Course name: "+c.courseId);
			System.out.println("Course maximum student: "+c.maxStudent);
			for(int j=0;j<c.enrollments.size();j++)
			{
				Student s=c.enrollments.get(j).student;
				System.out.println("Student name: "+s.studentName);
				System.out.println("Student dept: "+s.department);
				System.out.println("Student Grade: "+c.enrollments.get(j).grade);
			}
		}
	}
	
	public void calculateAvrageGrade(int courseId)
	{
		boolean isCourseExist=false;
		for(int i=0;i<courses.size();i++)
		{
			if(courses.get(i).courseId==courseId)
			{
				
				isCourseExist=true;
				double sum=0;
				for(int j=0;j<courses.get(i).enrollments.size();j++)
				{
					sum+=courses.get(i).enrollments.get(j).grade;
				}
				System.out.println("Avarage grade: "+(sum/courses.get(i).enrollments.size()));
				return;
			}
		}
		if(isCourseExist==false)
		{
			System.out.println("Course not found");
		}
	}
	
	
}

class Student
{
	 int studentId;
	 String studentName;
	String department;
	
	public Student(int studentId, String studentName, String department) 
	{
		
		this.studentId = studentId;
		this.studentName = studentName;
		this.department = department;
	}
	
	
	public String toString() 
	{
		return "Student [studentId=" + studentId + ", studentName=" + studentName + ", department=" + department + "]";
	}

}
class Course
{
	 int courseId;
	 String courseName;
	 int maxStudent;
	
	Vector<Enrollment> enrollments;
	
	public Course(int courseId, String courseName, int maxStudent)
	{
		
		this.courseId = courseId;
		this.courseName = courseName;
		this.maxStudent = maxStudent;
		this.enrollments = new Vector<Enrollment>();
	}
	


	public String toString() 
	{
		return "Course [courseId=" + courseId + ", courseName=" + courseName + ", maxStudent=" + maxStudent + "]";
	}

	
}
class Enrollment
{
	 int enrollmentId;
	 Student student;
	 Course course;
	 double grade;
	
	public Enrollment(int enrollmentId, Student student, Course course, double grade)
	{
		
		this.enrollmentId = enrollmentId;
		this.student = student;
		this.course = course;
		this.grade = grade;
	}
	

	public void setGrade(double grade)
	{
		this.grade = grade;
	}
	
	public String toString()
	{
		return "Enrollment [enrollmentId=" + enrollmentId + ", student Name=" + student.studentName + ", course Name=" + course.courseName + ", grade="
				+ grade + "]";
	}
	
}
