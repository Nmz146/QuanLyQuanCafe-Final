package com.qlcafe.view.menu;

import com.qlcafe.util.IconHelper;
import com.qlcafe.util.Theme;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.table.DefaultTableModel;
import java.awt.*;

public class LoaiDoUongPanel extends JPanel {

    private JTextField txtTenLoai;
    private JTextField txtTimKiem;
    private JButton btnThem, btnSua, btnXoa, btnLamMoi, btnTim, btnReset;
    private JTable table;
    private DefaultTableModel tableModel;

    public LoaiDoUongPanel() {
        initUI();
    }

    private void initUI() {
        setLayout(new BorderLayout(10, 10));
        setBorder(new EmptyBorder(20, 24, 20, 24));
        Theme.apDungNenToiChoPanel(this);

        JLabel lblTitle = Theme.taoTieuDeTrang("QUẢN LÝ LOẠI ĐỒ UỐNG");

        JPanel searchPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT, 8, 6));
        JLabel lblTimKiem = Theme.taoNhan("Tìm tên loại:");
        lblTimKiem.setIcon(IconHelper.icon("search"));
        lblTimKiem.setIconTextGap(6);

        txtTimKiem = new JTextField(18);
        Theme.styleONhap(txtTimKiem);

        btnTim = new JButton("Tìm");
        btnReset = new JButton("Reset");
        Theme.styleNutPhu(btnTim);
        Theme.styleNutNhat(btnReset);
        btnTim.setIcon(IconHelper.icon("search"));
        btnReset.setIcon(IconHelper.icon("refresh"));

        searchPanel.add(lblTimKiem);
        searchPanel.add(txtTimKiem);
        searchPanel.add(btnTim);
        searchPanel.add(btnReset);

        JPanel inputPanel = new JPanel(new GridLayout(1, 2, 14, 14));
        JLabel lblTenLoai = Theme.taoNhan("Tên loại:");
        lblTenLoai.setIcon(IconHelper.icon("category"));
        lblTenLoai.setIconTextGap(6);

        txtTenLoai = new JTextField();
        Theme.styleONhap(txtTenLoai);

        inputPanel.add(lblTenLoai);
        inputPanel.add(txtTenLoai);

        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 6));

        btnThem = new JButton("Thêm");
        btnSua = new JButton("Sửa");
        btnXoa = new JButton("Xóa");
        btnLamMoi = new JButton("Làm mới");
        Theme.styleNutChinh(btnThem);
        Theme.styleNutPhu(btnSua);
        Theme.styleNutNguyHiem(btnXoa);
        Theme.styleNutNhat(btnLamMoi);

        btnThem.setIcon(IconHelper.icon("add"));
        btnSua.setIcon(IconHelper.icon("edit"));
        btnXoa.setIcon(IconHelper.icon("delete"));
        btnLamMoi.setIcon(IconHelper.icon("refresh"));

        buttonPanel.add(btnThem);
        buttonPanel.add(btnSua);
        buttonPanel.add(btnXoa);
        buttonPanel.add(btnLamMoi);

        JPanel formPanel = new JPanel(new BorderLayout(0, 14));
        formPanel.add(inputPanel, BorderLayout.NORTH);
        formPanel.add(buttonPanel, BorderLayout.SOUTH);
        Theme.trongSuot(formPanel, inputPanel, buttonPanel, searchPanel);

        JPanel top = new JPanel(new BorderLayout(0, 10));
        Theme.trongSuot(top);
        top.add(lblTitle, BorderLayout.NORTH);
        top.add(searchPanel, BorderLayout.CENTER);
        top.add(formPanel, BorderLayout.SOUTH);
        add(top, BorderLayout.NORTH);

        String[] columns = {"ID", "Tên loại"};

        tableModel = new DefaultTableModel(columns, 0);
        table = new JTable(tableModel);
        Theme.styleBang(table);
        Theme.themHieuUngHoverBang(table);

        JScrollPane scrollPane = new JScrollPane(table);
        Theme.styleScrollPane(scrollPane);
        add(scrollPane, BorderLayout.CENTER);
    }

    public JTextField getTxtTenLoai() {
        return txtTenLoai;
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

    public JButton getBtnReset() {
        return btnReset;
    }

    public JTable getTable() {
        return table;
    }

    public DefaultTableModel getTableModel() {
        return tableModel;
    }
}
