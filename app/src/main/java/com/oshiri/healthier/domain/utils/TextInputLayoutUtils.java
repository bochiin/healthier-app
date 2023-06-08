package com.oshiri.healthier.domain.utils;

import android.text.Editable;
import android.widget.EditText;

import com.google.android.material.textfield.TextInputEditText;
import com.google.android.material.textfield.TextInputLayout;

public class TextInputLayoutUtils {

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

}
