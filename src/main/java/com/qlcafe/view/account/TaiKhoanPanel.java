package com.qlcafe.view.account;

import com.qlcafe.util.IconHelper;
import com.qlcafe.util.Theme;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.table.DefaultTableModel;
import java.awt.*;

public class TaiKhoanPanel extends JPanel {

    private JTextField txtTenDangNhap;
    private JPasswordField txtMatKhau;
    private JComboBox<String> cboNhanVien;
    private JComboBox<String> cboVaiTro;
    private JComboBox<String> cboTrangThai;

    private JButton btnThem;
    private JButton btnSua;
    private JButton btnDoiMatKhau;
    private JButton btnXoa;
    private JButton btnLamMoi;

    private JTable table;
    private DefaultTableModel tableModel;

    public TaiKhoanPanel() {
        initUI();
    }

    private void initUI() {
        setLayout(new BorderLayout(10, 10));
        setBorder(new EmptyBorder(20, 24, 20, 24));
        Theme.apDungNenToiChoPanel(this);

        JLabel lblTitle = Theme.taoTieuDeTrang("QUẢN LÝ TÀI KHOẢN");

        JPanel formPanel = new JPanel(new GridLayout(3, 4, 10, 10));
        Theme.trongSuot(formPanel);

        txtTenDangNhap = new JTextField();
        txtMatKhau = new JPasswordField();
        cboNhanVien = new JComboBox<>();
        cboVaiTro = new JComboBox<>();
        cboTrangThai = new JComboBox<>(new String[]{"Hoạt động", "Khóa"});
        Theme.styleONhap(txtTenDangNhap);
        Theme.styleONhap(txtMatKhau);
        Theme.styleComboBox(cboNhanVien);
        Theme.styleComboBox(cboVaiTro);
        Theme.styleComboBox(cboTrangThai);

        formPanel.add(Theme.taoNhan("Tên đăng nhập"));
        formPanel.add(txtTenDangNhap);

        formPanel.add(Theme.taoNhan("Mật khẩu"));
        formPanel.add(txtMatKhau);

        formPanel.add(Theme.taoNhan("Nhân viên"));
        formPanel.add(cboNhanVien);

        formPanel.add(Theme.taoNhan("Vai trò"));
        formPanel.add(cboVaiTro);

        formPanel.add(Theme.taoNhan("Trạng thái"));
        formPanel.add(cboTrangThai);

        formPanel.add(new JLabel());
        formPanel.add(new JLabel());

        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 6));
        Theme.trongSuot(buttonPanel);

        btnThem = new JButton("Thêm");
        btnSua = new JButton("Sửa");
        btnDoiMatKhau = new JButton("Đổi mật khẩu");
        btnXoa = new JButton("Xóa");
        btnLamMoi = new JButton("Làm mới");
        Theme.styleNutChinh(btnThem);
        Theme.styleNutPhu(btnSua);
        Theme.styleNutPhu(btnDoiMatKhau);
        Theme.styleNutNguyHiem(btnXoa);
        Theme.styleNutNhat(btnLamMoi);

        btnThem.setIcon(IconHelper.icon("add"));
        btnSua.setIcon(IconHelper.icon("edit"));
        btnXoa.setIcon(IconHelper.icon("delete"));
        btnLamMoi.setIcon(IconHelper.icon("refresh"));

        buttonPanel.add(btnThem);
        buttonPanel.add(btnSua);
        buttonPanel.add(btnDoiMatKhau);
        buttonPanel.add(btnXoa);
        buttonPanel.add(btnLamMoi);

        JPanel centerPanel = new JPanel(new BorderLayout());
        centerPanel.add(formPanel, BorderLayout.CENTER);
        centerPanel.add(buttonPanel, BorderLayout.SOUTH);
        Theme.trongSuot(centerPanel);

        JPanel top = new JPanel(new BorderLayout(0, 10));
        Theme.trongSuot(top);
        top.add(lblTitle, BorderLayout.NORTH);
        top.add(centerPanel, BorderLayout.CENTER);
        add(top, BorderLayout.NORTH);

        String[] columns = {"ID", "Tên đăng nhập", "Nhân viên", "Vai trò", "Trạng thái", "Đăng nhập cuối"};
        tableModel = new DefaultTableModel(columns, 0);
        table = new JTable(tableModel);
        Theme.styleBang(table);

        JScrollPane scrollPane = new JScrollPane(table);
        Theme.styleScrollPane(scrollPane);

        add(scrollPane, BorderLayout.CENTER);
    }

    public JTextField getTxtTenDangNhap() {
        return txtTenDangNhap;
    }

    public JPasswordField getTxtMatKhau() {
        return txtMatKhau;
    }

    public JComboBox<String> getCboNhanVien() {
        return cboNhanVien;
    }

    public JComboBox<String> getCboVaiTro() {
        return cboVaiTro;
    }

    public JComboBox<String> getCboTrangThai() {
        return cboTrangThai;
    }

    public JButton getBtnThem() {
        return btnThem;
    }

    public JButton getBtnSua() {
        return btnSua;
    }

    public JButton getBtnDoiMatKhau() {
        return btnDoiMatKhau;
    }

    public JButton getBtnXoa() {
        return btnXoa;
    }

    public JButton getBtnLamMoi() {
        return btnLamMoi;
    }

    public JTable getTable() {
        return table;
    }

    public DefaultTableModel getTableModel() {
        return tableModel;
    }
}
