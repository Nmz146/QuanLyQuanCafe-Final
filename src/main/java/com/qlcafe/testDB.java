package com.qlcafe;
import com.qlcafe.util.DBConnection;
import java.sql.Connection;

// Chạy thử để test kết nối DB, không dùng trong app chính
public class testDB {
    public static void main(String[] args) {
        try {
            Connection conn = DBConnection.getConnection();
            System.out.println("Kết nối database thành công!");
            conn.close();
        } catch (Exception e) {
            System.out.println("Kết nối database thất bại!");
            e.printStackTrace();
        }
    }
}

