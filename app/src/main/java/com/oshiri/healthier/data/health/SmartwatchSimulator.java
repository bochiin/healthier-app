package com.oshiri.healthier.data.health;

import com.oshiri.healthier.domain.vo.ECGVO;
import com.oshiri.healthier.domain.vo.PatientVO;

import java.io.DataInputStream;
import java.io.FileInputStream;
import java.io.IOException;
import java.math.BigDecimal;
import java.time.LocalTime;
import java.util.ArrayList;
import java.util.List;

/**
 * Classe provisória criada para teste da aplicação, ela tem o objetivo de simular a comunicação com um smartwatch
 */
public class SmartwatchSimulator {

    public static List<ECGVO> getECGRecord(PatientVO patientVO) throws IOException {
        List<ECGVO> ecgRecord = new ArrayList<>();

        DataInputStream input = new DataInputStream(new FileInputStream("sampledata/101.dat"));

        int time = 0;

        while (input.available() > 0) {
            Double val = input.readDouble();
            if (!val.isNaN()) {
                BigDecimal rate = BigDecimal.valueOf(val);
                ECGVO ecg = new ECGVO(patientVO, rate, LocalTime.of(0, 0, 0, time++));
                ecgRecord.add(ecg);
            }
        }

        return ecgRecord;
    }

}
