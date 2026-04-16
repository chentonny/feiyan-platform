package com.pkb.service;

import java.util.Map;

public interface WechatService {
    String getQrCodeUrl();
    Map<String, Object> checkScanStatus(String ticket);
    Map<String, Object> getUserInfo(String code);
}
