package CourseEnrollmentSystem;

public class OfflineCourse extends Course implements OfflineCourseInterface{


    public OfflineCourse(String courseId,int fee)
    {
        this.setFee(fee);
        this.setCourseId(courseId);
    }
    public OfflineCourse()
    {

    }
}