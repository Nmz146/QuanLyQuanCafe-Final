package com.qlcafe.controller;

import com.qlcafe.dao.NhatKyHoatDongDAO;
import com.qlcafe.dao.TaiKhoanDAO;
import com.qlcafe.model.NhatKyHoatDong;
import com.qlcafe.model.TaiKhoan;
import com.qlcafe.view.LoginFrame;
import com.qlcafe.view.MainFrame;

import javax.swing.*;

public class DangNhapController {

    private final LoginFrame loginFrame;
    private final TaiKhoanDAO taiKhoanDAO;
    private final NhatKyHoatDongDAO nhatKyDAO;

    public DangNhapController(LoginFrame loginFrame) {
        this.loginFrame = loginFrame;
        this.taiKhoanDAO = new TaiKhoanDAO();
        this.nhatKyDAO = new NhatKyHoatDongDAO();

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
            JOptionPane.showMessageDialog(
                    loginFrame,
                    "Vui lòng nhập đầy đủ tên đăng nhập và mật khẩu!"
            );
            return;
        }

        TaiKhoan taiKhoan = taiKhoanDAO.login(username, password);

        if (taiKhoan != null) {
            com.qlcafe.util.Session.dangNhap(taiKhoan);

            NhatKyHoatDong log = new NhatKyHoatDong();
            log.setTaiKhoanId(taiKhoan.getTaiKhoanId());
            log.setHanhDong("Đăng nhập");
            log.setDoiTuong("tai_khoan");
            log.setDoiTuongId(taiKhoan.getTaiKhoanId());
            log.setNoiDung(taiKhoan.getHoTenNhanVien() + " (" + taiKhoan.getTenDangNhap() + ") đăng nhập hệ thống");
            nhatKyDAO.insert(log);

            loginFrame.dispose();

            MainFrame mainFrame = new MainFrame();
            mainFrame.setVisible(true);

        } else {
            JOptionPane.showMessageDialog(
                    loginFrame,
                    "Sai tên đăng nhập, mật khẩu hoặc tài khoản đã bị khóa!"
            );
        }
    }
}