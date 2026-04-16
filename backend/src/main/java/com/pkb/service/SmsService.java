package com.pkb.service;

public interface SmsService {
    boolean sendVerificationCode(String phoneNumber);
    boolean verifyCode(String phoneNumber, String code);
}
