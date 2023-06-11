package com.oshiri.healthier.ui.home;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import androidx.annotation.NonNull;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModelProvider;

import com.google.android.material.card.MaterialCardView;
import com.oshiri.healthier.MainActivity;
import com.oshiri.healthier.R;
import com.oshiri.healthier.databinding.FragmentHomeBinding;
import com.oshiri.healthier.domain.vo.PatientVO;
import com.oshiri.healthier.domain.vo.UserVO;
import com.oshiri.healthier.ui.sleepPeriod.SleepPeriodActivity;
import com.oshiri.healthier.ui.weight.WeightActivity;

import java.util.Objects;

public class HomeFragment extends Fragment {

    private FragmentHomeBinding binding;

    public View onCreateView(@NonNull LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {

        HomeViewModel homeViewModel = new ViewModelProvider(this).get(HomeViewModel.class);
        Context context = requireActivity().getApplicationContext();
        Bundle extras = getActivity().getIntent().getExtras();

        binding = FragmentHomeBinding.inflate(inflater, container, false);

        binding.cardViewWeight.setOnClickListener(v -> {
            Intent intent = new Intent(context, WeightActivity.class);
            intent.putExtras(extras);

            startActivity(intent);
        });

        binding.cardViewSleepPeriod.setOnClickListener(v -> {
            Intent intent = new Intent(context, SleepPeriodActivity.class);
            intent.putExtras(extras);

            startActivity(intent);
        });

        View root = binding.getRoot();

        return root;
    }

    @Override
    public void onDestroyView() {
        super.onDestroyView();
        binding = null;
    }

}