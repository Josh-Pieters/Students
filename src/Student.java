public class Student
{
    public String studentName;
    public String studentNumber;
    public int markOne;
    public int markTwo;
    public int assignmentMark;
    public int examMark;

    public String getStudentName()
    {
        return studentName;
    }

    public String getStudentNumber()
    {
        return studentNumber;
    }

    public int getMarkOne()
    {
        return markOne;
    }

    public int getMarkTwo()
    {
        return markTwo;
    }

    public int getAssignmentMark()
    {
        return assignmentMark;
    }

    public int getExamMark()
    {
        return examMark;
    }

    public void setStudentName(String studentName)
    {
        this.studentName = studentName;
    }

    public void setStudentNumber(String studentNumber)
    {
        this.studentNumber = studentNumber;
    }

    public void setMarkOne(int markOne)
    {
        this.markOne = markOne;
    }

    public void setMarkTwo(int markTwo)
    {
        this.markTwo = markTwo;
    }

    public void setAssignmentMark(int assignmentMark)
    {
        this.assignmentMark = assignmentMark;
    }

    public void setExamMark(int examMark)
    {
        this.examMark = examMark;
    }

    public double calculateDPMark(int mark1, int mark2, int assignmentMark)
    {
        double dpMark = (double) (mark1 + mark1 + assignmentMark) / 3;
        return dpMark;
    }

    public double calculateFinalMark(int examMark, double dpMark)
    {
        double finalMark = (examMark * 0.6) + (dpMark * 0.4);
        return finalMark;
    }

}
