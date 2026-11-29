package main.ngooperation.dilir_2411754.model_class;

import java.io.Serializable;
import java.time.LocalDate;

public class Attendance implements Serializable {
    private String employeeName;
    private LocalDate attendanceDate;
    private String department;
    private String status;

    public Attendance(String employeeName, LocalDate attendanceDate, String department, String status) {
        this.employeeName = employeeName;
        this.attendanceDate = attendanceDate;
        this.department = department;
        this.status = status;
    }

    public String getEmployeeName() {
        return employeeName;
    }

    public void setEmployeeName(String employeeName) {
        this.employeeName = employeeName;
    }

    public LocalDate getAttendanceDate() {
        return attendanceDate;
    }

    public void setAttendanceDate(LocalDate attendanceDate) {
        this.attendanceDate = attendanceDate;
    }

    public String getDepartment() {
        return department;
    }

    public void setDepartment(String department) {
        this.department = department;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    @Override
    public String toString() {
        return "Attendance{" +
                "employeeName='" + employeeName + '\'' +
                ", attendanceDate=" + attendanceDate +
                ", department='" + department + '\'' +
                ", status='" + status + '\'' +
                '}';
    }
}
