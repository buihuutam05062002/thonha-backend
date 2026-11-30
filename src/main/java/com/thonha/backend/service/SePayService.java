package com.thonha.backend.service;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.net.URLEncoder;
import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.util.Optional;
import java.util.regex.Matcher;
import java.util.regex.Pattern;


@Service
public class SePayService {

    @Value("${sepay.bank-account}")
    String bankAccount;

    @Value("${sepay.bank-name}")
    String bankName;

    @Value("${sepay.accountHolder}")
    String accountHolder;

    @Value("${sepay.api-key:}")
    String apiKey;

    @Value("${sepay.topup-prefix:NAP}")
    String topUpPrefix;

    public String getBankAccount() {
        return bankAccount;
    }

    public String getBankName() {
        return bankName;
    }

    public String getAccountHolder() {
        return accountHolder;
    }

    public String topUpCode(Long topUpId) {
        return topUpPrefix + topUpId;
    }


    public Optional<Long> extractTopUpId(String code, String content) {
        Pattern pattern = Pattern.compile(Pattern.quote(topUpPrefix) + "(\\d{1,15})", Pattern.CASE_INSENSITIVE);
        for (String text : new String[]{code, content}) {
            if (text == null || text.isBlank()) {
                continue;
            }
            Matcher m = pattern.matcher(text);
            if (m.find()) {
                return Optional.of(Long.parseLong(m.group(1)));
            }
        }
        return Optional.empty();
    }

    public boolean isValidApiKey(String authorizationHeader) {
        if (apiKey == null || apiKey.isBlank() || authorizationHeader == null) {
            return false;
        }
        String header = authorizationHeader.trim();
        String scheme = "apikey ";
        if (header.length() <= scheme.length() || !header.regionMatches(true, 0, scheme, 0, scheme.length())) {
            return false;
        }
        String given = header.substring(scheme.length()).trim();
        return MessageDigest.isEqual(given.getBytes(StandardCharsets.UTF_8), apiKey.getBytes(StandardCharsets.UTF_8));
    }

    public String buildQrUrl(BigDecimal amount, String des) {
        return "https://qr.sepay.vn/img?"
                + "acc=" + URLEncoder.encode(bankAccount, StandardCharsets.UTF_8)
                + "&bank=" + URLEncoder.encode(bankName, StandardCharsets.UTF_8)
                + "&amount=" + amount.setScale(0, RoundingMode.HALF_UP).toPlainString()
                + "&des=" + URLEncoder.encode(des, StandardCharsets.UTF_8)
                + "&template=compact"
                + "&showinfo=false"
                + "&holder=" + URLEncoder.encode(accountHolder, StandardCharsets.UTF_8);
    }
}
