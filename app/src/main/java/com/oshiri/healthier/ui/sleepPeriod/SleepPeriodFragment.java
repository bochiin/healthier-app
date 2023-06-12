package com.oshiri.healthier.ui.sleepPeriod;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import androidx.annotation.NonNull;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModelProvider;

import com.github.mikephil.charting.charts.BarChart;
import com.github.mikephil.charting.components.XAxis;
import com.github.mikephil.charting.data.BarData;
import com.github.mikephil.charting.data.BarDataSet;
import com.github.mikephil.charting.data.BarEntry;
import com.github.mikephil.charting.formatter.IAxisValueFormatter;
import com.github.mikephil.charting.formatter.IndexAxisValueFormatter;
import com.github.mikephil.charting.formatter.ValueFormatter;
import com.oshiri.healthier.databinding.FragmentSleepPeriodBinding;
import com.oshiri.healthier.domain.vo.PatientVO;
import com.oshiri.healthier.domain.vo.UserVO;
import com.oshiri.healthier.domain.vo.health.SleepPeriodVO;

import java.text.SimpleDateFormat;
import java.time.Instant;
import java.time.LocalDate;
import java.time.ZoneId;
import java.time.temporal.ChronoUnit;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.Date;
import java.util.List;
import java.util.concurrent.TimeUnit;
import java.util.stream.Collectors;

public class SleepPeriodFragment extends Fragment {

    private FragmentSleepPeriodBinding binding;

    public View onCreateView(@NonNull LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        SleepPeriodViewModel sleepPeriodViewModel = new ViewModelProvider(this).get(SleepPeriodViewModel.class);
        PatientVO patientVO = (PatientVO) getActivity().getIntent().getExtras().get(UserVO.ID_KEY);

        binding = FragmentSleepPeriodBinding.inflate(inflater, container, false);
        View root = binding.getRoot();

        sleepPeriodViewModel.getDataPeriods(getContext(), root, patientVO, periods -> {

            BarChart barchart = binding.sleepChart;

            List<SleepPeriodVO> peridosOrdenados = periods.stream()
                    .sorted(Comparator.comparing(SleepPeriodVO::getDateEnd))
                    .collect(Collectors.toList());

            List<BarEntry> entries = new ArrayList<>();

            for (SleepPeriodVO periodo : peridosOrdenados) {

                long hourSleep = ChronoUnit.HOURS.between(periodo.getDateStart(), periodo.getDateEnd());

                long l = periodo.getDateStart().atZone(ZoneId.systemDefault()).toInstant().toEpochMilli();

                entries.add(new BarEntry(TimeUnit.MILLISECONDS.toDays(l), hourSleep));
            }

            BarDataSet barDataSet = new BarDataSet(entries, "Horas dormidas");
            BarData barData = new BarData(barDataSet);

            barchart.getXAxis().setPosition(XAxis.XAxisPosition.BOTTOM);
            barchart.getXAxis().setValueFormatter(new IndexAxisValueFormatter() {
                @Override
                public String getFormattedValue(float value) {

                    // Convert float value to date string
                    // Convert from days back to milliseconds to format time  to show to the user
                    long emissionsMilliSince1970Time = TimeUnit.DAYS.toMillis((long) value);

                    // Show time in local version
                    Date timeMilliseconds = new Date(emissionsMilliSince1970Time);

                    SimpleDateFormat dateTimeFormat = new SimpleDateFormat("yyyy-MM-dd");

                    return dateTimeFormat.format(timeMilliseconds);
                }
            });

            barchart.getXAxis().setGranularity(1F);
            barchart.getXAxis().setGranularityEnabled(true);
            barchart.getXAxis().setDrawGridLines(false);
            barchart.getAxisRight().setDrawLabels(false);

            barchart.getAxisLeft().setValueFormatter(new ValueFormatter() {
                @Override
                public String getFormattedValue(float value) {
                    return String.valueOf((int) Math.floor(value));
                }
            });
            barchart.setData(barData);
            barchart.getDescription().setEnabled(false);
            barchart.invalidate();
        });

        binding.btnAddSleepPeriod.setOnClickListener(sleepPeriodViewModel.goToInsertSleepPeriodFragment(requireActivity()));

        return root;
    }

    @Override
    public void onDestroyView() {
        super.onDestroyView();
        binding = null;
    }
}