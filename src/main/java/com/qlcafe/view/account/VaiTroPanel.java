package com.qlcafe.view.account;

import com.qlcafe.util.IconHelper;
import com.qlcafe.util.Theme;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.table.DefaultTableModel;
import java.awt.*;

public class VaiTroPanel extends JPanel {

    private JTextField txtTenVaiTro;
    private JTextField txtMoTa;
    private JTextField txtTimKiem;

    private JButton btnThem;
    private JButton btnSua;
    private JButton btnXoa;
    private JButton btnLamMoi;
    private JButton btnTim;

    private JTable table;
    private DefaultTableModel tableModel;

    public VaiTroPanel() {
        initUI();
    }

    private void initUI() {
        setLayout(new BorderLayout(10, 10));
        setBorder(new EmptyBorder(20, 24, 20, 24));
        Theme.apDungNenToiChoPanel(this);

        JLabel lblTitle = Theme.taoTieuDeTrang("QUẢN LÝ VAI TRÒ / PHÂN QUYỀN");

        JPanel formPanel = new JPanel(new GridLayout(3, 2, 10, 10));
        Theme.trongSuot(formPanel);

        txtTenVaiTro = new JTextField();
        txtMoTa = new JTextField();
        txtTimKiem = new JTextField();
        Theme.styleONhap(txtTenVaiTro);
        Theme.styleONhap(txtMoTa);
        Theme.styleONhap(txtTimKiem);

        formPanel.add(Theme.taoNhan("Tên vai trò"));
        formPanel.add(txtTenVaiTro);

        formPanel.add(Theme.taoNhan("Mô tả"));
        formPanel.add(txtMoTa);

        formPanel.add(Theme.taoNhan("Tìm kiếm"));
        formPanel.add(txtTimKiem);

        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 6));
        Theme.trongSuot(buttonPanel);

        btnThem = new JButton("Thêm");
        btnSua = new JButton("Sửa");
        btnXoa = new JButton("Xóa");
        btnLamMoi = new JButton("Làm mới");
        btnTim = new JButton("Tìm kiếm");
        Theme.styleNutChinh(btnThem);
        Theme.styleNutPhu(btnSua);
        Theme.styleNutNguyHiem(btnXoa);
        Theme.styleNutNhat(btnLamMoi);
        Theme.styleNutNhat(btnTim);

        btnThem.setIcon(IconHelper.icon("add"));
        btnSua.setIcon(IconHelper.icon("edit"));
        btnXoa.setIcon(IconHelper.icon("delete"));
        btnLamMoi.setIcon(IconHelper.icon("refresh"));
        btnTim.setIcon(IconHelper.icon("search"));

        buttonPanel.add(btnThem);
        buttonPanel.add(btnSua);
        buttonPanel.add(btnXoa);
        buttonPanel.add(btnTim);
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

        String[] columns = {"ID", "Tên vai trò", "Mô tả"};
        tableModel = new DefaultTableModel(columns, 0);
        table = new JTable(tableModel);
        Theme.styleBang(table);

        JScrollPane scrollPane = new JScrollPane(table);
        Theme.styleScrollPane(scrollPane);

        add(scrollPane, BorderLayout.CENTER);
    }

    public JTextField getTxtTenVaiTro() {
        return txtTenVaiTro;
    }

    public JTextField getTxtMoTa() {
        return txtMoTa;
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
