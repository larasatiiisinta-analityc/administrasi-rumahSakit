/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package rumah_sakit;
import java.sql.SQLException;
import java.sql.Connection;
import java.sql.DriverManager;
public class Koneksi {
    public Koneksi(){
    }
    public Connection OpenConnect() throws SQLException{
        Connection con1=null;
        try{
            Class.forName("com.mysql.cj.jdbc.Driver");
            con1=DriverManager.getConnection("jdbc:mysql://localhost/rumah_sakit","root","");
            return con1;
           } catch (SQLException se){
               System.out.println("Perintah SQL salah!!");
               return null;
           }catch (Exception ex) {
               System.out.println("Driver Tidak Terhubung!!");
               return null;
           }
    }
        public static void main(String[] args) {
        // TODO code application logic here
    }
    
}