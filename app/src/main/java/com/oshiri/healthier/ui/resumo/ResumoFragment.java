package com.oshiri.healthier.ui.resumo;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import androidx.annotation.NonNull;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModelProvider;

import com.oshiri.healthier.ui.MainActivity;
import com.oshiri.healthier.databinding.FragmentResumoBinding;

public class ResumoFragment extends Fragment {

private FragmentResumoBinding binding;

    public View onCreateView(@NonNull LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {

        ResumoViewModel resumoViewModel =
                new ViewModelProvider(this).get(ResumoViewModel.class);

        binding = FragmentResumoBinding.inflate(inflater, container, false);
        View root = binding.getRoot();

        MainActivity main = (MainActivity) getActivity();
        main.atualizarTituloTela("Resumo Diário");

        return root;
    }

@Override
    public void onDestroyView() {
        super.onDestroyView();
        binding = null;
    }
}