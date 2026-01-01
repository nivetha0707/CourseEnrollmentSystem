package CourseEnrollmentSystem;

public abstract class Course implements CourseInterface{
    private int fee;
    private String courseId;
    private StudentInterface student;

    public String getCourseId() {
        return courseId;
    }

    public void setCourseId(String courseId) {
        this.courseId = courseId;
    }

    public int getFee() {
        return fee;
    }

    public void setFee(int fee) {
        this.fee = fee;
    }
    public void enroll()
    {
        this.setFee(this.getFee()*student.getDuration());
        System.out.print(" Enrolled for :");
        System.out.print(student.getDuration());

    }
    public StudentInterface getStudent() {
        return student;
    }

    public void setStudent(StudentInterface student) {
        this.student = student;
    }
}