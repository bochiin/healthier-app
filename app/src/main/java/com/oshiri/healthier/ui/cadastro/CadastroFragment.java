package com.oshiri.healthier.ui.cadastro;

import android.os.Bundle;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;

import com.google.android.material.snackbar.Snackbar;
import com.google.android.material.textfield.TextInputLayout;
import com.google.gson.Gson;
import com.oshiri.healthier.R;
import com.oshiri.healthier.databinding.FragmentCadastroBinding;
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

public class CadastroFragment extends Fragment {

    private FragmentCadastroBinding binding;

    @Override
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
    }

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        binding = FragmentCadastroBinding.inflate(inflater, container, false);

        View view = binding.getRoot();

        Button button = view.findViewById(R.id.btnSave);
        button.setOnClickListener(saveUser);

        return binding.getRoot();
    }

    @Override
    public void onDestroyView() {
        super.onDestroyView();
        binding = null;
    }

    View.OnClickListener saveUser = view -> {
        String name = TextInputLayoutUtils.getValue(binding.name);
        String surname = TextInputLayoutUtils.getValue(binding.surname);
        String email = TextInputLayoutUtils.getValue(binding.email);
        String password = TextInputLayoutUtils.getValue(binding.password);
        String confirmPassword = TextInputLayoutUtils.getValue(binding.confirmPassword);

        if(!password.equals(confirmPassword)) {
            Snackbar.make(view, "As senhas não coincidem", Snackbar.LENGTH_SHORT)
                    .show();
            return;
        }

        OkHttpClient okHttpClient = new OkHttpClient();

        UserVO userVO = new UserVO(name, surname, email, password);

        RequestBody body = RequestBody.create(new Gson().toJson(userVO), MediaType.get("application/json; charset=utf-8"));

        Request request = new Request.Builder()
                .url("http://10.0.2.2:8080/user")
                .post(body)
                .build();

        okHttpClient.newCall(request)
                .enqueue(new Callback() {
                    @Override
                    public void onFailure(@NonNull Call call, @NonNull IOException e) {
                        System.err.println(e.getMessage());
                        e.printStackTrace();
                        Snackbar.make(view, "Erro ao cadastrar usuário.", Snackbar.LENGTH_SHORT)
                                .show();
                    }

                    @Override
                    public void onResponse(@NonNull Call call, @NonNull Response response) {
                        boolean successful = response.isSuccessful();
                        if(successful)
                            Snackbar.make(view, "Cadastrado com sucesso.", Snackbar.LENGTH_SHORT)
                                    .show();
                    }
                });
    };



}
