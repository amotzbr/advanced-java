
import javafx.event.ActionEvent;
import javafx.event.EventHandler;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.HBox;

import java.util.Calendar;
import java.util.Optional;

public class MyProjectController {
    @FXML
    private HBox dayHeader;
    @FXML
    private GridPane grid;

    @FXML
    private ComboBox<String> monthCombo;

    @FXML
    private ComboBox<Integer> yearCombo;
    MeetingManger meetingManger = new MeetingManger();

    public void initialize() {
        addDayHeaders();//Creating Label for day headers
        monthCombo.getItems().addAll("January", "February", "March", "April", "May", "June", "July", "August", "September", "October", "November", "December");
        yearCombo.getItems().addAll(2025, 2026, 2027);
        monthCombo.setValue("January");
        yearCombo.setValue(2025);
        createButtons();
        monthCombo.setOnAction(new EventHandler<ActionEvent>() {
            @Override
            public void handle(ActionEvent event) {
                createButtons();
            }
        });
        yearCombo.setOnAction(new EventHandler<ActionEvent>() {
            @Override
            public void handle(ActionEvent event) {
                createButtons();
            }
        });

    }

    private void createButtons() {
        final int Saturday=7;
        grid.getChildren().clear();
        final int selectedMonth = monthCombo.getSelectionModel().getSelectedIndex();
        final int selectedYear = yearCombo.getValue();
        Calendar cal = Calendar.getInstance();
        cal.set(selectedYear,selectedMonth,1);
        int firstDayOfTheWeek = cal.get(Calendar.DAY_OF_WEEK);
        int daysInMonth = cal.getActualMaximum(Calendar.DAY_OF_MONTH);
        int row = 0;
        int col = firstDayOfTheWeek - 1;
        for (int day = 1; day <= daysInMonth; day++) {
            Button btn = new Button(day + "");
            if (daysInMonth == 28 && firstDayOfTheWeek == 1) {
                btn.setPrefSize(grid.getPrefWidth() / 7, grid.getPrefHeight() / 4);
            } else if (daysInMonth == 28) {
                btn.setPrefSize(grid.getPrefWidth() / 7, grid.getPrefHeight() / 5);

            } else if (firstDayOfTheWeek == Saturday || firstDayOfTheWeek == 6) {
                btn.setPrefSize(grid.getPrefWidth() / 7, grid.getPrefHeight() / 6);

            } else {
                btn.setPrefSize(grid.getPrefWidth() / 7, grid.getPrefHeight() / 5);

            }
            final int selectedDay = day;
            btn.setOnAction(new EventHandler<ActionEvent>() {
                @Override
                public void handle(ActionEvent event) {
                    String key = selectedDay + "/" + selectedMonth + 1 + "/" + selectedYear;

                    Dialog<String> dialog = new Dialog<>();
                    dialog.setTitle("Add meeting");
                    dialog.setHeaderText("Add meeting for " + selectedDay + "/" + (selectedMonth + 1) + "/" + selectedYear);
                    TextArea textArea = new TextArea();
                    textArea.setPrefRowCount(10);
                    textArea.setWrapText(true);
                    textArea.setText(meetingManger.getMeetings(key));
                    dialog.getDialogPane().setContent(textArea);
                    dialog.setContentText("Enter meeting details:");
                    dialog.getDialogPane().getButtonTypes().addAll(ButtonType.OK, ButtonType.CANCEL);
                    dialog.setResultConverter(new javafx.util.Callback<ButtonType, String>() {
                        @Override
                        public String call(ButtonType button) {
                            if (button == ButtonType.OK) {
                                return textArea.getText();
                            }
                            return null;
                        }
                    });

                    Optional<String> result = dialog.showAndWait();
                    if (result.isPresent()) {
                        String meeting = result.get();
                        meetingManger.setMeetings(key, meeting);
                    }

                }

            });


            grid.add(btn, col, row);
            col++;
            if (col == Saturday) {
                row++;
                col = 0;
            }
        }
    }


    private void addDayHeaders() {
        String[] days = {"Sun", "Mon", "Tue", "Wed", "Thu", "Fri", "Sat"};
        for (String day : days) {
            Label label = new Label(day);
            label.setPrefWidth(grid.getPrefWidth() / 7);
            label.setPrefHeight(label.getPrefHeight());
            label.setStyle("-fx-font-weight: bold; -fx-alignment: center;");
            dayHeader.getChildren().add(label);
        }
    }

}
