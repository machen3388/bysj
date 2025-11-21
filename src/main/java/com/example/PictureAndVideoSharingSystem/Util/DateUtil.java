package com.example.PictureAndVideoSharingSystem.Util;

import java.util.Date;

public class DateUtil {
    //计算分钟差
    public static long Time_Difference(Date time, Date lastTime) {
        long diff = time.getTime() - lastTime.getTime();
        return diff / (60*1000);
    }
}
