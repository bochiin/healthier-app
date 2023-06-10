package com.oshiri.healthier.data.health;

import android.content.Context;

import com.oshiri.healthier.domain.vo.health.ECGVO;
import com.oshiri.healthier.domain.vo.PatientVO;

import java.io.IOException;
import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.ThreadLocalRandom;

/**
 * Classe provisória criada para teste da aplicação, ela tem o objetivo de simular a comunicação com um smartwatch
 */
public class SmartwatchSimulator {

    public static List<ECGVO> getECGRecord(PatientVO patientVO, Context context) throws IOException {
        List<ECGVO> ecgRecord = new ArrayList<>();

        LocalDateTime recordDate = LocalDateTime.now();
        int time = 0;
        for (int i = 0; i <= 100; i++){
            BigDecimal rate = BigDecimal.valueOf(ThreadLocalRandom.current().nextDouble(-1, 1));
            ECGVO ecg = new ECGVO(patientVO, rate, LocalTime.of(0, 0, 0, time++), recordDate);

            ecgRecord.add(ecg);
        }
//        DataInputStream input = new DataInputStream(context.openFileInput("101.dat"));
//
//        int time = 0;
//
//        while (input.available() > 0) {
//            double val = input.readDouble();
//            if (!Double.isNaN(val)) {
//                BigDecimal rate = BigDecimal.valueOf(val);
//                ECGVO ecg = new ECGVO(patientVO, rate, LocalTime.of(0, 0, 0, time++));
//                ecgRecord.add(ecg);
//            }
//        }

        return ecgRecord;
    }

}
