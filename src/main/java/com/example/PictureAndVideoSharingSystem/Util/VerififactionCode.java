package com.example.PictureAndVideoSharingSystem.Util;
import java.security.SecureRandom;

public class VerififactionCode {

    private static final String CHAR_LOWER = "abcdefghijklmnopqrstuvwxyz";
    private static final String CHAR_UPPER = CHAR_LOWER.toUpperCase();
    private static final String NUMBER = "0123456789";
    private static final String DATA_FOR_RANDOM_STRING = CHAR_LOWER + CHAR_UPPER + NUMBER;
    private static final SecureRandom random = new SecureRandom();

    /**
     * 生成一个由数字和大小写字母组成的6位验证码。
     *
     * @return 验证码字符串
     */
    public static String generateVerificationCode() {
        StringBuilder stringBuilder = new StringBuilder(6);
        for (int i = 0; i < 6; i++) {
            int rndCharAt = random.nextInt(DATA_FOR_RANDOM_STRING.length());
            char rndChar = DATA_FOR_RANDOM_STRING.charAt(rndCharAt);
            // 将字符添加到String Builder
            stringBuilder.append(rndChar);
        }
        return stringBuilder.toString();
    }

    public static void main(String[] args) {
        // 测试生成验证码

        String code = generateVerificationCode();
        System.out.println("Generated Verification Code: " + code);
    }


}