package CourseEnrollmentSystem;

public class OnlineCourse extends Course implements OnlineCourseInterface{

    public OnlineCourse(String courseId,int fee)
    {
        this.setCourseId(courseId);
        this.setFee(fee);
    }
    public OnlineCourse()
    {

    }

}