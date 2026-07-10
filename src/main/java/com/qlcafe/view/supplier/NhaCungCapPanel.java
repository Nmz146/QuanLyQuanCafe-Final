package com.qlcafe.view.supplier;

import com.qlcafe.util.IconHelper;
import com.qlcafe.util.Theme;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.table.DefaultTableModel;
import java.awt.*;

public class NhaCungCapPanel extends JPanel {

    private JTextField txtMaNcc;
    private JTextField txtTenNcc;
    private JTextField txtSoDienThoai;
    private JTextField txtEmail;
    private JTextField txtDiaChi;
    private JTextField txtTimKiem;

    private JButton btnThem;
    private JButton btnSua;
    private JButton btnXoa;
    private JButton btnLamMoi;
    private JButton btnTim;

    private JTable table;
    private DefaultTableModel tableModel;

    public NhaCungCapPanel() {
        initUI();
    }

    private void initUI() {
        setLayout(new BorderLayout(10, 10));
        setBorder(new EmptyBorder(20, 24, 20, 24));
        Theme.apDungNenToiChoPanel(this);

        JLabel lblTitle = Theme.taoTieuDeTrang("QUẢN LÝ NHÀ CUNG CẤP");

        JPanel formPanel = new JPanel(new GridLayout(3, 4, 10, 10));

        txtMaNcc = new JTextField();
        txtTenNcc = new JTextField();
        txtSoDienThoai = new JTextField();
        txtEmail = new JTextField();
        txtDiaChi = new JTextField();
        txtTimKiem = new JTextField();
        Theme.styleONhap(txtMaNcc);
        Theme.styleONhap(txtTenNcc);
        Theme.styleONhap(txtSoDienThoai);
        Theme.styleONhap(txtEmail);
        Theme.styleONhap(txtDiaChi);
        Theme.styleONhap(txtTimKiem);

        formPanel.add(Theme.taoNhan("Mã NCC:"));
        formPanel.add(txtMaNcc);

        formPanel.add(Theme.taoNhan("Tên NCC:"));
        formPanel.add(txtTenNcc);

        formPanel.add(Theme.taoNhan("SĐT:"));
        formPanel.add(txtSoDienThoai);

        formPanel.add(Theme.taoNhan("Email:"));
        formPanel.add(txtEmail);

        formPanel.add(Theme.taoNhan("Địa chỉ:"));
        formPanel.add(txtDiaChi);

        formPanel.add(Theme.taoNhan("Tìm kiếm:"));
        formPanel.add(txtTimKiem);

        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 6));

        btnThem = new JButton("Thêm");
        btnSua = new JButton("Sửa");
        btnXoa = new JButton("Xóa");
        btnLamMoi = new JButton("Làm mới");
        btnTim = new JButton("Tìm");
        Theme.styleNutChinh(btnThem);
        Theme.styleNutPhu(btnSua);
        Theme.styleNutNguyHiem(btnXoa);
        Theme.styleNutNhat(btnLamMoi);
        Theme.styleNutPhu(btnTim);

        btnThem.setIcon(IconHelper.icon("add"));
        btnSua.setIcon(IconHelper.icon("edit"));
        btnXoa.setIcon(IconHelper.icon("delete"));
        btnLamMoi.setIcon(IconHelper.icon("refresh"));
        btnTim.setIcon(IconHelper.icon("search"));

        buttonPanel.add(btnThem);
        buttonPanel.add(btnSua);
        buttonPanel.add(btnXoa);
        buttonPanel.add(btnLamMoi);
        buttonPanel.add(btnTim);

        JPanel centerPanel = new JPanel(new BorderLayout());
        centerPanel.add(formPanel, BorderLayout.CENTER);
        centerPanel.add(buttonPanel, BorderLayout.SOUTH);
        Theme.trongSuot(formPanel, buttonPanel, centerPanel);

        JPanel top = new JPanel(new BorderLayout(0, 10));
        Theme.trongSuot(top);
        top.add(lblTitle, BorderLayout.NORTH);
        top.add(centerPanel, BorderLayout.CENTER);
        add(top, BorderLayout.NORTH);

        String[] columns = {
                "ID",
                "Mã NCC",
                "Tên nhà cung cấp",
                "SĐT",
                "Email",
                "Địa chỉ"
        };

        tableModel = new DefaultTableModel(columns, 0);
        table = new JTable(tableModel);
        Theme.styleBang(table);

        JScrollPane scrollPane = new JScrollPane(table);
        Theme.styleScrollPane(scrollPane);

        add(scrollPane, BorderLayout.CENTER);
    }

    public JTextField getTxtMaNcc() {
        return txtMaNcc;
    }

    public JTextField getTxtTenNcc() {
        return txtTenNcc;
    }

    public JTextField getTxtSoDienThoai() {
        return txtSoDienThoai;
    }

    public JTextField getTxtEmail() {
        return txtEmail;
    }

    public JTextField getTxtDiaChi() {
        return txtDiaChi;
    }

    public JTextField getTxtTimKiem() {
        return txtTimKiem;
    }

    public JButton getBtnThem() {
        return btnThem;
    }

    public JButton getBtnSua() {
        return btnSua;
    }

    public JButton getBtnXoa() {
        return btnXoa;
    }

    public JButton getBtnLamMoi() {
        return btnLamMoi;
    }

    public JButton getBtnTim() {
        return btnTim;
    }

    public JTable getTable() {
        return table;
    }

    public DefaultTableModel getTableModel() {
        return tableModel;
    }
}
