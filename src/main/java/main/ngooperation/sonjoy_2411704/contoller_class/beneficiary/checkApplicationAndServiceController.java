package main.ngooperation.sonjoy_2411704.contoller_class.beneficiary;

import javafx.event.ActionEvent;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.stage.Stage;
import main.ngooperation.BinaryFileReadWrite;
import main.ngooperation.HelloApplication;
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

        applicationIdTable.setCellValueFactory(new PropertyValueFactory<NGOApplication,Integer>("applicationID"));
        statusTable.setCellValueFactory(new PropertyValueFactory<NGOApplication,String>("status"));
        programTable.setCellValueFactory(new PropertyValueFactory<NGOApplication,String>("programType"));
        dateTable.setCellValueFactory(new PropertyValueFactory<NGOApplication,LocalDate>("requestDate"));
    }



    @javafx.fxml.FXML
    public void searchOnAction(ActionEvent actionEvent) {

//        try {
//            FXMLLoader fxmlLoader = new FXMLLoader(HelloApplication.class.getResource("/main/ngooperation/sonjoy_2411704/beneficiary/updatePersonalAndHouseholdInformationview.fxml"));
//            Scene scene = new Scene(fxmlLoader.load());
//            Stage stage = (Stage) ((Node) actionEvent.getSource()).getScene().getWindow();
//            stage.setTitle("");
//            stage.setScene(scene);
//            stage.show();
//
//        } catch (Exception e) {
//            e.printStackTrace();
//        }

        readList = BinaryFileReadWrite.ReadObject("NGOApplication.bin");
        System.out.println(readList);

        for(Object i:readList){
            if(i instanceof NGOApplication n){
                tableview.getItems().add(n);
            }

        }

    }

    @javafx.fxml.FXML
    public void checkApplicationAndServiceOnAction(ActionEvent actionEvent) {

    }

    @javafx.fxml.FXML
    public void skillDevelopmentProgramOnAction(ActionEvent actionEvent) {
        try {
            FXMLLoader fxmlLoader = new FXMLLoader(HelloApplication.class.getResource("/main/ngooperation/sonjoy_2411704/beneficiary/enrollSkillDevelopmentProgramview.fxml"));
            Scene scene = new Scene(fxmlLoader.load());
            Stage stage = (Stage) ((Node) actionEvent.getSource()).getScene().getWindow();
            stage.setTitle("");
            stage.setScene(scene);
            stage.show();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @javafx.fxml.FXML
    public void materialAssistanceOnAction(ActionEvent actionEvent) {
        try {
            FXMLLoader fxmlLoader = new FXMLLoader(HelloApplication.class.getResource("/main/ngooperation/sonjoy_2411704/beneficiary/receiveAssistanceview.fxml"));
            Scene scene = new Scene(fxmlLoader.load());
            Stage stage = (Stage) ((Node) actionEvent.getSource()).getScene().getWindow();
            stage.setTitle("");
            stage.setScene(scene);
            stage.show();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @javafx.fxml.FXML
    public void updateInformationOnAction(ActionEvent actionEvent) {
        try {
            FXMLLoader fxmlLoader = new FXMLLoader(HelloApplication.class.getResource("/main/ngooperation/sonjoy_2411704/beneficiary/updatePersonalAndHouseholdInformationview.fxml"));
            Scene scene = new Scene(fxmlLoader.load());
            Stage stage = (Stage) ((Node) actionEvent.getSource()).getScene().getWindow();
            stage.setTitle("");
            stage.setScene(scene);
            stage.show();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @javafx.fxml.FXML
    public void communityServiceOnAction(ActionEvent actionEvent) {
        try {
            FXMLLoader fxmlLoader = new FXMLLoader(HelloApplication.class.getResource("/main/ngooperation/sonjoy_2411704/beneficiary/availableHealthServiceview.fxml"));
            Scene scene = new Scene(fxmlLoader.load());
            Stage stage = (Stage) ((Node) actionEvent.getSource()).getScene().getWindow();
            stage.setTitle("");
            stage.setScene(scene);
            stage.show();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @javafx.fxml.FXML
    public void reportNgoServiceProblemOnAction(ActionEvent actionEvent) {
        try {
            FXMLLoader fxmlLoader = new FXMLLoader(HelloApplication.class.getResource("/main/ngooperation/sonjoy_2411704/beneficiary/reportProblemview.fxml"));
            Scene scene = new Scene(fxmlLoader.load());
            Stage stage = (Stage) ((Node) actionEvent.getSource()).getScene().getWindow();
            stage.setTitle("");
            stage.setScene(scene);
            stage.show();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @javafx.fxml.FXML
    public void submitServiceFeedbackOnAction(ActionEvent actionEvent) {
        try {
            FXMLLoader fxmlLoader = new FXMLLoader(HelloApplication.class.getResource("/main/ngooperation/sonjoy_2411704/beneficiary/submitFeedbackAboutServiceview.fxml"));
            Scene scene = new Scene(fxmlLoader.load());
            Stage stage = (Stage) ((Node) actionEvent.getSource()).getScene().getWindow();
            stage.setTitle("");
            stage.setScene(scene);
            stage.show();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @javafx.fxml.FXML
    public void applyNgoProgramOnAction(ActionEvent actionEvent) {
        try {
            FXMLLoader fxmlLoader = new FXMLLoader(HelloApplication.class.getResource("/main/ngooperation/sonjoy_2411704/beneficiary/applyForNgoSupportProgramview.fxml"));
            Scene scene = new Scene(fxmlLoader.load());
            Stage stage = (Stage) ((Node) actionEvent.getSource()).getScene().getWindow();
            stage.setTitle("");
            stage.setScene(scene);
            stage.show();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}