import javax.swing.*;
public class Main
{
    public static void main(String[] args)
    {
        String studentName;
        String studentNumber;
        int markOne;
        int markTwo;
        int assignmentMark;
        int examMark;
        double dpMark;
        double finalMark;
        int attendanceHours = 0;
        int attendancePercentage = 0;
        Student student = new Student();
        FullTime fullTime = new FullTime();
        PartTime partTime = new PartTime();

        student.setStudentName(studentName = JOptionPane.showInputDialog("Please enter student name: "));
        student.setStudentNumber(studentNumber = JOptionPane.showInputDialog("Please enter student number: "));
        student.setMarkOne(markOne = Integer.parseInt(JOptionPane.showInputDialog("Please enter first mark: ")));
        student.setMarkTwo(markTwo = Integer.parseInt(JOptionPane.showInputDialog("Please enter second mark: ")));
        student.setAssignmentMark(assignmentMark = Integer.parseInt(JOptionPane.showInputDialog("Please enter assignment mark: ")));
        student.setExamMark(examMark = Integer.parseInt(JOptionPane.showInputDialog("Please enter exam mark: ")));

        fullTime.getStudentName();
        fullTime.getStudentNumber();
        fullTime.getAttendanceHours();
        fullTime.getMarkOne();
        fullTime.getMarkTwo();
        fullTime.getAssignmentMark();
        fullTime.getExamMark();
        fullTime.setAttendanceHours(attendanceHours);

        partTime.getStudentName();
        partTime.getStudentNumber();
        partTime.getAttendancePercentage();
        partTime.getMarkOne();
        partTime.getMarkTwo();
        partTime.getAssignmentMark();
        partTime.getExamMark();
        partTime.setAttendancePercentage(attendancePercentage);



        dpMark = student.calculateDPMark(markOne, markTwo, assignmentMark);
        finalMark = student.calculateFinalMark(examMark, dpMark);
        if (finalMark>=0 & finalMark<=46)
        {
            JOptionPane.showMessageDialog(null,  student.getStudentName() +" has failed.");
        }
        else if (finalMark>=47 & finalMark<=49)
        {
            JOptionPane.showMessageDialog(null,student.getStudentName() +" has supplementary.");
        }
        else if (finalMark>=50 & finalMark<=74)
        {
            JOptionPane.showMessageDialog(null,student.getStudentName() +"has passed.");
        }
        else if (finalMark>=75)
        {
            JOptionPane.showMessageDialog(null,student.getStudentName() +" passed with a distinction.");
        }




    }
}