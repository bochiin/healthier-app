package com.oshiri.healthier.ui.notificacoes;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModelProvider;

import com.oshiri.healthier.databinding.FragmentNotificacoesBinding;

public class NotificacoesFragment extends Fragment {

private FragmentNotificacoesBinding binding;

    public View onCreateView(@NonNull LayoutInflater inflater,
            ViewGroup container, Bundle savedInstanceState) {
        NotificacoesViewModel dashboardViewModel =
                new ViewModelProvider(this).get(NotificacoesViewModel.class);

    binding = FragmentNotificacoesBinding.inflate(inflater, container, false);
    View root = binding.getRoot();

        final TextView textView = binding.textNotificacoes;
        dashboardViewModel.getText().observe(getViewLifecycleOwner(), textView::setText);
        return root;
    }

@Override
    public void onDestroyView() {
        super.onDestroyView();
        binding = null;
    }
}