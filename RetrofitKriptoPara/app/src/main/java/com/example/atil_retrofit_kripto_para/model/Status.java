package com.example.atil_retrofit_kripto_para.model;

public class Status {

    private String timestamp;
    private int error_code;
    private String error_message;
    private int elapsed;
    private int credit_count;
    private String notice;
    private int total_count;


    public String getTimestamp() {
        return timestamp;
    }

    public int getError_code() {
        return error_code;
    }

    public String getError_message() {
        return error_message;
    }

    public int getElapsed() {
        return elapsed;
    }

    public int getCredit_count() {
        return credit_count;
    }

    public String getNotice() {
        return notice;
    }

    public int getTotal_count() {
        return total_count;
    }
}
