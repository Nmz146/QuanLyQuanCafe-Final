package com.qlcafe.view;

import com.qlcafe.view.menu.DoUongPanel;
import com.qlcafe.view.menu.LoaiDoUongPanel;
import com.qlcafe.view.table.BanCafePanel;
import com.qlcafe.view.employee.NhanVienPanel;
import com.qlcafe.view.pos.POSPanel;
import com.qlcafe.view.bill.HoaDonPanel;
import com.qlcafe.view.bill.LichSuHoaDonPanel;
import com.qlcafe.view.revenue.DoanhThuPanel;
import com.qlcafe.view.log.NhatKyHoatDongPanel;
import com.qlcafe.controller.DangNhapController;
import com.qlcafe.view.bill.ThanhToanPanel;
import com.qlcafe.controller.DoUongController;
import com.qlcafe.controller.LoaiDoUongController;
import com.qlcafe.controller.BanCafeController;
import com.qlcafe.controller.DoanhThuController;
import com.qlcafe.controller.HoaDonController;
import com.qlcafe.controller.LichSuHoaDonController;
import com.qlcafe.controller.NhanVienController;
import com.qlcafe.controller.POSController;
import com.qlcafe.controller.ThanhToanController;
import com.qlcafe.controller.NhatKyHoatDongController;
import javax.swing.*;
import java.awt.*;

public class MainFrame extends JFrame {

    private JPanel contentPanel;

    public MainFrame() {
        initUI();
    }

    private void initUI() {
        setTitle("Quản lý quán cafe");
        setSize(1100, 700);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout());

        JPanel menuPanel = new JPanel();
        menuPanel.setLayout(new GridLayout(0, 1, 5, 5));
        menuPanel.setPreferredSize(new Dimension(220, 0));

        JButton btnDoUong = new JButton("Quản lý món");
        JButton btnLoaiDoUong = new JButton("Quản lý loại món");
        JButton btnBan = new JButton("Quản lý bàn");
        JButton btnNhanVien = new JButton("Quản lý nhân viên");
        JButton btnPOS = new JButton("Bán hàng/POS");
        JButton btnHoaDon = new JButton("Hóa đơn");
        JButton btnLichSu = new JButton("Lịch sử hóa đơn");
        JButton btnDoanhThu = new JButton("Thống kê");
        JButton btnDangXuat = new JButton("Đăng xuất");
        JButton btnThanhToan = new JButton("Thanh toán");
        JButton btnNhatKy = new JButton("Nhật ký hoạt động");

        menuPanel.add(btnDoUong);
        menuPanel.add(btnLoaiDoUong);
        menuPanel.add(btnBan);
        menuPanel.add(btnNhanVien);
        menuPanel.add(btnPOS);
        menuPanel.add(btnHoaDon);
        menuPanel.add(btnLichSu);
        menuPanel.add(btnDoanhThu);
        menuPanel.add(btnDangXuat);
        menuPanel.add(btnThanhToan);
        menuPanel.add(btnNhatKy);

        contentPanel = new JPanel(new BorderLayout());

        add(menuPanel, BorderLayout.WEST);
        add(contentPanel, BorderLayout.CENTER);

        //btnDoUong.addActionListener(e -> showPanel(new DoUongPanel()));
        btnDoUong.addActionListener(e -> {
            DoUongPanel panel = new DoUongPanel();
            new DoUongController(panel);
            showPanel(panel);
        });
        //btnLoaiDoUong.addActionListener(e -> showPanel(new LoaiDoUongPanel()));
        btnLoaiDoUong.addActionListener(e -> {
            LoaiDoUongPanel panel = new LoaiDoUongPanel();
            new LoaiDoUongController(panel);
            showPanel(panel);
        });
        //btnBan.addActionListener(e -> showPanel(new BanCafePanel()));
        btnBan.addActionListener(e -> {
            BanCafePanel panel = new BanCafePanel();
            new BanCafeController(panel);
            showPanel(panel);
        });
        //btnNhanVien.addActionListener(e -> showPanel(new NhanVienPanel()));
        btnNhanVien.addActionListener(e -> {
            NhanVienPanel panel = new NhanVienPanel();
            new NhanVienController(panel);
            showPanel(panel);
        });
        btnPOS.addActionListener(e -> {
            POSPanel panel = new POSPanel();
            new POSController(panel);
            showPanel(panel);
        });
        btnHoaDon.addActionListener(e -> {
            HoaDonPanel panel = new HoaDonPanel();
            new HoaDonController(panel);
            showPanel(panel);
        });
        btnLichSu.addActionListener(e -> {
            LichSuHoaDonPanel panel = new LichSuHoaDonPanel();
            new LichSuHoaDonController(panel);
            showPanel(panel);
        });
        btnDoanhThu.addActionListener(e -> {
            DoanhThuPanel panel = new DoanhThuPanel();
            new DoanhThuController(panel);
            showPanel(panel);
        });
        btnThanhToan.addActionListener(e -> {
            ThanhToanPanel panel = new ThanhToanPanel();
            new ThanhToanController(panel);
            showPanel(panel);
        });

        btnDangXuat.addActionListener(e -> {
            int confirm = JOptionPane.showConfirmDialog(
                    this,
                    "Bạn có chắc muốn đăng xuất không?",
                    "Xác nhận đăng xuất",
                    JOptionPane.YES_NO_OPTION
            );
            if (confirm == JOptionPane.YES_OPTION) {
                dispose();

                LoginFrame loginFrame = new LoginFrame();
                new DangNhapController(loginFrame);
                loginFrame.setVisible(true);
            }
        });
        
        btnNhatKy.addActionListener(e -> {
            NhatKyHoatDongPanel panel = new NhatKyHoatDongPanel();
            new NhatKyHoatDongController(panel);
            showPanel(panel);
        });


        //showPanel(new DoUongPanel());
        DoUongPanel defaultPanel = new DoUongPanel();
        new DoUongController(defaultPanel);
        showPanel(defaultPanel);
    }

    private void showPanel(JPanel panel) {
        contentPanel.removeAll();
        contentPanel.add(panel, BorderLayout.CENTER);
        contentPanel.revalidate();
        contentPanel.repaint();
    }
}