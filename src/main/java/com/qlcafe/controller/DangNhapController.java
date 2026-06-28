package com.qlcafe.controller;

import com.qlcafe.view.LoginFrame;
import com.qlcafe.view.MainFrame;

import javax.swing.*;

public class DangNhapController {

    private final LoginFrame loginFrame;

    public DangNhapController(LoginFrame loginFrame) {
        this.loginFrame = loginFrame;
        initEvents();
    }

    private void initEvents() {
        loginFrame.getBtnLogin().addActionListener(e -> handleLogin());
        loginFrame.getBtnExit().addActionListener(e -> System.exit(0));
    }

    private void handleLogin() {
        String username = loginFrame.getUsername();
        String password = loginFrame.getPassword();

        if (username.isEmpty() || password.isEmpty()) {
            JOptionPane.showMessageDialog(loginFrame, "Vui lòng nhập đầy đủ thông tin!");
            return;
        }

        // Tạm thời dùng tài khoản giả, sau này thay bằng TaiKhoanDAO
        if (username.equals("admin") && password.equals("123")) {
            JOptionPane.showMessageDialog(loginFrame, "Đăng nhập thành công!");
            loginFrame.dispose();
            new MainFrame().setVisible(true);
        } else {
            JOptionPane.showMessageDialog(loginFrame, "Sai tên đăng nhập hoặc mật khẩu!");
        }
    }
}