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
import com.github.mikephil.charting.formatter.ValueFormatter;
import com.oshiri.healthier.databinding.FragmentSleepPeriodBinding;
import com.oshiri.healthier.domain.vo.PatientVO;
import com.oshiri.healthier.domain.vo.UserVO;
import com.oshiri.healthier.domain.vo.health.SleepPeriodVO;

import java.time.Instant;
import java.time.LocalDate;
import java.time.ZoneId;
import java.time.temporal.ChronoUnit;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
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

                LocalDate date = Instant.ofEpochMilli(l).atZone(ZoneId.systemDefault()).toLocalDate();

                System.out.println("Milisegundos Valores: " + l);
                System.out.println(date.toString());

                entries.add(new BarEntry(l, hourSleep));
            }

            BarDataSet barDataSet = new BarDataSet(entries, "Horas dormidas");
            BarData barData = new BarData(barDataSet);

            barchart.getXAxis().setValueFormatter(new ValueFormatter() {
                @Override
                public String getFormattedValue(float value) {
                    System.out.println("Milisegundos: " + (long) value);

                    LocalDate date = Instant.ofEpochMilli((long) value).atZone(ZoneId.systemDefault()).toLocalDate();

                    return date.toString();
                }
            });
            
            barchart.getXAxis().setPosition(XAxis.XAxisPosition.BOTTOM);
            barchart.getXAxis().setDrawGridLines(false);
            barchart.getXAxis().setGranularityEnabled(true);
            barchart.getXAxis().setGranularity(1f);

            barchart.setData(barData);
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