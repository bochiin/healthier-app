package com.oshiri.healthier.ui.login;

import android.content.Intent;
import android.graphics.Color;
import android.os.Bundle;
import android.text.SpannableString;
import android.text.Spanned;
import android.text.method.LinkMovementMethod;
import android.text.style.ClickableSpan;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModelProvider;

import com.oshiri.healthier.MainActivity;
import com.oshiri.healthier.R;
import com.oshiri.healthier.databinding.FragmentLoginBinding;
import com.oshiri.healthier.ui.chat.ChatViewModel;

public class LoginFragment extends Fragment {

private FragmentLoginBinding binding;

    private static final String REGISTER_TEXT = "Ainda não tem uma conta? Cadastre-se.";

    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, 
                             ViewGroup container,
                             Bundle savedInstanceState) {
        binding = FragmentLoginBinding.inflate(inflater, container, false);
        View view = binding.getRoot();

        SpannableString ss = new SpannableString(REGISTER_TEXT);
        ClickableSpan clickableSpan = new ClickableSpan() {
            @Override
            public void onClick(@NonNull View view) {
                // TODO aqui precisa ser a Activity de Cadastro
                startActivity(new Intent(getActivity(), MainActivity.class));
            }
        };
        ss.setSpan(clickableSpan, REGISTER_TEXT.indexOf("Cadastre-se"), REGISTER_TEXT.length(), Spanned.SPAN_EXCLUSIVE_EXCLUSIVE);

        TextView textView = view.findViewById(R.id.register);
        textView.setText(ss);
        textView.setMovementMethod(LinkMovementMethod.getInstance());
        textView.setHighlightColor(Color.TRANSPARENT);

        return view;
    }

    @Override
    public void onDestroyView() {
        super.onDestroyView();
        binding = null;
    }
}