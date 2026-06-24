package com.learning.java.chapter7.Vaadin;

import java.io.IOException;
import java.time.LocalDate;

import com.vaadin.flow.component.button.Button;
import com.vaadin.flow.component.button.ButtonVariant;
import com.vaadin.flow.component.datepicker.DatePicker;
import com.vaadin.flow.component.grid.Grid;
import com.vaadin.flow.component.html.H1;
import com.vaadin.flow.component.icon.Icon;
import com.vaadin.flow.component.icon.VaadinIcon;
import com.vaadin.flow.component.notification.Notification;
import com.vaadin.flow.component.orderedlayout.HorizontalLayout;
import com.vaadin.flow.component.orderedlayout.VerticalLayout;
import com.vaadin.flow.component.textfield.IntegerField;
import com.vaadin.flow.component.textfield.TextField;
import com.vaadin.flow.router.Route;

@Route("")
public class MainView extends VerticalLayout {
    private final WorkoutService service = new WorkoutService();
    private final Grid<Workout> grid = new Grid<>(Workout.class, false);

    public MainView() 
    {
        H1 heading = new H1("🏋️ Health Tracker");
        heading.getStyle()
                .set("color", "#2c3e50")
                .set("font-family", "'Segoe UI', Tahoma, Geneva, Verdana, sans-serif")
                .set("margin-bottom", "20px")
                .set("text-align", "center");
        heading.setWidthFull(); // Make it span full width for centering
    	
        TextField activityField = new TextField("Activity");
        IntegerField durationField = new IntegerField("Duration (min)");
        IntegerField caloriesField = new IntegerField("Calories");
        DatePicker datePicker = new DatePicker("Date");

        Button addButton = new Button("Add Workout", e -> {
            if (!activityField.isEmpty() && durationField.getValue() != null && caloriesField.getValue() != null) {
                service.addWorkout(activityField.getValue(),
                        durationField.getValue(),
                        caloriesField.getValue(),
                        datePicker.getValue() != null ? datePicker.getValue() : LocalDate.now());
                refreshGrid();
            }
        });
        addButton.addThemeVariants(ButtonVariant.LUMO_SUCCESS);
        addButton.setIcon(new Icon(VaadinIcon.PLUS));

        Button exportButton = new Button("Export CSV", e -> {
            try {
                CSVExporter.exportWorkouts("workouts.csv", service.getAll());
                Notification.show("Exported to workouts.csv");
            } catch (IOException ex) {
                Notification.show("Export failed: " + ex.getMessage());
            }
        });
        exportButton.addThemeVariants(ButtonVariant.LUMO_PRIMARY);
        exportButton.setIcon(new Icon(VaadinIcon.DOWNLOAD));

        
        // New layout for inputs
        HorizontalLayout inputRow = new HorizontalLayout(
                activityField,
                durationField,
                caloriesField,
                datePicker
        );
        inputRow.setDefaultVerticalComponentAlignment(Alignment.END); // align bottoms
        inputRow.setSpacing(true);
        
        // Row for buttons
        HorizontalLayout buttonRow = new HorizontalLayout(addButton, exportButton);
        buttonRow.setSpacing(true);
        
        // Fancy grid styling
        grid.addColumn(Workout::getId).setHeader("ID").setAutoWidth(true).setSortable(true);
        grid.addColumn(Workout::getActivity).setHeader("Activity").setAutoWidth(true).setSortable(true);
        grid.addColumn(Workout::getDuration).setHeader("Duration").setAutoWidth(true).setSortable(true);
        grid.addColumn(Workout::getCalories).setHeader("Calories").setAutoWidth(true).setSortable(true);
        grid.addColumn(Workout::getDate).setHeader("Date").setAutoWidth(true).setSortable(true);

        grid.addThemeVariants(
                com.vaadin.flow.component.grid.GridVariant.LUMO_ROW_STRIPES,
                com.vaadin.flow.component.grid.GridVariant.LUMO_COLUMN_BORDERS,
                com.vaadin.flow.component.grid.GridVariant.LUMO_WRAP_CELL_CONTENT
        );

        add(heading, inputRow, buttonRow, grid);
        //add(activityField, durationField, caloriesField, datePicker, addBtn, exportBtn, grid);
    }

    private void refreshGrid() {
        grid.setItems(service.getAll());
    }
}
