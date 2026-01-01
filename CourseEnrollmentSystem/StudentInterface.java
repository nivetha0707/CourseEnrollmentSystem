package CourseEnrollmentSystem;

public interface StudentInterface {
    public int getDuration();
    public void setDuration(int duration);

    public String getCourseType();
    public void setCourseType(String courseType);

    public CourseInterface getOnlineCourse();

    public void setOnlineCourse(CourseInterface onlineCourse);

    public CourseInterface getOfflineCourse();

    public void setOfflineCourse(CourseInterface offlineCourse);
}