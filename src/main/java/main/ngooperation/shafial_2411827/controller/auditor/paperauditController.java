package main.ngooperation.shafial_2411827.controller.auditor;

import javafx.event.ActionEvent;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.text.Text;
import main.ngooperation.BinaryFileReadWrite;
import main.ngooperation.mamun_2430986.Model.NonUser.ProjectSchedule;

import java.time.LocalDate;
import java.util.ArrayList;

public class paperauditController
{


    String ScheduleBinFile = "ProjectSchedules.bin";
    @javafx.fxml.FXML
    private Label lavalviw;
    @javafx.fxml.FXML
    private TableView<ProjectSchedule> TableView;
    @javafx.fxml.FXML
    private TableColumn<ProjectSchedule,String> AssingedCL;
    @javafx.fxml.FXML
    private TableColumn<ProjectSchedule,String> ProjectIdCL;
    @javafx.fxml.FXML
    private TableColumn<ProjectSchedule,String> statusCL;
    @javafx.fxml.FXML
    private TableColumn<ProjectSchedule, LocalDate> PlanedCL;
    @javafx.fxml.FXML
    private TableColumn<ProjectSchedule,String> OcationCL;
    @javafx.fxml.FXML
    private TableColumn<ProjectSchedule,String> ACtivitesCL;
    @javafx.fxml.FXML
    private TableColumn<ProjectSchedule, String> ScuduleCL;

    @javafx.fxml.FXML
    public void initialize() {
        //init
        AssingedCL.setCellValueFactory(new PropertyValueFactory<ProjectSchedule,String>("assignedTeam"));
        ProjectIdCL.setCellValueFactory(new PropertyValueFactory<ProjectSchedule,String>("projectId"));
        statusCL.setCellValueFactory(new PropertyValueFactory<ProjectSchedule,String>("status"));
        PlanedCL.setCellValueFactory(new PropertyValueFactory<ProjectSchedule, LocalDate>("plannedDate"));
        OcationCL.setCellValueFactory(new PropertyValueFactory<ProjectSchedule,String>("Location"));
        ACtivitesCL.setCellValueFactory(new PropertyValueFactory<ProjectSchedule,String>("activity"));
        ScuduleCL.setCellValueFactory(new PropertyValueFactory<ProjectSchedule,String>("scheduleId"));




        ArrayList<Object> readList = BinaryFileReadWrite.ReadObject(ScheduleBinFile);
        for(Object obj: readList){
            if(obj instanceof ProjectSchedule p){
                TableView.getItems().add(p);
            }
        }
    }
}