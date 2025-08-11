public class FullTime extends Student implements IStudent
{
    public int attendanceHours;

    public int getAttendanceHours()
    {
        return attendanceHours;
    }

    public void setAttendanceHours(int attendanceHours)
    {
        this.attendanceHours = attendanceHours;
    }

    @Override
    public void calculateDPMark() {

    }

    @Override
    public void calculateFinalMark() {

    }
}
