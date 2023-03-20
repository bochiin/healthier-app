package com.oshiri.healthier.domain.utils;

import android.widget.EditText;

import com.google.android.material.textfield.TextInputLayout;

public class TextInputLayoutUtils {

    public static String getValue(TextInputLayout inputLayout) {
        EditText editText = inputLayout.getEditText();

        if(editText == null)
            return "";

        return editText.getText().toString();
    }
}
