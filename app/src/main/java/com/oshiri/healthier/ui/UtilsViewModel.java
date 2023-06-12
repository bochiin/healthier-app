package com.oshiri.healthier.ui;

import android.view.View;
import android.widget.EditText;

import androidx.fragment.app.FragmentActivity;

import com.google.android.material.datepicker.MaterialDatePicker;
import com.google.android.material.timepicker.MaterialTimePicker;

import java.time.Instant;
import java.time.LocalDateTime;
import java.time.ZoneOffset;
import java.time.format.DateTimeFormatter;

public class UtilsViewModel {

    private final static DateTimeFormatter DATE_TIME_FORMATTER_BR = DateTimeFormatter.ofPattern("d/M/yyyy H:mm");
    private final static DateTimeFormatter DATE_FORMATTER_BR = DateTimeFormatter.ofPattern("d/M/yyyy");


    public static View.OnClickListener openDatePicker(EditText date, String titleText, FragmentActivity activity){
        return v -> {
            MaterialDatePicker<Long> datePickerDialog = MaterialDatePicker.Builder.datePicker()
                    .setTitleText(titleText)
                    .setInputMode(MaterialDatePicker.INPUT_MODE_CALENDAR)
                    .build();

            datePickerDialog.addOnPositiveButtonClickListener(selection ->
                    date.setText(LocalDateTime.ofInstant(Instant.ofEpochMilli(selection), ZoneOffset.UTC).format(DATE_FORMATTER_BR))
            );

            datePickerDialog.showNow(activity.getSupportFragmentManager(), "tag");
        };
    }

    public static View.OnClickListener openDateTimePicker(EditText date, String titleText, FragmentActivity activity){
        return v -> {
            MaterialDatePicker<Long> datePickerDialog = MaterialDatePicker.Builder.datePicker()
                    .setTitleText(titleText)
                    .setInputMode(MaterialDatePicker.INPUT_MODE_CALENDAR)
                    .build();

            datePickerDialog.addOnPositiveButtonClickListener(selection -> {
                date.setText(LocalDateTime.ofInstant(Instant.ofEpochMilli(selection), ZoneOffset.UTC).format(DATE_TIME_FORMATTER_BR));
                MaterialTimePicker timePicker = new MaterialTimePicker.Builder().build();

                timePicker.addOnPositiveButtonClickListener(timeSelected -> {
                    LocalDateTime dateTime = LocalDateTime.parse(date.getText(), DATE_TIME_FORMATTER_BR)
                            .withHour(timePicker.getHour())
                            .withMinute(timePicker.getMinute());

                    date.setText(dateTime.format(DATE_TIME_FORMATTER_BR));
                });

                timePicker.show(activity.getSupportFragmentManager(), "tagTime");
            });

            datePickerDialog.showNow(activity.getSupportFragmentManager(), "tagDate");
        };
    }

}
