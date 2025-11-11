package com.imooc.service.impl;

import com.imooc.enums.ActiveTime;
import com.imooc.utils.LocalDateUtils;
import org.apache.commons.lang3.time.DateUtils;

import java.time.*;
import java.time.temporal.ChronoUnit;
import java.util.Date;

public class TimeTest {

    public static void main(String[] args) {

        //Date now = new Date();
        //long timePoint =  now.getTime() - ActiveTime.just.times;
        //Date timePointDate = new Date(timePoint);
        //
        //Instant instant = timePointDate.toInstant();
        //ZoneId zoneId = ZoneId.systemDefault();

        // atZone()方法返回在指定时区从此Instant生成的ZonedDateTime。
        //LocalDateTime localDateTime = instant.atZone(zoneId).toLocalDateTime();
        //LocalDateTime localDateTime = LocalDateTime.ofEpochSecond(timePoint/1000, 0, ZoneOffset.ofHours(8));


        //String nowTimeStr = LocalDateUtils.format(LocalDateTime.now(), LocalDateUtils.DATETIME_PATTERN);
        //System.out.println("nowTimeStr = " + nowTimeStr);

        //String timePointStr = LocalDateUtils.format(localDateTime, LocalDateUtils.DATETIME_PATTERN);
        //System.out.println("timePointStr = " + timePointStr);

        LocalDateTime tempTime = LocalDateUtils.minus(LocalDateTime.now(), ActiveTime.thisWeek.times, ChronoUnit.SECONDS);
        String tempTimeStr = LocalDateUtils.format(tempTime, LocalDateUtils.DATETIME_PATTERN);
        System.out.println("tempTimeStr = " + tempTimeStr);

        String nowTimeStr = LocalDateUtils.format(LocalDateTime.now(), LocalDateUtils.DATETIME_PATTERN);
        System.out.println("nowTimeStr = " + nowTimeStr);
    }

}
