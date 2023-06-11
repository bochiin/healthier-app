package com.oshiri.healthier.ui.sleepPeriod;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import androidx.annotation.NonNull;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModelProvider;

import com.oshiri.healthier.R;
import com.oshiri.healthier.databinding.FragmentSleepPeriodBinding;

public class SleepPeriodFragment extends Fragment {

    private FragmentSleepPeriodBinding binding;

    public View onCreateView(@NonNull LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {

        SleepPeriodViewModel sleepPeriodViewModel = new ViewModelProvider(this).get(SleepPeriodViewModel.class);

        binding = FragmentSleepPeriodBinding.inflate(inflater, container, false);
        View root = binding.getRoot();

        binding.btnAddSleepPeriod.setOnClickListener(goToInsertSleepPeriodFragment());

        return root;
    }

    private View.OnClickListener goToInsertSleepPeriodFragment() {
        return view -> {
            InsertSleepPeriodFragment nextFrag = new InsertSleepPeriodFragment();
            requireActivity().getSupportFragmentManager().beginTransaction()
                    .replace(R.id.fragment_sleep_period, nextFrag, "findSleepPeriodFragment")
                    .addToBackStack(null)
                    .commit();
        };
    }

    @Override
    public void onDestroyView() {
        super.onDestroyView();
        binding = null;
    }
}