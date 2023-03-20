package com.oshiri.healthier.ui.relatorio;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import androidx.annotation.NonNull;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModelProvider;

import com.oshiri.healthier.ui.MainActivity;
import com.oshiri.healthier.databinding.FragmentRelatorioBinding;

public class RelatorioFragment extends Fragment {

private FragmentRelatorioBinding binding;

    public View onCreateView(@NonNull LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {

        RelatorioViewModel relatorioViewModel =
                new ViewModelProvider(this).get(RelatorioViewModel.class);

        binding = FragmentRelatorioBinding.inflate(inflater, container, false);
        View root = binding.getRoot();

        MainActivity main = (MainActivity) getActivity();
        main.atualizarTituloTela("Relatório");

        return root;
    }

@Override
    public void onDestroyView() {
        super.onDestroyView();
        binding = null;
    }
}