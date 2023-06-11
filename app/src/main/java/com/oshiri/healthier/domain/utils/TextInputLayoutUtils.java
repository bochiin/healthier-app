package com.oshiri.healthier.domain.utils;

import android.text.Editable;
import android.widget.EditText;

import com.google.android.material.textfield.TextInputEditText;
import com.google.android.material.textfield.TextInputLayout;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class TextInputLayoutUtils {

    private final static DateTimeFormatter DATE_FORMATTER_BR = DateTimeFormatter.ofPattern("d/M/yyyy");
    private final static DateTimeFormatter DATE_TIME_FORMATTER_BR = DateTimeFormatter.ofPattern("d/M/yyyy H:mm");

    public static String getValue(TextInputLayout inputLayout) {
        EditText editText = inputLayout.getEditText();

        if(editText == null)
            return "";

        return editText.getText().toString();
    }

    public static String getValue(TextInputEditText inputLayout) {
        Editable editText = inputLayout.getEditableText();

        if(editText == null)
            return "";

        return editText.toString();
    }

    public static LocalDateTime getLocalDateTime(TextInputEditText inputLayout){
        return LocalDateTime.parse(TextInputLayoutUtils.getValue(inputLayout), DATE_TIME_FORMATTER_BR);
    }

    public static LocalDate getLocalDate(TextInputEditText inputLayout){
        return LocalDate.parse(TextInputLayoutUtils.getValue(inputLayout), DATE_FORMATTER_BR);
    }

}
