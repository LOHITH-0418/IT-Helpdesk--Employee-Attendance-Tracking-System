package com.examly.springapp.service;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Service;

import com.examly.springapp.model.DailyAttendanceSummary;

@Service
public class DailyAttendanceSummaryService {

    public Page<DailyAttendanceSummary> getByEmployeeId(Long id, PageRequest pageable) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'getByEmployeeId'");
    }

}
