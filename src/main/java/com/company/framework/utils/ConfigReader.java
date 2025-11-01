package com.company.framework.utils;

import java.util.Properties;

public class ConfigReader {
    private static Properties props;

    public ConfigReader(){
        props =  new Properties();
    }

    public static String get(String name){
    return props.getProperty(name);
    }


}
