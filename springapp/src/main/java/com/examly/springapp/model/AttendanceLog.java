package com.examly.springapp.model;
import java.time.LocalDate;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

@Entity
public class AttendanceLog {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String employeeCode;
    private String date;
    private String status;
    private String checkOutTime;

    public AttendanceLog(Long id, String employeeCode, String date, String status, String checkOutTime) {
        this.id = id;
        this.employeeCode = employeeCode;
        this.date = date;
        this.status = status;
        this.checkOutTime = checkOutTime;
    }
    public String getCheckOutTime() {
        return checkOutTime;
    }
    public void setCheckOutTime(String checkOutTime) {
        this.checkOutTime = checkOutTime;
    }
    public AttendanceLog() {
    }
    public AttendanceLog(Long id, String employeeCode, String date, String status) {
        this.id = id;
        this.employeeCode = employeeCode;
        this.date = date;
        this.status = status;
    }
    public Long getId() { 
        return id; 
    }
    public void setId(Long id) {
         this.id = id; 
        }

    public String getEmployeeCode() {
         return employeeCode; 
        }
    public void setEmployeeCode(String employeeCode) {
        this.employeeCode = employeeCode;
    }

    public String getDate() {
         return date; 
        }
    public void setDate(String date) {
         this.date = date; 
        }

    public String getStatus() { 
        return status; 
    }
    public void setStatus(String status) {
         this.status = status; 
        }
}

