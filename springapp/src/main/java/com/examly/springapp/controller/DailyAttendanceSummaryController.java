package com.examly.springapp.controller;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import com.examly.springapp.model.DailyAttendanceSummary;
import com.examly.springapp.repository.DailyAttendanceSummaryRepository;
import com.examly.springapp.service.DailyAttendanceSummaryService;

@RestController
@RequestMapping("/daily-summary")
public class DailyAttendanceSummaryController {

    @Autowired
    private DailyAttendanceSummaryRepository repo;
    public DailyAttendanceSummaryController(DailyAttendanceSummaryService service) {
    }

    @PostMapping("/create")
    public DailyAttendanceSummary createSummary(@RequestBody DailyAttendanceSummary summary) {
        return repo.save(summary);
    }

    @GetMapping("/employee/{id}")
    public Page<DailyAttendanceSummary> getByEmployeeId(
           
            @RequestParam int page,
            @RequestParam int size) {

        PageRequest pageable = PageRequest.of(page, size);

        return repo.findAll(pageable);
    }

    @GetMapping("/employee/code/{empCode}")
    public Page<DailyAttendanceSummary> getByEmpCode(
            @PathVariable String empCode,
            @RequestParam int page,
            @RequestParam int size) {

        PageRequest pageable = PageRequest.of(page, size);

        return repo.findByEmpCode(empCode, pageable);
    }
}


