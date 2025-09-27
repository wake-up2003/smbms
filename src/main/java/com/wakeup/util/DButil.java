package com.wakeup.util;

import com.mysql.cj.protocol.Resultset;
import org.junit.jupiter.api.Test;

import java.sql.*;
import java.util.Properties;

public class DButil {
     public static final  String driver;
     public static final String url;
     public static final String username;
     public static final String password;
     static {
         Properties properties=PropertiesUtil.getProperties("db.properties");
          driver=properties.getProperty("driver");
          url=properties.getProperty("url");
          username=properties.getProperty("username");
          password=properties.getProperty("password");

     }

     public static Connection getConnection(){
         return getConnection(driver,url,username,password);
     }
     public static Connection getConnection(String driver,String url,String username,String password){
         Connection connection=null;
         try {
             Class.forName(driver);
             connection= DriverManager.getConnection(url,username,password);
         } catch (Exception e ) {
             e.printStackTrace();

         }
   return connection;
     }


 public static ResultSet query(Connection connection, PreparedStatement preparedstatement, ResultSet resultset,String sql,Object[]params) throws SQLException {
        preparedstatement=connection.prepareStatement(sql);
    if(params!=null&&params.length>0){
        for (int i = 0; i < params.length; i++) {
            preparedstatement.setObject(i+1,params[i]);
        }
    }
resultset= preparedstatement.executeQuery();
    return resultset;
 }




    public static int  execute(Connection connection, PreparedStatement preparedstatement, String sql,Object[]params) throws SQLException {
        preparedstatement=connection.prepareStatement(sql);
        if(params!=null&&params.length>0){
            for (int i = 0; i < params.length; i++) {
                preparedstatement.setObject(i+1,params[i]);
            }
        }
        return  preparedstatement.executeUpdate();
    }

     public static void closeResource(PreparedStatement preparedStatement,ResultSet resultset){

         try {
             if(resultset!=null){
             resultset.close();}
         } catch (SQLException e) {
             throw new RuntimeException(e);
         }
         try {
             if(preparedStatement!=null){
             preparedStatement.close();}
         } catch (SQLException e) {
             throw new RuntimeException(e);
         }
     }


    public static void closeConnection(Connection connection){

        try {
            if(connection!=null){
            connection.close();}
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }


    }









@Test
public  void test(){
         Connection connection=DButil.getConnection();
    System.out.println(connection);
    DButil.closeConnection(connection);
}








}
