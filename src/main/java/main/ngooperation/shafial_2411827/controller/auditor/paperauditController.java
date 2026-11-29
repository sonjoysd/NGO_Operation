package main.ngooperation.shafial_2411827.controller.auditor;

import javafx.event.ActionEvent;
import javafx.scene.control.*;
import javafx.scene.text.Text;

public class paperauditController
{


    String ScheduleBinFile = "ProjectSchedules.bin";
    @javafx.fxml.FXML
    private CheckBox IncludeRecomdetionCm;
    @javafx.fxml.FXML
    private TableColumn ObservationCL;
    @javafx.fxml.FXML
    private TableColumn FindingsIdCL;
    @javafx.fxml.FXML
    private ComboBox ProjectCB;
    @javafx.fxml.FXML
    private ComboBox RiskCB;
    @javafx.fxml.FXML
    private ComboBox AuditScopeCB;
    @javafx.fxml.FXML
    private TextArea ReviewTA;
    @javafx.fxml.FXML
    private DatePicker PerioEnddDP;
    @javafx.fxml.FXML
    private TableColumn StatusCL;
    @javafx.fxml.FXML
    private TableColumn RiskCL;
    @javafx.fxml.FXML
    private TableColumn SourceCL;
    @javafx.fxml.FXML
    private Text Select;
    @javafx.fxml.FXML
    private Label lavalviw;
    @javafx.fxml.FXML
    private DatePicker PeriodDP;
    @javafx.fxml.FXML
    private TextArea EnterPolicyTA;
    @javafx.fxml.FXML
    private ComboBox FindingCetagoryCB;
    @javafx.fxml.FXML
    private TableView TableView;

    @javafx.fxml.FXML
    public void initialize() {
    }

    @javafx.fxml.FXML
    public void PreviewOnAction(ActionEvent actionEvent) {
    }

    @javafx.fxml.FXML
    public void GeneratFindingOnAction(ActionEvent actionEvent) {
    }

    @javafx.fxml.FXML
    public void ExportReportOnAction(ActionEvent actionEvent) {
    }
}