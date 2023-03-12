package com.oshiri.healthier.ui.login;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;

import androidx.annotation.NonNull;
import androidx.fragment.app.Fragment;

import com.google.android.material.snackbar.Snackbar;
import com.google.gson.Gson;
import com.oshiri.healthier.R;
import com.oshiri.healthier.databinding.FragmentLoginBinding;
import com.oshiri.healthier.utils.TextInputLayoutUtils;
import com.oshiri.healthier.vo.UserVO;

import java.io.IOException;

import okhttp3.Call;
import okhttp3.Callback;
import okhttp3.MediaType;
import okhttp3.OkHttpClient;
import okhttp3.Request;
import okhttp3.RequestBody;
import okhttp3.Response;
import okhttp3.ResponseBody;

public class LoginFragment extends Fragment {

private FragmentLoginBinding binding;

    private static final String REGISTER_TEXT = "Ainda não tem uma conta? Cadastre-se.";

    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, 
                             ViewGroup container,
                             Bundle savedInstanceState) {
        binding = FragmentLoginBinding.inflate(inflater, container, false);
        View view = binding.getRoot();


        Button button = view.findViewById(R.id.btn_login);
        button.setOnClickListener(login);

//        SpannableString ss = new SpannableString(REGISTER_TEXT);
//        ClickableSpan clickableSpan = new ClickableSpan() {
//            @Override
//            public void onClick(@NonNull View view) {
//                // TODO aqui precisa ser a Activity de Cadastro
//                startActivity(new Intent(getActivity(), MainActivity.class));
//            }
//        };
//        ss.setSpan(clickableSpan, REGISTER_TEXT.indexOf("Cadastre-se"), REGISTER_TEXT.length(), Spanned.SPAN_EXCLUSIVE_EXCLUSIVE);
//
//        TextView textView = view.findViewById(R.id.register);
//        textView.setText(ss);
//        textView.setMovementMethod(LinkMovementMethod.getInstance());
//        textView.setHighlightColor(Color.TRANSPARENT);

        return view;
    }

    @Override
    public void onDestroyView() {
        super.onDestroyView();
        binding = null;
    }

    View.OnClickListener login = view -> {
        String email = TextInputLayoutUtils.getValue(binding.email);
        String password = TextInputLayoutUtils.getValue(binding.password);

        UserVO userVO = new UserVO(email, password);

        RequestBody body = RequestBody.create(new Gson().toJson(userVO), MediaType.get("application/json; charset=utf-8"));

        Request request = new Request.Builder()
                .url("http://10.0.2.2:8080/login")
                .post(body)
                .build();

        OkHttpClient okHttpClient = new OkHttpClient();

        okHttpClient.newCall(request)
                .enqueue(new Callback() {
                    @Override
                    public void onFailure(@NonNull Call call, @NonNull IOException e) {
                        System.err.println(e.getMessage());
                        e.printStackTrace();
                        Snackbar.make(view, "Erro ao realizar login.", Snackbar.LENGTH_SHORT)
                                .show();
                    }

                    @Override
                    public void onResponse(@NonNull Call call, @NonNull Response response) throws IOException {
                        boolean successful = response.isSuccessful();
                        if(successful) {
                            //TODO redirecionar para home
                            System.out.println(response.body().string());
                        } else {
                            ResponseBody body = response.body();

                            String msg = "Erro ao realizar login.";
                            if(body != null)
                                msg = body.string();

                            Snackbar.make(view, msg, Snackbar.LENGTH_SHORT)
                                    .show();
                        }
                    }
                });
    };

}