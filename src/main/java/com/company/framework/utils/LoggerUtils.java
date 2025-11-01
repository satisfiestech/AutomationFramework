package com.company.framework.utils;

import org.apache.logging.log4j.LogManager;

public class LoggerUtils {

    public static void get(String msg){
        LogManager.getLogger(LoggerUtils.class).info(msg);
    }
}
