package com.oshiri.healthier.ui.weight;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import androidx.annotation.NonNull;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModelProvider;

import com.github.mikephil.charting.charts.LineChart;
import com.github.mikephil.charting.components.XAxis;
import com.github.mikephil.charting.data.Entry;
import com.github.mikephil.charting.data.LineData;
import com.github.mikephil.charting.data.LineDataSet;
import com.github.mikephil.charting.formatter.IndexAxisValueFormatter;
import com.github.mikephil.charting.formatter.ValueFormatter;
import com.oshiri.healthier.databinding.FragmentWeightBinding;
import com.oshiri.healthier.domain.vo.PatientVO;
import com.oshiri.healthier.domain.vo.UserVO;
import com.oshiri.healthier.domain.vo.health.WeightVO;

import java.text.SimpleDateFormat;
import java.time.ZoneId;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.Date;
import java.util.List;
import java.util.concurrent.TimeUnit;
import java.util.stream.Collectors;

public class WeightFragment extends Fragment {

    private FragmentWeightBinding binding;

    public View onCreateView(@NonNull LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {

        WeightViewModel weightViewModel = new ViewModelProvider(this).get(WeightViewModel.class);
        PatientVO patientVO = (PatientVO) getActivity().getIntent().getExtras().get(UserVO.ID_KEY);

        binding = FragmentWeightBinding.inflate(inflater, container, false);
        View root = binding.getRoot();

        binding.btnAddWeight.setOnClickListener(weightViewModel.goToInsertWeightFragment(requireActivity()));

        weightViewModel.getDataWeight(getContext(), root, patientVO, weights -> {

            LineChart lineChart = binding.weightChart;

            weights = weights.stream()
                    .sorted(Comparator.comparing(WeightVO::getDate))
                    .collect(Collectors.toList());

            List<Entry> entries = new ArrayList<>();
            for (WeightVO data : weights) {
                long l = data.getDate().atZone(ZoneId.systemDefault()).toInstant().toEpochMilli();
                entries.add(new Entry(TimeUnit.MILLISECONDS.toDays(l), data.getKilograms().floatValue()));
            }

            LineDataSet dataSet = new LineDataSet(entries, "Registros de pesos");
            LineData lineData = new LineData(dataSet);

            lineChart.getXAxis().setPosition(XAxis.XAxisPosition.BOTTOM);
            lineChart.getXAxis().setValueFormatter(new IndexAxisValueFormatter() {
                @Override
                public String getFormattedValue(float value) {

                    // Convert float value to date string
                    // Convert from days back to milliseconds to format time  to show to the user
                    long emissionsMilliSince1970Time = TimeUnit.DAYS.toMillis((long) value);

                    // Show time in local version
                    Date timeMilliseconds = new Date(emissionsMilliSince1970Time);

                    SimpleDateFormat dateTimeFormat = new SimpleDateFormat("d/M");

                    return dateTimeFormat.format(timeMilliseconds);
                }
            });

            lineChart.getXAxis().setGranularity(1F);
            lineChart.getXAxis().setGranularityEnabled(true);
            lineChart.getXAxis().setDrawGridLines(false);
            lineChart.getAxisRight().setDrawLabels(false);

            lineChart.getAxisLeft().setValueFormatter(new ValueFormatter() {
                @Override
                public String getFormattedValue(float value) {
                    return String.valueOf((int) Math.floor(value));
                }
            });
            lineChart.setData(lineData);
            lineChart.getDescription().setEnabled(false);
            lineChart.invalidate();
        });

        return root;
    }

    @Override
    public void onDestroyView() {
        super.onDestroyView();
        binding = null;
    }
}