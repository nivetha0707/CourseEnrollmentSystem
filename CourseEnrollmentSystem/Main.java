package CourseEnrollmentSystem;
import java.math.BigInteger;
import java.util.Scanner;
public class Main {
    public static void main(String arrgs[])
    {
        StudentInterface s1=new Student("Online",3);
        StudentInterface s2=new Student();
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter a Course Duration");
        BigInteger inputduration=new BigInteger(sc.nextLine());
        System.out.println("Enter a  your Course Type");
        String inputcourse=sc.nextLine();
        s2.setCourseType(inputcourse);
        s2.setDuration(inputduration.intValue());
        if(s1.getCourseType().equals("Online")){
            CourseInterface oc=new OnlineCourse("1ZZA",1000);
            oc.setStudent(s1);
            oc.enroll();
            s1.setOnlineCourse(oc);
            System.out.println(s1.getOnlineCourse().getCourseId());
            System.out.println(s1.getOnlineCourse().getFee());

        }
        else
        {
            CourseInterface of=new OfflineCourse();
            of.setCourseId("SNSN");
            of.setFee(10000);
            of.setStudent(s1);
            of.enroll();
            s1.setOfflineCourse(of);
            System.out.println(s1.getOfflineCourse().getCourseId());
            System.out.println(s1.getOfflineCourse().getFee());

        }

        if(s2.getCourseType().equals("Online")){
            CourseInterface oc=new OnlineCourse("NSNS",9000);
            oc.setStudent(s2);
            oc.enroll();
            s2.setOnlineCourse(oc);
            System.out.println(s1.getOnlineCourse().getCourseId());
            System.out.println(s1.getOnlineCourse().getFee());

        }
        else
        {
            CourseInterface of=new OfflineCourse();
            of.setCourseId("1QWEE");
            of.setFee(2000);
            of.setStudent(s2);
            of.enroll();
            s2.setOfflineCourse(of);
            System.out.println(s2.getOfflineCourse().getCourseId());
            System.out.println(s2.getOfflineCourse().getFee());
        }
    }
}