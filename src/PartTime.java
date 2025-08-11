public class PartTime extends Student implements IStudent
{
    private double attendancePercentage;

    public double getAttendancePercentage()
    {
        return attendancePercentage;
    }

    public void setAttendancePercentage(double attendancePercentage)
    {
        this.attendancePercentage = attendancePercentage;
    }

    @Override
    public void calculateDPMark() {

    }

    @Override
    public void calculateFinalMark() {

    }
}
