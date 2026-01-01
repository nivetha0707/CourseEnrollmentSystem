package CourseEnrollmentSystem;

public class Student implements StudentInterface{
    private int duration;
    private String courseType;
    private CourseInterface onlineCourse;
    private CourseInterface offlineCourse;
    public Student(String courseType,int duration)
    {
        this.courseType=courseType;
        this.duration=duration;
    }
    public Student()
    {

    }
    public int getDuration() {
        return duration;
    }
    public void setDuration(int duration) {
        this.duration = duration;
    }

    public String getCourseType() {
        return courseType;
    }
    public void setCourseType(String courseType) {
        this.courseType = courseType;
    }



    public CourseInterface getOnlineCourse() {
        return onlineCourse;
    }

    public void setOnlineCourse(CourseInterface onlineCourse) {
        this.onlineCourse = onlineCourse;
    }

    public CourseInterface getOfflineCourse() {
        return offlineCourse;
    }

    public void setOfflineCourse(CourseInterface offlineCourse) {
        this.offlineCourse = offlineCourse;
    }
}