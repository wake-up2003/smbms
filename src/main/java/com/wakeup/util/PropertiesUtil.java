package com.wakeup.util;

import org.junit.jupiter.api.Test;

import java.io.IOException;
import java.io.InputStream;
import java.util.Properties;

public class PropertiesUtil {
    public static Properties getProperties(String fileName){
        Properties properties = new Properties();
        try{
            InputStream is =PropertiesUtil.class.getClassLoader().getResourceAsStream(fileName);
                properties.load(is);
            } catch (IOException e) {
                throw new RuntimeException(e);
            }
        return properties;
    }
/**
 * 测试方法，用于从db.properties配置文件中获取属性并打印username值
 */
@Test
 public void test(){
        // 创建Properties对象并从db.properties文件中加载属性
        Properties properties =getProperties("db.properties");
     // 打印并输出db.properties文件中username属性的值
    System.out.println(properties.getProperty("driver"));
     System.out.println(properties.getProperty("username"));
    System.out.println(properties.getProperty("password"));
    System.out.println(properties.getProperty("url"));
 }





}
