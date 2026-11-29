package main.ngooperation.dilir_2411754.controller_class.human_resources_manager;

import javafx.event.ActionEvent;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import main.ngooperation.dilir_2411754.model_class.Attendance;
import main.ngooperation.dilir_2411754.model_class.HumanResourcesManager;
import main.ngooperation.mamun_2430986.Utility.AppendableObjectOutputStream;

import java.io.*;
import java.time.LocalDate;

public class EmployeeAttendanceController
{
    @javafx.fxml.FXML
    private Label welcomeLabel;
    @javafx.fxml.FXML
    private TableView<Attendance> employeeAttendanceTV;
    @javafx.fxml.FXML
    private ComboBox<String> attendanceStatusCB;
    @javafx.fxml.FXML
    private DatePicker attendanceDateDP;
    @javafx.fxml.FXML
    private TableColumn<Attendance, LocalDate> attendanceDateTC;
    @javafx.fxml.FXML
    private TableColumn<Attendance, String> employeeNameAttendanceTC;
    @javafx.fxml.FXML
    private TableColumn<Attendance,String> departmentAttendanceTC;
    @javafx.fxml.FXML
    private TableColumn<Attendance,String> statusAttendanceTC;
    @javafx.fxml.FXML
    private TextField employeeNameAttendanceTF;
    @javafx.fxml.FXML
    private ComboBox<String> departmentAttendanceCB;

    @javafx.fxml.FXML
    public void initialize() {
        departmentAttendanceCB.getItems().addAll("Human Resources", "Finance & Accounts", "Field Operations", "Fundraising & Donor Relations", "Logistics & Procurement", "IT & Administration", "Monitoring & Evaluation");
        attendanceStatusCB.getItems().addAll("Present", "Absent", "Late");

        employeeNameAttendanceTC.setCellValueFactory(new PropertyValueFactory<Attendance, String>("employeeName"));
        attendanceDateTC.setCellValueFactory(new PropertyValueFactory<Attendance, LocalDate>("attendanceDate"));
        departmentAttendanceTC.setCellValueFactory(new PropertyValueFactory<Attendance, String>("department"));
        statusAttendanceTC.setCellValueFactory(new PropertyValueFactory<Attendance, String>("status"));
    }

    @javafx.fxml.FXML
    public void workerRoleAssignmentButton(ActionEvent actionEvent) {
    }

    @javafx.fxml.FXML
    public void saveAttendanceOA(ActionEvent actionEvent) {
        Attendance a = new Attendance(
                employeeNameAttendanceTF.getText(),
                attendanceDateDP.getValue(),
                departmentAttendanceCB.getValue(),
                attendanceStatusCB.getValue()

        );

        File attendanceFile = new File("Attendance.bin");
        FileOutputStream fos;
        ObjectOutputStream oos;
        try {
            if (attendanceFile.exists()) {
                fos = new FileOutputStream(attendanceFile, true);
                oos = new AppendableObjectOutputStream(fos);
            } else {
                fos = new FileOutputStream(attendanceFile);
                oos = new ObjectOutputStream(fos);
            }
            oos.writeObject(a);
            oos.close();
        } catch (Exception e) {
            e.printStackTrace();
        }

        employeeAttendanceTV.getItems().clear();

        try {
            FileInputStream fis = new FileInputStream(attendanceFile);
            ObjectInputStream ois = new ObjectInputStream(fis);

            while (true) {
                try {
                    Attendance at = (Attendance) ois.readObject();
                    employeeAttendanceTV.getItems().add(at);
                } catch (EOFException eof) {
                    break;
                }
            }
            ois.close();
        } catch (Exception e) {
            e.printStackTrace();
        }

    }

    @javafx.fxml.FXML
    public void leaveApprovalsButton(ActionEvent actionEvent) {
    }

    @javafx.fxml.FXML
    public void addNewWorkerButton(ActionEvent actionEvent) {
    }

    @javafx.fxml.FXML
    public void workerEvaluationReportsButton(ActionEvent actionEvent) {
    }

    @javafx.fxml.FXML
    public void promotionEvaluationsButton(ActionEvent actionEvent) {
    }

    @javafx.fxml.FXML
    public void payrollProcessingAndDistributionButton(ActionEvent actionEvent) {
    }

    @javafx.fxml.FXML
    public void workerAttendanceButton(ActionEvent actionEvent) {
    }

    @javafx.fxml.FXML
    public void resolveWorkerComplaintsButton(ActionEvent actionEvent) {
    }
}