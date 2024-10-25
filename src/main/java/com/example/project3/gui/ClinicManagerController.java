package com.example.project3.gui;
import com.example.project3.persons.*;
import com.example.project3.clinic.*;
import com.example.project3.util.*;

import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.scene.layout.GridPane;

public class ClinicManagerController {

        // Fields for Schedule/Cancel Tab
        @FXML
        private TextField firstNameField, lastNameField;
        @FXML
        private DatePicker dobPicker, appointmentDatePicker;
        @FXML
        private ComboBox<String> providerComboBox, timeslotComboBox;
        @FXML
        private RadioButton officeRadioButton, imagingRadioButton;
        @FXML
        private Button scheduleButton, cancelButton, loadProviderButton, clearButton;
        @FXML
        private GridPane scheduleGrid;

        // Fields for Reschedule Tab
        @FXML
        private DatePicker rescheduleAppointmentDatePicker, rescheduleDobPicker;
        @FXML
        private TextField rescheduleFirstNameField, rescheduleLastNameField;
        @FXML
        private ComboBox<String> oldTimeslotComboBox, newTimeslotComboBox;
        @FXML
        private Button rescheduleButton;

        // Fields for Clinic Locations Tab
        @FXML
        private TableView<?> clinicLocationsTable;
        @FXML
        private TableColumn<?, ?> countyColumn, cityColumn, zipColumn;

        // Menu items in Menu Bar tab
        @FXML
        private MenuItem scheduleCancelMenuItem, rescheduleMenuItem;
        @FXML
        private MenuItem listByDateTimeProviderMenuItem, listByCountyDateTimeMenuItem, listByPatientDateTimeMenuItem;
        @FXML
        private MenuItem officeAppointmentsMenuItem, imagingAppointmentsMenuItem;
        @FXML
        private MenuItem providerCreditMenuItem, patientBillsMenuItem;

        // Text area at the bottom
        @FXML
        private TextArea logTextArea;


         // METHODS TO RUN THE COMMANDS!
        @FXML
        protected void onScheduleButtonClick() {
            // Placeholder for scheduling logic
            logTextArea.appendText("Scheduling appointment...\n");
        }

        @FXML
        protected void onCancelButtonClick() {
            // Placeholder for canceling appointment logic
            logTextArea.appendText("Cancelling appointment...\n");
        }

        @FXML
        protected void onLoadProviderButtonClick() {
            // Placeholder for loading providers
            logTextArea.appendText("Loading providers...\n");
        }

        @FXML
        protected void onClearButtonClick() {
            // Placeholder for clearing input fields
            firstNameField.clear();
            lastNameField.clear();
            dobPicker.setValue(null);
            appointmentDatePicker.setValue(null);
            logTextArea.appendText("Cleared input fields.\n");
        }

        @FXML
        protected void onRescheduleButtonClick() {
            // Placeholder for rescheduling logic
            logTextArea.appendText("Rescheduling appointment...\n");
        }

        @FXML
        protected void onScheduleCancelMenuItemClick() {
            // Placeholder for switching to Schedule/Cancel tab
            logTextArea.appendText("Switched to Schedule/Cancel tab.\n");
        }

        @FXML
        protected void onRescheduleMenuItemClick() {
            // Placeholder for switching to Reschedule tab
            logTextArea.appendText("Switched to Reschedule tab.\n");
        }

        @FXML
        protected void onListByDateTimeProviderMenuItemClick() {
            // Placeholder for listing appointments ordered by Date/Time/Provider
            logTextArea.appendText("Listing appointments ordered by Date/Time/Provider...\n");
        }

        @FXML
        protected void onListByCountyDateTimeMenuItemClick() {
            // Placeholder for listing appointments ordered by County/Date/Time
            logTextArea.appendText("Listing appointments ordered by County/Date/Time...\n");
        }

        @FXML
        protected void onListByPatientDateTimeMenuItemClick() {
            // Placeholder for listing appointments ordered by Patient/Date/Time
            logTextArea.appendText("Listing appointments ordered by Patient/Date/Time...\n");
        }

        @FXML
        protected void onOfficeAppointmentsMenuItemClick() {
            // Placeholder for listing office appointments
            logTextArea.appendText("Listing office appointments...\n");
        }

        @FXML
        protected void onImagingAppointmentsMenuItemClick() {
            // Placeholder for listing imaging appointments
            logTextArea.appendText("Listing imaging appointments...\n");
        }

        @FXML
        protected void onProviderCreditMenuItemClick() {
            // Placeholder for showing provider credit
            logTextArea.appendText("Showing provider credit...\n");
        }

        @FXML
        protected void onPatientBillsMenuItemClick() {
            // Placeholder for showing patient bills
            logTextArea.appendText("Showing patient bills...\n");
        }
}

