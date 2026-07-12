package week04.courseregistration;

public class Course {
    private String courseCode;
    private String courseName;
    private Student[] students = new Student[10];
    private int count;

    public String getCourseCode() {
        return courseCode;
    }

    public void setCourseCode(String courseCode) {
        this.courseCode = courseCode;
    }

    public String getCourseName() {
        return courseName;
    }

    public void setCourseName(String courseName) {
        this.courseName = courseName;
    }

    public Student[] getStudents() {
        return students;
    }

    public void setStudents(Student[] students) {
        this.students = students;
    }

    public int getCount() {
        return count;
    }

    public void setCount(int count) {
        this.count = count;
    }
    
    public Course(String courseCode, String courseName){
        this.courseCode = courseCode;
        this.courseName = courseName;
    }
    
    public Course(){
    
    }
    
    public void register(Student newStudent){
        students[count] = newStudent;
        count++;
    }
    
    public void showStudent(){
        for (int i = 0; i < count; i++) {
            Student student = students[i];
            student.printInfo();
        }
    }
    public void printInfo(){
        System.out.println("Course: " + courseCode);
        System.out.println(courseName);
    }
}
