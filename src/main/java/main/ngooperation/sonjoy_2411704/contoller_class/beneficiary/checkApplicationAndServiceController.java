package main.ngooperation.sonjoy_2411704.contoller_class.beneficiary;

import javafx.event.ActionEvent;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import main.ngooperation.BinaryFileReadWrite;
import main.ngooperation.sonjoy_2411704.model_class.Beneficiary;
import main.ngooperation.sonjoy_2411704.model_class.NGOApplication;

import java.time.LocalDate;
import java.util.ArrayList;

public class checkApplicationAndServiceController
{
    @javafx.fxml.FXML
    private TableColumn<NGOApplication,Integer> applicationIdTable;
    @javafx.fxml.FXML
    private TableColumn<NGOApplication,String> statusTable;
    @javafx.fxml.FXML
    private ComboBox<String> programCB;
    @javafx.fxml.FXML
    private ComboBox<String> statusFilterCB;
    @javafx.fxml.FXML
    private TableColumn<NGOApplication, LocalDate> dateTable;
    @javafx.fxml.FXML
    private TableColumn<NGOApplication,String> programTable;
    @javafx.fxml.FXML
    private TableView<NGOApplication> tableview;
    @javafx.fxml.FXML
    private TextField applicationIdTF;
    Alert a;
    Alert b;
    ArrayList<Object> readList;


    @javafx.fxml.FXML
    public void initialize() {
        a = new Alert(Alert.AlertType.INFORMATION);
        b = new Alert(Alert.AlertType.ERROR);
        //readList = new ArrayList<NGOApplication>();


        programCB.getItems().addAll("Education Support Program","Health Support Program","Housing Support Program","Woman Empowerment Program");
        statusFilterCB.getItems().addAll("Pending","Approved","Reject");

        applicationIdTable.setCellValueFactory(new PropertyValueFactory<NGOApplication,Integer>("applicationId"));
        statusTable.setCellValueFactory(new PropertyValueFactory<NGOApplication,String>("status"));
        programTable.setCellValueFactory(new PropertyValueFactory<NGOApplication,String>("program"));
        dateTable.setCellValueFactory(new PropertyValueFactory<NGOApplication,LocalDate>("date"));
    }



    @javafx.fxml.FXML
    public void searchOnAction(ActionEvent actionEvent) {
        readList = BinaryFileReadWrite.ReadObject("NGOApplication.bin");

        /*for(Object i:readList ){
            tableview.getItems().add((NGOApplication) i);
        }*/

    }

    @javafx.fxml.FXML
    public void checkApplicationAndServiceOnAction(ActionEvent actionEvent) {
    }

    @javafx.fxml.FXML
    public void skillDevelopmentProgramOnAction(ActionEvent actionEvent) {
    }

    @javafx.fxml.FXML
    public void materialAssistanceOnAction(ActionEvent actionEvent) {
    }

    @javafx.fxml.FXML
    public void updateInformationOnAction(ActionEvent actionEvent) {
    }

    @javafx.fxml.FXML
    public void communityServiceOnAction(ActionEvent actionEvent) {
    }

    @javafx.fxml.FXML
    public void reportNgoServiceProblemOnAction(ActionEvent actionEvent) {
    }

    @javafx.fxml.FXML
    public void submitServiceFeedbackOnAction(ActionEvent actionEvent) {
    }

    @javafx.fxml.FXML
    public void applyNgoProgramOnAction(ActionEvent actionEvent) {
    }
}