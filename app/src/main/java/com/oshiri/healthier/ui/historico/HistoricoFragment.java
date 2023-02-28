package com.oshiri.healthier.ui.historico;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import androidx.annotation.NonNull;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModelProvider;

import com.oshiri.healthier.MainActivity;
import com.oshiri.healthier.databinding.FragmentChatBinding;
import com.oshiri.healthier.databinding.FragmentHistoricoBinding;

public class HistoricoFragment extends Fragment {

private FragmentHistoricoBinding binding;

    public View onCreateView(@NonNull LayoutInflater inflater,
            ViewGroup container, Bundle savedInstanceState) {

        HistoricoViewModel historicoViewModel = new ViewModelProvider(this).get(HistoricoViewModel.class);

        binding = FragmentHistoricoBinding.inflate(inflater, container, false);
        View root = binding.getRoot();

        MainActivity main = (MainActivity) getActivity();
        main.atualizarTituloTela("Histórico");

        return root;
    }

@Override
    public void onDestroyView() {
        super.onDestroyView();
        binding = null;
    }
}