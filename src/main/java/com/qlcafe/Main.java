package com.qlcafe;

import com.qlcafe.controller.DangNhapController;
import com.qlcafe.view.LoginFrame;
import java.sql.Connection;

public class Main {
    public static void main(String[] args) {
        LoginFrame loginFrame = new LoginFrame();
        new DangNhapController(loginFrame);
        loginFrame.setVisible(true);
    }
}